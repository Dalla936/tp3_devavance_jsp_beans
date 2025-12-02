package fr.devavance.controllers;
import fr.devavance.metier.beans.User;
import fr.devavance.metier.beans.Users;
import fr.devavance.metier.exceptions.InvalidUserException;
import fr.devavance.metier.pattern.fabriqu.UsersCSVFactory;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


/**
 *
 * @author bouchaib.lemaire
 */
@WebServlet(name="ServletUser",urlPatterns = {"/infos"})
public class InfosUserServlet extends HttpServlet {

    private static final Logger LOG = Logger.getLogger(InfosUserServlet.class.getName());
    public final static String KEY_USER = "user";
    public final static String KEY_USERS = "users";
    public final static String KEY_USER_NAME = "user_name";
    public final static String KEY_PROFIL = "profil";
    public final static String KEY_PASSWORD = "password";
    public final static String KEY_AUTH = "auth";
    
    private static final String KEY_INIT_PARAM_REAL_PATH_SUERS_CSV ="csvPath";


    public Users users;
    
    
    @Override
    public void init() throws ServletException {
      LOG.log(Level.INFO, "Initialisation via la fabrique CSV...");
      String relativeCsvPath = "/WEB-INF/users.csv";
      UsersCSVFactory userFacto;
        userFacto = new UsersCSVFactory(getServletContext(), relativeCsvPath);
        try {
            this.users = userFacto.createUsers();
            getServletContext().setAttribute(KEY_USERS, this.users);
            
        } catch (InvalidUserException ex) {
            LOG.log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            LOG.log(Level.SEVERE, null, ex);
        }
      

     LOG.log(Level.INFO, "Initialisation terminée : {0} utilisateurs chargés.", users.size());
    }


    

    
    
    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        Users appUsers = (Users) getServletContext().getAttribute(KEY_USERS);
    
        if (appUsers != null) {
            request.getSession().setAttribute(KEY_USERS, appUsers); // KEY_USERS = "users"
        }

        dispatcher(request,response,"infos_user.jsp");
       
    }
    
    protected User createNewUser(){
        
        User u = new User("alan", "mp2023t","admin",true);
        return u;
        
    }
    
    protected void dispatcher(HttpServletRequest request, HttpServletResponse response, String path){
        User user = createNewUser();
        Users us = this.users;
        
        request.setAttribute(KEY_USER, user);
        
        
        RequestDispatcher dispatcher = request.getRequestDispatcher(path);
        try {
            dispatcher.forward(request,response);
        } catch (ServletException ex) {
            Logger.getLogger(InfosUserServlet.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(InfosUserServlet.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }


}
