/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package studentmanagementsystem;

import java.sql.*;
import javax.swing.JOptionPane;

/**
 *
 * @author Administrator
 */
public class Connector {
     public Connection dbconn;
    private String  msgout;
    /** Creates a new instance of Connector */
//    public Connector(String db) {
//        dbInfo = db;
//    }
    
    public Connector() {
    }
    
    public void databaseConnect( ) {
        
        try {
//    //            
            String url = "jdbc:mysql://localhost:3306/personal_details_db";
            Class.forName( "com.mysql.jdbc.Driver" );
            dbconn = DriverManager.getConnection( url,"root","");
            msgout = ( "Connection successful\n" );
            display (msgout);
            
            
            // Password ThankUJesus4Euniface
        }
        catch ( ClassNotFoundException cnfex ) {
            // process ClassNotFoundExceptions here
            cnfex.printStackTrace();
            msgout =  "Connection unsuccessful\n" +
            cnfex.toString() ;
            display(msgout);
        }
        catch ( SQLException sqlex ) {
            // process SQLExceptions here
            sqlex.printStackTrace();
            msgout =  "Connection unsuccessful\n" +
            sqlex.toString() ;
            display(msgout);
        }
        catch ( Exception excp ) {
            // process remaining Exceptions here
            excp.printStackTrace();
            msgout =  excp.toString() ;
            display(msgout);
        }
    }
    
    public Statement create (){
        Statement stmt = null;
         try {
            stmt = dbconn.createStatement();
        }catch (SQLException ex) {
            display(ex.getMessage( ));
        }
        return stmt;
    }
    public Connection getConnection(){
        return dbconn;
    }
    public void display( String msg ) {
        JOptionPane.showMessageDialog(null, msg);
    }
}
