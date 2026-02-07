package com.example.Tiliproject.Playload;


import java.util.Collections;
import java.util.Date;
import java.util.List;



public class SignupRequest {

    private String username;
    private String email;
    private String password;
    private List<String> roles;
    private String typeprofession;  
    private String tel;        
    private int age; 
    private Long id_salle;
    //private List<courpres> courpresList;
    //private List<Objectif> objectifList;

    
    /*public List<Objectif> getObjectifList() {
		return objectifList;
	}

	public void setObjectifList(List<Objectif> objectifList) {
		this.objectifList = objectifList;
	}

	public List<courpres> getCourpresList() {
        return this.courpresList;
    }

    public void setCourpresList(List<courpres> courpresList) {
        this.courpresList = courpresList;
    }
*/
	public Long getSalleId() {
        return id_salle;
    }

    public String getTypeprofession() {
		return typeprofession;
	}

	public void setTypeprofession(String typeprofession) {
		this.typeprofession = typeprofession;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public void setSalleId(Long id) {
        this.id_salle = id; // Utilisez le même nom de propriété ici
    }
   
    public SignupRequest(String username, String email, String password, List<String> roles) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.roles = roles;
    }

    public String getUsername() {
        return username;
    }

   

	public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

   
    public List<String> getRoles() {
        return roles != null ? roles : Collections.emptyList();
    }


    public void setRoles(List<String> roles) {
        this.roles = roles;
    }



    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

   
}
