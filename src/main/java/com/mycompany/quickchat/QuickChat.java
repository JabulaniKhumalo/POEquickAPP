/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat;

import java.util.Scanner;
/**
 *
 * @author Student
 */

class Registration {
     
        
    
    String Storeusername;
    String Storepassword;
    String Storephone;      
    String Storelogin;
    String firstName;
    String lastName;
    public Registration(String firstname, String lastname){
        this.firstName = firstname;
        this.lastName = lastname;
    }
    
     boolean checkUsername(String username) {
        if(username.contains("_") && username.length() <=5) {
            System.out.println("Username successfully captured");
            return true;
        }else {
            System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five charaters in length.");
            return false;
        }        
    } 
     boolean checkPassword(String Password) { 
         if (Password.length() >=8 && Password.matches(".*[A-Z].*") && Password.matches(".*[0-9].*") && Password.matches(".*[^a-zA-Z0-9].*")) {
             System.out.println("Password successfully captured");
             return true;
         }else{
             System.out.println("Password is not correctly formatted; please ensure that that the password contains at least eight charaters, a capital letter, a number, and a special character");
             return false;
         }
     }
    
     boolean checkPhone(String num) {
         if(num.length() ==12 && num.startsWith("+27")) {
             System.out.println("Cell phone number successfully added");
             return true;
         }else{
             System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
             return false;
         } 
     }
        String registerUser(String username, String Password, String phone) {
         
         //check username
         if(!username.contains("_") || username.length() >= 5) {
             return "The username is incorrectly formatted.";
         }
         if (!(Password.length() >=8 && Password.matches(".*[A-Z].*") && Password.matches(".*[0-9].*") && Password.matches(".*[^a-zA-Z0-9].*"))) {
             return "The password does not meet the complexityrequirements";
         }
         
         //Save details if everything is correct
         Storeusername = username;
         Storepassword = Password;
         
         return "User registered successfuly.";  
    } 
        boolean loginUser(String username, String password) {
            
         //check if details match
         if(username.equals(Storeusername) && password.equals(Storepassword)){
             return true;
        } else {
             return false;
        }
    }
         String returnLoginStatus(boolean isCorrect) {
            
         if (isCorrect) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
         }
    }    
         
}
    
 
public class QuickChat {
   
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
         
        
        System.out.println(" === REGISTER ===");
        
        System.out.println("Enter first name: ");
        String firstName = input.nextLine();
        System.out.println("Enter last name: ");
        String lastName = input.nextLine();
        
        
        Registration registration = new Registration(firstName, lastName); 
        //This is the computer asking the user for a username
        System.out.println("Please enter your user name");
        String username = input.nextLine();
         registration.checkUsername(username);
         
        System.out.println("Please enter your password");
        String password = input.nextLine();
         registration.checkPassword(password);
        
        System.out.println("Please enter your phone number");
        String number = input.nextLine();
         registration.checkPhone(number);
         
        String message =registration.registerUser(username,  password, number);
        System.out.println(message);
        
        //LOGIN
        System.out.println("n\\=== LOGIN ===");
        
        System.out.println("Enter username: ");
        String loginUsername = input.nextLine();
        
        System.out.println("Enter password: ");
        String loginPassword = input.nextLine();
        
        boolean result =registration.loginUser(loginUsername, loginPassword);
        
        String loginMessage =registration.returnLoginStatus(result);
        System.out.println(loginMessage);
        
        input.close();
    }
}

