
package userDashboard;

import main.main;
import config.config;

public class userDashboard {
    
    public void addUser(){
        
        System.out.println("\nAdd Customer");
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
        
        public void viewUser(){
        
        config con = new config();
        String spaQuery = "SELECT * FROM tbl_user";
        String[] spaHeaders = {"ID","NAME", "EMAIL", "PASSWORD", "ROLE", "STATUS"};
        String[] spaColumns = {"c_id","c_name", "c_email", "c_pass", "c_role","c_status"};
        
        con.viewRecords(spaQuery, spaHeaders, spaColumns);
    } 
    
    public void updateUser(){
        
        System.out.print("Enter id to update: ");
        int uid = main.input.nextInt();
        main.input.nextLine();
       System.out.print("Add user name: ");
        String name = main.input.nextLine();
        
        System.out.print("Enter user email: ");
        String email = main.input.nextLine();
        
        System.out.print("Enter Password: ");
        String pass = main.input.nextLine();
        
        config con = new config();
        String sqlUpdate = "UPDATE tbl_user SET c_name = ?, c_email = ?, c_pass = ? WHERE c_id = ?";
        con.updateRecord(sqlUpdate, name, email, pass, uid);
    }
    
    public void deleteUser(){
        
        System.out.print("Enter id to delete: ");
        int did = main.input.nextInt();
        
        config con = new config();
        String sqlDelete = "DELETE FROM tbl_user WHERE c_id = ?";
        con.deleteRecord(sqlDelete, did);
        
    }
    public void approveUSer(){
        System.out.println("Enter id to Approve:");
        int id = main.input.nextInt();
        
        config con = new config();
        String sqlUpdate = "UPDATE tbl_user SET c_status = ? WHERE c_id = ?";
        con.updateRecord(sqlUpdate, "Approve", id);
        
    }
    
    
        
        
        
    }
    

