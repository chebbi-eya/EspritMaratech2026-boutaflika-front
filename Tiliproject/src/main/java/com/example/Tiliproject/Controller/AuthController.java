package com.example.Tiliproject.Controller;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Tiliproject.Entity.ChefProjet;
import com.example.Tiliproject.Entity.Consultant;
import com.example.Tiliproject.Entity.RespAssociation;
import com.example.Tiliproject.Entity.Role;
import com.example.Tiliproject.Entity.User;
import com.example.Tiliproject.Entity.numrole;
import com.example.Tiliproject.Playload.LoginRequest;
import com.example.Tiliproject.Playload.Message;
import com.example.Tiliproject.Playload.SignupRequest;
import com.example.Tiliproject.Repository.RoleRepository;
import com.example.Tiliproject.Repository.UserRepository;
import com.example.Tiliproject.Security.jwt.JwtUtils;
import com.example.Tiliproject.Security.services.UserDetailsImpl;
import com.example.Tiliproject.Services.userservice;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import java.util.Optional;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
public class AuthController {

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    UserRepository userRepository;

    @Autowired
    RoleRepository roleRepository;

    @Autowired
    PasswordEncoder encoder;

    @Autowired
    JwtUtils jwtUtils;
    
    @Autowired
    private userservice userService;

    // Déclarer un ScheduledExecutorService comme un champ dans votre classe
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
    
    @PostMapping("/signin")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            System.out.println("Attempting to authenticate user: " + loginRequest.getUsername());

            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));
            SecurityContextHolder.getContext().setAuthentication(authentication);
            String jwt = jwtUtils.generateJwtToken(authentication);

            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
            List<String> roles = userDetails.getAuthorities().stream()
                    .map(item -> item.getAuthority())
                    .collect(Collectors.toList());
            
            return ResponseEntity.ok(new JwtResponse(userDetails.getId(), userDetails.getUsername(),
                    userDetails.getEmail(), roles, jwt));
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error during authentication: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@Valid @RequestBody SignupRequest signUpRequest) {

        if (userRepository.existsByUsername(signUpRequest.getUsername())) {
            return ResponseEntity.badRequest().body(new Message("Error: Username is already taken!"));
        }
        if (userRepository.existsByEmail(signUpRequest.getEmail())) {
            return ResponseEntity.badRequest().body(new Message("Error: Email is already in use!"));
        }

        User user = createUserByRole(signUpRequest);

        if (user instanceof RespAssociation) {
            user.setRoles(setRoles(Collections.singletonList("respassociation")));
        } else if (user instanceof ChefProjet) {
            user.setRoles(setRoles(Collections.singletonList("chefprojet")));
        } else if (user instanceof Consultant) {
            user.setRoles(setRoles(Collections.singletonList("consultant")));
        } else {
            user.setRoles(setRoles(Collections.singletonList("user")));
        }
        
        userRepository.save(user);

        return ResponseEntity.ok(new Message("User registered successfully!"));
    }

    private User createUserByRole(SignupRequest signUpRequest) {
        if (StringUtils.hasText(signUpRequest.getAssociationName())) {
            RespAssociation respAssociation = new RespAssociation(
                signUpRequest.getUsername(), 
                signUpRequest.getEmail(),
                passwordEncoder.encode(signUpRequest.getPassword())
            );
            respAssociation.setAssociationName(signUpRequest.getAssociationName());
            respAssociation.setAssociationField(signUpRequest.getAssociationField());
            return respAssociation;
            
        } else if (StringUtils.hasText(signUpRequest.getSpecialization())) {
            Consultant consultant = new Consultant(
                signUpRequest.getUsername(), 
                signUpRequest.getEmail(),
                passwordEncoder.encode(signUpRequest.getPassword())
            );
            consultant.setSpecialization(signUpRequest.getSpecialization());
            consultant.setExperienceYears(signUpRequest.getExperienceYears());
            consultant.setHourlyRate(signUpRequest.getHourlyRate());
            return consultant;
            
        } else if (StringUtils.hasText(signUpRequest.getProjectDomain())) {
            ChefProjet chefProjet = new ChefProjet(
                signUpRequest.getUsername(), 
                signUpRequest.getEmail(),
                passwordEncoder.encode(signUpRequest.getPassword())
            );
            chefProjet.setProjectDomain(signUpRequest.getProjectDomain());
            chefProjet.setTeamSize(signUpRequest.getTeamSize());
            return chefProjet;
            
        } else {
            return new User(
                signUpRequest.getUsername(), 
                signUpRequest.getEmail(),
                passwordEncoder.encode(signUpRequest.getPassword())
            );
        }
    }

    private Set<Role> setRoles(List<String> strRoles) {
        Set<Role> roles = new HashSet<>();
        if (strRoles == null || strRoles.isEmpty()) {
            Role userRole = roleRepository.findByName(numrole.ROLE_USER)
                    .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
            roles.add(userRole);
        } else {
            System.out.println("Roles from request: " + strRoles);
            
            strRoles.forEach(role -> {
                Role userRole;
                if (role.equalsIgnoreCase("respassociation")) {
                    userRole = roleRepository.findByName(numrole.ROLE_RESPASSOCIATION)
                            .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
                } else if (role.equalsIgnoreCase("chefprojet")) {
                    userRole = roleRepository.findByName(numrole.ROLE_CHEFPROJET)
                            .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
                } else if (role.equalsIgnoreCase("consultant")) {
                    userRole = roleRepository.findByName(numrole.ROLE_CONSULTANT)
                            .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
                } else {
                    userRole = roleRepository.findByName(numrole.ROLE_USER)
                            .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
                }
                roles.add(userRole);
            });
        }
        return roles;
    }
    
    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@RequestBody Map<String, String> requestBody) {
        String email = requestBody.get("email");

        System.out.println("Received forgot password request for email: " + email);

        User user = userRepository.findByEmail(email);
        System.out.println("User found by email: " + user);

        if (user == null) {
            System.out.println("User not found for email: " + email);
            return ResponseEntity.badRequest().body(new Message("email incorrecte!"));
        }

        String resetToken = userService.generateResetToken();
        user.setResetToken(resetToken);
        userRepository.save(user);

        userService.sendResetPasswordEmail(user.getEmail(), resetToken);

        System.out.println("Password reset instructions sent to email: " + user.getEmail());
        return ResponseEntity.ok(new Message("Password reset instructions sent to your email!"));
    }
   
    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody ResetPasswordRequest resetPasswordRequest) {
        String resetToken = resetPasswordRequest.getResetToken();
        String newPassword = resetPasswordRequest.getNewPassword();

        System.out.println("Received reset password request for token: " + resetToken);

        if (resetToken == null || resetToken.isEmpty()) {
            System.out.println("Error: Reset token is required!");
            return ResponseEntity.badRequest().body(new Message("Error: Reset token is required!"));
        }

        System.out.println("Reset token validated: " + resetToken);

        User user = userRepository.findByResetToken(resetToken);
        if (user == null) {
            System.out.println("User not found for reset token: " + resetToken);
            return ResponseEntity.badRequest().body(new Message("Error: Invalid reset token!"));
        }

        System.out.println("User found by reset token: " + user);

        user.setPassword(passwordEncoder.encode(newPassword));
        user.setResetToken(null);
        userRepository.save(user);

        System.out.println("Password reset successfully for user: " + user.getEmail());
        return ResponseEntity.ok(new Message("Password reset successfully!"));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request, HttpServletResponse response) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null) {
            new SecurityContextLogoutHandler().logout(request, response, auth);
        }
        return ResponseEntity.ok("Logged out successfully");
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
   /* @PostMapping("/sendcourEmail/{id}")
    public ResponseEntity<?> sendcourEmail(@PathVariable Long id) {
        // Rechercher l'utilisateur dans la base de données en utilisant son ID
        Optional<User> userOptional = userRepository.findById(id);
        
        // Vérifier si l'utilisateur existe
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            String userEmail = user.getEmail(); // Récupérer l'adresse e-mail de l'utilisateur

            System.out.println("Received request for email: " + userEmail);

            // Appeler la méthode d'envoi d'e-mail avec l'e-mail de l'utilisateur
            userService.sendcourEmail(userEmail);

            System.out.println("Reset instructions sent to email: " + userEmail);
            return ResponseEntity.ok(new Message("Reset instructions sent to your email!"));
        } else {
            // Si l'utilisateur n'est pas trouvé, retourner une réponse d'erreur
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new Message("User not found"));
        }
    }*/
    
    
   /* @PostMapping("/sendcourEmail/{id}/{idirect}")
    public ResponseEntity<?> sendcourEmail(@PathVariable Long id, @PathVariable Long idirect) {
        Optional<courdirect> coursOptional = courdiRepository.findById(idirect);
        
        if (coursOptional.isPresent()) {
        	courdirect cours = coursOptional.get();
        	
        	// Convertir la chaîne de date en objet LocalDate
        	LocalDate coursDate = LocalDate.parse(cours.getDate());

        	// Créer un objet LocalDateTime en utilisant LocalDate et LocalTime
        	LocalDateTime coursDateTime = LocalDateTime.of(coursDate, cours.getTime());
        	
            // Obtenir la date et l'heure actuelles
            LocalDateTime currentTime = LocalDateTime.now();
            
            // Calculer la différence entre l'heure actuelle et l'heure de début du cours
            Duration durationUntilCourse = Duration.between(currentTime, coursDateTime);

            if (durationUntilCourse.toHours() < 2) {
                Optional<User> userOptional = userRepository.findById(id);

                User user = userOptional.get();

                String userEmail = user.getEmail(); // Récupérer l'adresse e-mail de l'utilisateur

                // Si le cours est dans les deux prochaines heures, envoyer l'e-mail immédiatement
                userService.sendcourEmail(userEmail);
            } else {
                // Si le cours est prévu dans plus de deux heures, planifier l'envoi de l'e-mail pour deux heures avant le début du cours
                LocalDateTime emailSendingTime = coursDateTime.minusHours(2);
                if (currentTime.isBefore(emailSendingTime)) {
                    // Si l'heure actuelle est avant le moment prévu de l'envoi de l'e-mail, planifier l'envoi
                    scheduleEmailSending(id, emailSendingTime);
                } else {
                    // Sinon, envoyer l'e-mail immédiatement
                	 Optional<User> userOptional = userRepository.findById(id);

                     User user = userOptional.get();

                     String userEmail = user.getEmail(); // Récupérer l'adresse e-mail de l'utilisateur
                    userService.sendcourEmail(userEmail);
                }
            }

            return ResponseEntity.ok(new Message("Email reminder scheduled successfully."));
        } else {
            // Si le cours n'est pas trouvé, retourner une réponse d'erreur
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new Message("Course not found"));
        }
    }*/
    private void scheduleEmailSending(Long id, LocalDateTime sendingTime) {
        long delay = calculateDelay(sendingTime);

        scheduler.schedule(() -> {
        	 Optional<User> userOptional = userRepository.findById(id);

             User user = userOptional.get();

             String userEmail = user.getEmail(); 
             userService.sendcourEmail(userEmail);
        }, delay, TimeUnit.SECONDS);
    }

    // Méthode pour calculer le délai entre l'heure actuelle et l'heure d'envoi prévue
    private long calculateDelay(LocalDateTime sendingTime) {
        LocalDateTime currentTime = LocalDateTime.now();
        long delayInSeconds = currentTime.until(sendingTime, ChronoUnit.SECONDS);
        return Math.max(delayInSeconds, 0);
    }

}
