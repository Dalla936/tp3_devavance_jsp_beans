/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fr.devavance.metier.pattern.fabriqu;

import fr.devavance.metier.beans.User;
import fr.devavance.metier.beans.Users;
import fr.devavance.metier.exceptions.InvalidUserException;
import fr.devavance.metier.pattern.fabrique.interfaces.IUsersFactory;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletContext;

/**
 *
 * @author dalux
 */
public class UsersCSVFactory implements IUsersFactory {
    
    private static Logger LOG = Logger.getLogger(UsersCSVFactory.class.getName());
    private static String CSV_COMMENT_PREFIX = "#";
    private static String CSV_SEPARATOR = ",";
    private static int CSV_MIN_FIELDS = 3;
    private static int CSV_AUTH_INDEX = 3; 
    private static int PASSWORD_MIN_LENGTH = 4;
    private String csvPath;
    private ServletContext context;
    
    public UsersCSVFactory(ServletContext context, String csvPath){
        this.csvPath = csvPath;
        this.context = context;
        
    }
    
    private User createAUserFromCSV(String line) throws InvalidUserException{
        String[] fields = line.split(CSV_SEPARATOR);
        
        if (fields.length < CSV_MIN_FIELDS) {
            throw new InvalidUserException("Nombre de champs insuffisant dans la ligne CSV.");
        }
        
        String username = fields[0].trim();
        String password = fields[1].trim();
        String profil = fields[2].trim();
        boolean auth = fields.length > CSV_AUTH_INDEX && fields[CSV_AUTH_INDEX].trim().equalsIgnoreCase("true");

        return new User(username, password, profil, auth);
        
    }
    
    private void checkUser(User u) throws InvalidUserException{
        if (u.getUserName()== null || u.getUserName().trim().isEmpty()){
            throw new InvalidUserException("Le nom d'utilisateur ne peut pas être vide");
        }
        if(u.getPassword() == null || u.getPassword().length() < PASSWORD_MIN_LENGTH ){
            throw new InvalidUserException("Le mot de passe ne peut pas être vide");
        }
    }
    
    
    
    
    @Override
    public Users createUsers() throws InvalidUserException, IOException {
        Users users = new Users();
        LOG.log(Level.INFO, "Chargement des utilisateurs depuis le CSV : {0}", csvPath);
        try (java.io.InputStream is = context.getResourceAsStream(csvPath)) {
        if (is == null) {
             throw new IOException("Fichier CSV non trouvé dans l'application à: " + csvPath);
        }

        try (BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty() || line.startsWith(CSV_COMMENT_PREFIX))
                    continue;

                    User u = createAUserFromCSV(line);
                    checkUser(u);
                    users.add(u);
                    LOG.log(Level.INFO, "Utilisateur valide : {0}", u.getUserName());

            }
        }

        LOG.log(Level.INFO, "Chargement terminé : {0} utilisateurs", users.size());
        return users;
    }
    
}
}