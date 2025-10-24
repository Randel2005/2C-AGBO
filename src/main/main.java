package main;

import config.config;
import java.util.Scanner;

public class main {

   private static void viewtbl_agent() {
    String votersQuery = "SELECT * FROM tbl_agent";
    String[] votersHeaders = {"ID", "Name", "Phone", "Email"};
    String[] votersColumns = {"ID", "Name", "Phone", "Email"};

    config db = new config();
    db.viewRecords(votersQuery, votersHeaders, votersColumns);
}
   
   //////////////////////
   
   
   public static void viewUsers() {
        String Query = "SELECT * FROM tbl_user";
        
        String[] votersHeaders = {"ID", "Name", "Email", "Type", "Status"};
        String[] votersColumns = {"u_id", "u_name", "u_email", "u_type", "u_status"};
        config db = new config();
        db.viewRecords(Query, votersHeaders, votersColumns);
    }

   
   ////////////////////////////
   

    public static void main(String[] args) {
    
        login();
        
    
    }
    public static void unani() {
        
        {
        Scanner sc = new Scanner(System.in);

        config db = new config();
        db.connectDB();

        System.out.println("---WELCOME TO LIFE INSURANCE SYSTEM---");
        System.out.println("1. Agent");
        System.out.println("2. View Agent");
        System.out.println("3. Update Agent");
        System.out.println("4. Delete Agent");
        System.out.println("5. Costumer");
        System.out.println("6. Insurance");
        System.out.println("7. Payment");
        System.out.println("8. Claim");
        System.out.print("Enter your Choice: ");
        int resp = sc.nextInt();
        sc.nextLine();  // consume newline

        switch (resp) {
            case 1:
                System.out.print("Enter Agent name: ");
                String Name = sc.nextLine();
                System.out.print("Enter Phone: ");
                String Phone = sc.nextLine();
                System.out.print("Enter Email: ");
                String Email = sc.nextLine();
                

                String agentSql = "INSERT INTO tbl_agent(Name, Phone, Email) VALUES(?, ?, ?)";
                db.addRecord(agentSql, Name, Phone, Email);

                System.out.println("Agent added successfully!");
                break;


            case 2:
                System.out.println("--- View Agent ---");
                viewtbl_agent();
                break;

            case 3:
                viewtbl_agent();
                System.out.print("Enter Agent ID to Update: ");
                String ID = sc.nextLine();
               
                System.out.print("Enter New Agent Name: ");
                String name = sc.nextLine();
                System.out.print("Enter New Phone: ");
                String phone = sc.nextLine();
                System.out.print("Enter New Email: ");
                String email = sc.nextLine();
                

                String sqlUpdate = "UPDATE tbl_agent Set Name = ?,Phone = ?,Email = ? WHERE ID = ?";
                db.updateRecord(sqlUpdate,name,phone,email,ID);
                break;
             
            case 4:  
                viewtbl_agent();
                System.out.print("Enter Agent ID to Delete: ");
                int deleteID = sc.nextInt();  
   
                String sqlDelete = "DELETE FROM tbl_agent WHERE ID = ?";
                db.deleteRecord(sqlDelete,deleteID );
 
                break;

            default:
                System.out.println("Invalid choice. Please select a valid option.");
                break;
        }

        sc.close();
    }
        
    }
    
    
    ////////////////////////////
    
    public static void login() {
        config db = new config();
        db.connectDB();
        int choice;
        char cont;
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("===== MAIN MENU =====");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter email: ");
                    String em = sc.next();
                    System.out.print("Enter Password: ");
                    String pas = sc.next();
                    
                    while (true) {
                            
                            String qry = "SELECT * FROM tbl_user WHERE u_email = ? AND u_pass = ?";
                            java.util.List<java.util.Map<String, Object>> result = db.fetchRecords(qry, em, pas);
                            
                            
                            if (result.isEmpty()) {
                                System.out.println("INVALID CREDENTIALS");
                                break;
                            } else {
                                java.util.Map<String, Object> user = result.get(0);
                                String stat = user.get("u_status").toString();
                                String type = user.get("u_type").toString();
                                if(stat.equals("Pending")){
                                    System.out.println("Account is Pending, Contact tha Admin!");
                                    break;
                                }else{
                                    System.out.println("LOGIN SUCCESS!");
                                    if(type.equals("Admin")){
                                        System.out.println("WELCOME TO ADMIN DASHBOARD");
                                        System.out.println("1. Approve Account!");
                                        int respo = sc.nextInt();
                                        
                                            switch(respo){
                                                case 1:
                                                    viewUsers();
                                                    System.out.print("Enter ID to Approve: ");
                                                    int ids = sc.nextInt();
                                                    
                                                    String sql = "UPDATE tbl_user SET u_status = ? WHERE u_id = ?";
                                                    db.updateRecord(sql, "Approved", ids);
                                                    break;
                                            }
                                    }else if(type.equals("Agent")){
                                        System.out.println("WELCOME TO AGENT DASHBOARD");
                                        unani();
                                    }
                                    
                                    break;
                                }
                                
                            }
                        }
                    
                    break;

                case 2:
                    System.out.print("Enter user name: ");
                    String name = sc.next();
                    System.out.print("Enter user email: ");
                    String email = sc.next();
                    
                    
                        while (true) {
                            
                            String qry = "SELECT * FROM tbl_user WHERE u_email = ?";
                            java.util.List<java.util.Map<String, Object>> result = db.fetchRecords(qry, email);

                            if (result.isEmpty()) {
                                break;
                            } else {
                                System.out.print("Email already exists, Enter other Email: ");
                                email = sc.next();
                            }
                        }

                    
                    System.out.print("Enter user Type (1 - Admin/2 -Agent): ");
                    int type = sc.nextInt();
                        while(type > 2 || type < 1){
                            System.out.print("Invalid, choose between 1 & 2 only: ");
                            type = sc.nextInt();
                        }
                    String tp = "";
                        if(type == 1){
                            tp = "Admin";
                        }else{
                            tp = "Agent";
                        }
                    
                    System.out.print("Enter Password: ");
                    String pass = sc.next();
                    
                    String sql = "INSERT INTO tbl_user(u_name, u_email, u_type, u_status, u_pass) VALUES (?, ?, ?, ?, ?)";
                    db.addRecord(sql, name, email, tp, "Pending", pass);
                    break;

                case 3:
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

            System.out.print("Do you want to continue? (Y/N): ");
            cont = sc.next().charAt(0);

        } while (cont == 'Y' || cont == 'y');

        System.out.println("Thank you! Program ended.");
    }
    
    ////////////////////////////
}
