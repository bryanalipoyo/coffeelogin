
package main;

import Authentication.Authentication;

import java.util.Scanner;
import order.order;
import userDashboard.userDashboard;


 
public class main {
    
     public static Scanner input = new Scanner(System.in);
    
    public static void main(String[] args) {
        
         Authentication au = new Authentication();
       
        
         System.out.println("WELCOME TO MY SYSTEM!");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exit");
        
        System.out.print("Choose an option:");
        int option = input.nextInt();
        input.nextLine();
         
         switch(option){
            
            case 1:
                au.login();
                
                break;
            case 2:
                au.register();
                break;
        }
      
            
            
            
            
            
        }
    
    public static void adminDashboard(){
      
     
        userDashboard user = new userDashboard();
        
        
        System.out.println("WELCOME ADMIN DASHBOARD!");
        
        System.out.println("1. Approve User");
        System.out.println("Choose Option:");
        
        int option = input.nextInt();
        
      
        switch(option){
            
          
            case 1:
              user.viewUser();
              user.approveUSer();
                break;
             case 2:
               main(null);
                break;
        }
      
}
    
     public static void cashierDashboard(){
         
            order or = new order();
        
        System.out.println("WELCOME TO CASHIER'S DASHBOARD");
        System.out.println("1. Add Order");
        System.out.println("2. View Order");
        System.out.println("3. Update Order");
        System.out.println("4. Delete Order");
        System.out.println("5.Back");
        System.out.println("Choose Option:");
        
        int option = input.nextInt();
        
         switch(option){
        
            case 1:
                or.addOrder();
                break;
            case 2:
              or.viewOrder();
                break;
            case 3:
              or.viewOrder();
              or.updateOrder();
                break;
            case 4:
              or.viewOrder();
              or.deleteOrder();
            case 5:
                main(null);
                break;
        
        
    }

  
}
}  
        
    
  




