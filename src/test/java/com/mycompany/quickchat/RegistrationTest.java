/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.quickchat;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class RegistrationTest {
  
    public RegistrationTest() { 
    }
    /**
     * Test of checkUsername method, of class Registration.
     */
    @org.junit.jupiter.api.Test
    public void testCheckUsernameTrue() {
        System.out.println("checkUsername");
        String username = "kyl_1";
        Registration instance = new Registration ("kyl_1", "pass");
        boolean expResult = true;
        boolean result = instance.checkUsername(username);
        assertEquals(expResult, result);
    }
    @org.junit.jupiter.api.Test
    public void testCheckUsernameFalse() {
        System.out.println("checkUsername");
        String username = "kyl!!!!!!!!!!!!";
        Registration instance = new Registration ("kyl_1", "pass");
        boolean expResult = false;
        boolean result = instance.checkUsername(username);
        assertEquals(expResult, result);
    }

    /**
     * Test of checkPassword method, of class Registration.
     */
    @org.junit.jupiter.api.Test
    public void testCheckPasswordTrue() {
        System.out.println("checkPassword");
        String Password = "Ch&&sec@ke99!";
        Registration instance = new Registration ("kyl_1", "pass");
        boolean expResult = true;
        boolean result = instance.checkPassword(Password);
        assertEquals(expResult, result);
    }
    @org.junit.jupiter.api.Test
    public void testCheckPasswordFalse() {
        System.out.println("checkPassword");
        String Password = "password";
        Registration instance = new Registration ("kyl_1", "pass");
        boolean expResult = false;
        boolean result = instance.checkPassword(Password);
        assertEquals(expResult, result);
    }

    /**
     * Test of checkPhone method, of class Registration.
     */
    @org.junit.jupiter.api.Test
    public void testCheckPhoneTrue() {
        System.out.println("checkPhone");
        String num = "+27838968976";
        Registration instance = new Registration ("kyl_1", "pass");
        boolean expResult = true;
        boolean result = instance.checkPhone(num);
        assertEquals(expResult, result);
    }
@org.junit.jupiter.api.Test
    public void testCheckPhonefalse() {
        System.out.println("checkPhone");
        String num = "08966553";
        Registration instance = new Registration ("kyl_1", "pass");
        boolean expResult = false;
        boolean result = instance.checkPhone(num);
        assertEquals(expResult, result);
    }

    /**
     * Test of registerUser method, of class Registration.
     */
    @org.junit.jupiter.api.Test
    public void testRegisterUserTrue() {
        System.out.println("registerUser");
        String username = "kyl_1";
        String Password = "Ch&&sec@ke99!";
        String phone = "+27838968976";
        Registration instance = new Registration ("kyl_1", "pass");
        String expResult = "true";
        String result = instance.registerUser(username, Password, phone);
        assertEquals(expResult, result);
    }
    @org.junit.jupiter.api.Test
    public void testRegisterUserFalse() {
        System.out.println("registerUser");
        String username = "kyl!!!!!!!!!!!!";
        String Password = "password";
        String phone = "08966553";
        Registration instance = new Registration ("kyl_1", "pass");
        String expResult = "false";
        String result = instance.registerUser(username, Password, phone);
        assertEquals(expResult, result);
    }

    /**
     * Test of loginUser method, of class Registration.
     */
    @org.junit.jupiter.api.Test
    public void testLoginUserTrue() {
        System.out.println("loginUser");
        String username = "kyl_1";
        String password = "Ch&&sec@ke99!";
        Registration instance = new Registration ("kyl_1", "pass");
        boolean expResult = true;
        boolean result = instance.loginUser(username, password);
        assertEquals(expResult, result);
    }
    @org.junit.jupiter.api.Test
    public void testLoginUserFalse() {
        System.out.println("loginUser");
        String username = "kyl!!!!!!!!!!!!";
        String password = "password";
        Registration instance = new Registration ("kyl_1", "pass");
        boolean expResult = false;
        boolean result = instance.loginUser(username, password);
        assertEquals(expResult, result);
    }
    /**
     * Test of returnLoginStatus method, of class Registration.
     */
    @org.junit.jupiter.api.Test
    public void testReturnLoginStatusTrue() {
        System.out.println("returnLoginStatus");
        boolean isCorrect = true;
        Registration instance = new Registration ("kyl_1", "pass");
        String expResult = "true";
        String result = instance.returnLoginStatus(isCorrect);
        assertEquals(expResult, result);
    
    }
    @org.junit.jupiter.api.Test
    public void testReturnLoginStatusFalse() {
        System.out.println("returnLoginStatus");
        boolean isCorrect = false;
        Registration instance = new Registration ("kyl_1", "pass");
        String expResult = "false";
        String result = instance.returnLoginStatus(isCorrect);
        assertEquals(expResult, result);
    
    } 
    
}
