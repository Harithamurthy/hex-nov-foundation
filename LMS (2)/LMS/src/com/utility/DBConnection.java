package com.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    static Connection con;
    //Driver Loading
    public static Connection dbconnect(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            //IO.println("Driver Loaded...");
        }catch(ClassNotFoundException e){
            IO.println("Driver issue" +e.getMessage());
        }
        //Establishing connection
        try{
           con=DriverManager.getConnection(
                   "jdbc:mysql://localhost:3306/lms",
                   "root",
                   "Amirtha7*");
           //IO.println("Connection established at loc: "+con);
        } catch (Exception e) {
            IO.println("Connection issue: "+e.getMessage());
        }
        return con;
    }
    public static void dbclose(){
          try{
              if(!con.isClosed()){
                  con.close();
                  //IO.println("DB connection closed.");
              }
          } catch (SQLException e) {
              IO.println("DB close issue "+e.getMessage());
          }
    }
    void main(){
        DBConnection.dbconnect();
        DBConnection.dbclose();
    }
}
