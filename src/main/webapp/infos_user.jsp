<%-- 
    Document   : infos_user
    Created on : 10 oct. 2023, 10:48:43
    Author     : bouchaib.lemaire
--%>

<%@page import="fr.devavance.metier.beans.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="package.fr.devavance.metier.beans.User" %>


<jsp:useBean id="userBean" scope="request" class="fr.devavance.metier.beans.User" />

<jsp:setProperty name="Usernom" property="userName" value="Dalla" />
<jsp:getProperty name="User" property="userName" />



<%-- Déclaration des des beans qui sont utilisés --%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Informations des utilisateurs</title>
    </head>
    <body>
        
        <div class="info_user">
            
            <p><%=userBean.getUserName()%></p>
            
            
           
        </div>
     
        <div class="credentials">
        </div>
        
    </body>
</html>
