/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package source;

import static gui.Home.log1;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;

public class MySQL {
    
    private static Connection connection;
    
    static{
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3307/sms_db_new", "root", "piyumi123@Gaya");
        } catch (Exception e) {
            log1.warning(e.toString());
        }
    }
    
    
    public static ResultSet execute(String query){
        try {
            
            Statement s = connection.createStatement();
            
            if(query.startsWith("SELECT")){
                ResultSet resultset = s.executeQuery(query);
                return resultset;
            }else{
                int result = s.executeUpdate(query);
                return null;
            }
            
        } catch (Exception e) {
            log1.warning(e.toString());
            return null;
        }
    }
}
