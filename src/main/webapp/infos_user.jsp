<%-- 
    Document   : infos_user
    Created on : 10 oct. 2023, 10:48:43
    Author     : bouchaib.lemaire
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="fr.devavance.metier.beans.User" %>
<%@ page import="fr.devavance.metier.beans.Users" %>




<jsp:useBean id="user" scope="request" class="fr.devavance.metier.beans.User" />
<%-- le id est celui du bean qui va etre envoyé dans la servlet par la request --%>
<jsp:useBean id="users" scope="session" class="fr.devavance.metier.beans.Users" />






<%-- Déclaration des des beans qui sont utilisés --%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Informations des utilisateurs</title>
    </head>
    <body>
        
        <div class="info_user">
 
           <% out.println("<p> Username : "+user.getUserName()+"</p>");
           out.println("<p> Password : "+user.getPassword()+"</p>");
           out.println("<p> Profil : "+user.getProfil()+"</p>");
           
           out.println("<p> -------------------------------</p>");
           out.println("<p> Liste des utilisateurs enregistrés </p>");
          
           %>

           <% 
                if (users != null) {
                    out.println("<p> Total d'utilisateurs : " + users.size() + "</p>");
                    out.println("<ul>");
                    
                    // Boucle pour afficher chaque utilisateur dans la collection
                    for (User u : users) {
                        out.println("<li>");
                        out.println("Nom: <strong>" + u.getUserName() + "</strong>, ");
                        out.println("Profil: " + u.getProfil());
                        out.println("Password : " + u.getPassword());
                        out.println("</li>");
                    }
                    out.println("</ul>");
                } else {
                    out.println("<p style='color:red;'> La liste des utilisateurs (usersList) est introuvable ou vide dans la session. </p>");
                }
            %>
           
           
           
            
            
           
        </div>
     
        <div class="credentials">
        </div>
        
    </body>
</html>
