
package main.EmpleadosDAL;


import java.sql.*;

public class conexion {
    

    Connection conn ;
    String URL = "jdbc:mysql://localhost:3306/Empleados";
    String user = "root";
    String pass = "123456789";
    
    
    public Connection conexion(){
    
        try {
             Class.forName("com.mysql.jdbc.Driver");
             conn = DriverManager.getConnection(URL,user,pass);
             System.out.println("Conexion establecida");
             
        } catch (Exception e) {
            System.out.println("Error");
        }
        return conn;
        
    }
    
    public int ejecutarSentenciaSQL(String strSentenciasSQL){
    
        try {
            
            conexion();
            PreparedStatement pstm = conn.prepareStatement(strSentenciasSQL);   
            pstm.execute();
            return 1;
            
        } catch (Exception e) {
        }
        System.out.println("Error");
        return 0;
    }
    
    public ResultSet ConsultarRegistro(String strSentenciasSQL){
    
        try {
            PreparedStatement pstm = conn.prepareStatement(strSentenciasSQL);
            ResultSet respuesta = pstm .executeQuery(); 
            return respuesta ;
            
            
        } catch (Exception e) {
        
            System.out.println(e);
            return null;
        }
    
    }
    
    
    
}
