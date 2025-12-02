/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fr.devavance.metier.pattern.fabrique.interfaces;

import fr.devavance.metier.beans.Users;
import fr.devavance.metier.exceptions.InvalidUserException;
import java.io.IOException;


/**
 *
 * @author dalux
 */
public interface IUsersFactory {
    
    /**
     *
     * @return
     * @throws fr.devavance.metier.exceptions.InvalidUserException
     * @throws InvalidUserException
     * @throws IOException
     */
    public abstract Users createUsers() throws InvalidUserException, IOException;
    
    
}
