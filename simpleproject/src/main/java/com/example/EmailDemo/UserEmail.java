package com.example.EmailDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component 
public class UserEmail {
    private static FinalUser message ;
   @Autowired
   public UserEmail(FinalUser message) {
	   this.message = message;
   }
   
   public static void registerUserEmail (String email) {
	   System.out.println("register successfull");
	   message.SendEmail(email);
	   
   }
    
    
}
