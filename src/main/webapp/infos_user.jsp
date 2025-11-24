<%-- 
    Document   : infos_user
    Created on : 10 oct. 2023, 10:48:43
    Author     : bouchaib.lemaire
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="fr.devavance.metier.beans.User" %>


<jsp:useBean id="userBean" scope="request" class="fr.devavance.metier.beans.User" />




<%-- Déclaration des des beans qui sont utilisés --%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Informations des utilisateurs</title>
    </head>
    <body>
        
        <div class="info_user">
 
           <% out.println("<p>"+userBean.getUserName()+"</p>");
           %>
           
            
            
           
        </div>
     
        <div class="credentials">
        </div>
        
    </body>
</html>
