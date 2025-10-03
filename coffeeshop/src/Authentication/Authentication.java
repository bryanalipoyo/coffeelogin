
package Authentication;

import config.config;

import main.main;




public class Authentication {
    

    
    public void register(){
        
        
        
        System.out.print("Add user name: ");
        String name = main.input.nextLine();
        
        System.out.print("Enter user email: ");
        String email = main.input.nextLine();
        
        System.out.print("Enter Password: ");
        String pass = main.input.nextLine();
        
        System.out.println("Choose role (1. Admin, 2. Cashier): ");
        int chooseRole = main.input.nextInt();
        
        String role = "";
        if(chooseRole == 1){
            role = "Admin";
        }else{
            role = "Cashier";
        }
        
        
        config con = new config();
        String sql = "INSERT INTO tbl_user(c_name, c_email, c_pass, c_role, c_status) VALUES(?, ?, ?, ?, ?)";
        con.addRecord(sql, name, email, pass, role, "Pending");
        
        
    }
     public void login(){
        
        System.out.print("Enter Email: ");
        String email = main.input.nextLine();

        System.out.print("Enter Password: ");
        String pass = main.input.nextLine();

        config con = new config();
        String role = con.login(email, pass);

        if (role != null) {
            if (role.equalsIgnoreCase("Admin")) {
               main.adminDashboard();
            } else {
                main.cashierDashboard();
            }
        }

        
    }
     
}
