/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


import java.util.Scanner;



/**
 *
 * @author STUDENT
 */
public class q2 {

  public static String  extract_domain (String email){
      email=email.trim();
      int position=email .indexOf("@");
      if(position==-1){
          return"invalid Email";
          
      }
      return email.substring(position+1).toLowerCase();
  }
    
    
   
    public static void main(String[] args) {
      System.out.println(extractDomain("20252007@fue.edu"));
    }

    private static boolean extractDomain(String fueedu) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    
}
