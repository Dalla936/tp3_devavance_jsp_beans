package fr.devavance.metier.beans;

/**
 *
 * @author bouchaib.lemaire
 */
public class User {

    // properties
    private String userName = "";  // Nom d'utilisateur
    private String password = "";  // Mot de passe
    private String profil = "";  // Profil de l'utilisateur "admin" ou "user"
    private Boolean auth = false; // Important : déconnecté par défaut

    public User(){
        this.userName = "Dalla";
        this.password= "Dalla2025";
        this.profil="admin";
        this.auth=false;
    }
    public User(String userName, String password, String profil, Boolean auth){
        this.userName = userName;
        this.password= password;
        this.profil=profil;
        this.auth=auth;
    }
    
    public  String getUserName(){
        return this.userName;
    }
    public String getPassword(){
        return this.password;
    }
    public String getProfil(){
        return this.profil;
    }
    public Boolean getAuth(){
        return this.auth;
    }
    
    public void setUserName(String userName){
        this.userName = userName;
            }
    
    public void setPassword(String pass){
        this.password = pass;
            }
     public void setProfil(String profil){
        this.profil = profil;
            }
    public void setAuth(Boolean auth){
         this.auth = auth;
             }

}