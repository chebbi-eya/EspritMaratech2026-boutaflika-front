package com.example.Tiliproject.Services;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;
import java.util.Properties;
import java.util.UUID;
import javax.mail.Session;
import javax.mail.Authenticator;
import javax.mail.PasswordAuthentication;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.Tiliproject.Entity.User;
import com.example.Tiliproject.Repository.UserRepository;




@Service
public class userservice implements Iuserservice{
	/*@Autowired
    private ObjectifRepository objectifRepository; 
	@Autowired*/
	//ImageprofRepository imgprep;	
	@Autowired
	UserRepository userRepository;
	/*@Autowired
	ImageprofService imgpservice;*/
    @Override
    public Optional<User> getUserById(Long userId) {
        return userRepository.findById(userId);
    }



    public boolean isPasswordAlreadyInUse(String password) {
        return userRepository.existsByPassword(password);
    }


    public User findUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    
    @Override
	public List<User> getalluser() {
		return userRepository.findAll();
	}
    
    public String generateResetToken() {
        // Générer un jeton aléatoire à l'aide de UUID
        String resetToken = UUID.randomUUID().toString();

        // Vous pouvez également ajouter une logique supplémentaire pour définir une expiration pour le jeton, par exemple :
        // String resetToken = UUID.randomUUID().toString() + "-" + System.currentTimeMillis();

        return resetToken;
    }
    
   
    
    public void sendResetPasswordEmail(String recipientEmail, String resetToken) {
        // Configurer les informations SMTP pour l'envoi d'e-mails
        Properties properties = new Properties();
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");

        // Create a mail session
        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected javax.mail.PasswordAuthentication getPasswordAuthentication() {
                return new javax.mail.PasswordAuthentication("zahwa.chebbi@gmail.com", "ykmc zyqy jlcp vdcw\r\n"
                		+ "");
            }
        });

        try {
            // Créer un objet MimeMessage
            MimeMessage message = new MimeMessage(session);

            // Set the sender and recipient
            message.setFrom(new InternetAddress("your-email-address"));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipientEmail));

            // Définir le sujet
            message.setSubject("Réinitialisation du mot de passe");

            // Construire le contenu de l'e-mail
            String emailContent = "Bonjour,\n\n";
            emailContent += "Vous avez demandé la réinitialisation de votre mot de passe.\n";
            emailContent += "Veuillez cliquer sur le lien suivant pour réinitialiser votre mot de passe :\n";
            emailContent += "http://localhost:4200/reset-password?token=" + resetToken + "\n\n";
            emailContent += "Si vous n'avez pas demandé la réinitialisation du mot de passe, ignorez cet e-mail.\n";
            emailContent += "Cordialement,\nSalle de sport FlexGym";

            // Définir le contenu de l'e-mail
            message.setText(emailContent);

            // Envoyer l'e-mail
            Transport.send(message);
        } catch (MessagingException e) {
            e.printStackTrace();
            // Gérer les erreurs d'envoi d'e-mail
        }
    }

    
  /*  @Override
    public User addUserFile(Long id, MultipartFile file) throws IOException {
        User user = userRepository.findById(id).orElse(null);

        if (user != null) {
            // Supprimez d'abord l'ancienne image de profil s'il y en a une
            if (user.getImageProfile() != null) {
                imgpservice.deleteImageProfile(user.getImageProfile().getIdfile());
            }

            // Ajoutez la nouvelle image de profil pour l'utilisateur
            Imageprof newImageProfile = imgpservice.addfile(id, file);

            // Associez la nouvelle image de profil à l'utilisateur
            user.setImageProfile(newImageProfile);

            // Enregistrez l'utilisateur avec la nouvelle image de profil
            return userRepository.save(user);
        }

        return null; // Gérer le cas où l'utilisateur n'est pas trouvé
    }*/



    
  
   
    /* 1.1 correct
    @Override
    public User addUserFile(Long id, MultipartFile file) throws IOException {
        User user = userRepository.findById(id).orElse(null);

        if (user != null) {
        	Imageprof profile = imgpservice.addfile(id,file);
            user.setImageProfile(profile);
            return userRepository.save(user);
        }

        return null; // Handle the case where user is not found
    }*/
    
 /* 1.plus correct  @Override
    public User addUserFile(Long id, MultipartFile file) throws IOException {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Supprimer l'ancienne image de profil de l'utilisateur s'il en existe une
        user.getImageprof().forEach(imgp -> imgpservice.delete(imgp.getIdfile()));

        // Créer un nouveau profil avec les données du fichier
        Imageprof imgp = imgpservice.addfile(id, file);

        // Mettre à jour la relation entre le profil et l'utilisateur
        imgp.setUser(user);

        // Ajouter le nouveau profil à la liste des profils de l'utilisateur
        user.getImageprof().add(imgp);

        // Sauvegarder les modifications de l'utilisateur avec le nouveau profil
        return userRepository.save(user);
    }*/

    
    
  /*  public String getUserImage(Long userId) {
        // Récupérer l'image de l'utilisateur en fonction de son ID
        Imageprof imageProf = imgprep.findByUserId(userId);

        if (imageProf == null) {
            // Gérer le cas où l'image n'est pas trouvée
            return null;
        }

        // Construire l'URL de l'image à partir du nom du fichier
        String imageUrl = "/images/" + imageProf.getTitlefile(); // L'URL sera relative à l'endpoint /images
        
        // Log de l'URL de l'image
        System.out.println("URL de l'image : " + imageUrl);

        return imageUrl;
    }*/

    
    
    
    
    
    
    
    
    public void sendcourEmail(String recipientEmail) {
        // Configurer les informations SMTP pour l'envoi d'e-mails
        Properties properties = new Properties();
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");

        // Create a mail session
        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected javax.mail.PasswordAuthentication getPasswordAuthentication() {
                return new javax.mail.PasswordAuthentication("zahwa.chebbi@gmail.com", "ykmc zyqy jlcp vdcw\r\n"
                		+ "");
            }
        });

        try {
            // Créer un objet MimeMessage
            MimeMessage message = new MimeMessage(session);

            // Set the sender and recipient
            message.setFrom(new InternetAddress("your-email-address"));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipientEmail));

            // Définir le sujet
            message.setSubject(" rappeler du cours en direct");

            // Construire le contenu de l'e-mail
            String emailContent = "Bonjour,\n\n";
            emailContent += "N'oubliez pas, le cours sera lancé dans 30 minutes.\n";
            emailContent += "Veuillez nous rejoindre sur la plateforme pour y participer:\n";
            emailContent += "Le lien Google Meet est disponible dès maintenant. J'espère passer un bon cours.\n";
            emailContent += "Cordialement,\nSalle de sport FlexGym";

            // Définir le contenu de l'e-mail
            message.setText(emailContent);

            // Envoyer l'e-mail
            Transport.send(message);
        } catch (MessagingException e) {
            e.printStackTrace();
            // Gérer les erreurs d'envoi d'e-mail
        }
    }

    
    
  
    


}
