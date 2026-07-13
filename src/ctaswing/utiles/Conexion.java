
package ctaswing.utiles;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ALUMNO
 */
public class Conexion {
    
    private static String driver = "org.postgresql.Driver";
    private static String servidor = "localhost";
    private static String puerto = "5434";
    private static String baseDato = "uninorte_bd";
    private static String usuario = "postgres";
    private static String clave = "12345";
    private static Connection conn;
    private static Statement st;
    
    public static boolean conectar(){
        boolean valor = false;
        try{
            Class.forName(driver);
            String url = "jdbc:postgresql://" + servidor + ":" + puerto + "/" + baseDato;
            conn = DriverManager.getConnection(url,usuario, clave);
            st = conn.createStatement();
            valor = true;
            
            
            DatabaseMetaData infoBD = conn.getMetaData();
            System.out.println("Estamos conectados a " + infoBD.getDatabaseProductName());
            System.out.println("Version " + infoBD.getDatabaseProductVersion());
            
        }
        catch(ClassNotFoundException ex){
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
        catch(SQLException ex){
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
        return valor;
    }
    
    public static boolean cerrar(){
        boolean valor = false;
        try{
            st.close();
            conn.close();
        }
        catch(SQLException ex){
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
        return valor;
    }
    
    public static Connection getConn(){
        return conn;
    }
    public static Statement getST(){
        return st;
    }
    //necesario para poder probar con la ejecucion la conexion a la BD
    
    public static void main(String[] args){
        
        Conexion.conectar();
    }

    public static Connection obtenerConexion() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    
}
