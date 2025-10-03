
package order;

import config.config;
import static main.main.input;



public class order {
    
    
    public void addOrder(){
        
       
        
        
        System.out.println("Enter Customer Name:");
        String name = input.next();
        
        System.out.println("Enter Coffee Type:");
           String type = input.next();
        
        System.out.println("Enter Coffee Size:");
           String size = input.next();
           
   
           
           config con = new config();
           
           String sql = "INSERT INTO tbl_coffeesystem(cname, coffeetype, coffeesize)VALUES(?,?,?)";
           con.addRecord(sql, name, type, size);
           
        
        
    
    
    }
    public void viewOrder(){
         
        String votersQuery = "SELECT * FROM tbl_coffeesystem";
        String[] votersHeaders = {"ID", "NAME", "TYPE", "SIZE"};
        String[] votersColumns = {"cid", "cname", "coffeetype", "coffeesize"};
        config con = new config();
        con.viewRecords(votersQuery, votersHeaders, votersColumns);
        
        
        
        
        
    }
    
    public void updateOrder(){
        
        System.out.println("Enter id to Update:");
        int id = input.nextInt();
        
           
        System.out.println("Enter New Customer Name:");
           String name = input.next();
           
        System.out.println("Enter New Coffee Type:");
           String type = input.next();
        
        System.out.println("Enter New Coffee Size:");
           String size = input.next();
           
        
            config con = new config();
            String sqlUpdate = "UPDATE tbl_coffeesystem SET cname = ?, coffeetype = ?, coffeesize = ? WHERE cid = ?";
            con.updateRecord(sqlUpdate ,name ,type ,size ,id);
            
            
        
        
       
        
    }
    public void deleteOrder(){
        System.out.println("Enter id to Delete");
        int id = input.nextInt();
        
        config con = new config();
           String sqlDelete = "DELETE FROM tbl_coffeesystem WHERE cid = ?";
           con.deleteRecord(sqlDelete, id);
        
        
    }
 
   
}
