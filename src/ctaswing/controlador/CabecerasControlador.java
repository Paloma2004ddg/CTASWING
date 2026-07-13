/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ctaswing.controlador;

import ctaswing.modelo.Cabeceras;
import ctaswing.utiles.Conexion;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ALUMNO
 */
public class CabecerasControlador {
    public static boolean agregar (Cabeceras cabecera){
        boolean valor = false;
        if(Conexion.conectar()){
            String sql = "insert into cabecera (cliente) values ('" + cabecera.getCliente() + "')";
            
            try{
                Conexion.getST().executeUpdate(sql);
                valor = true;
            }catch(SQLException ex){
                Logger.getLogger(CabecerasControlador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return valor;
    }
    public static Cabeceras nuevoformulario(Cabeceras cab){
        if(Conexion.conectar()){
            String sql = "select max(id_cab) as ultimo from cabecera";
            
            try{
                ResultSet rs = Conexion.getST().executeQuery(sql);
                if(rs.next()){
                    cab.setId_cab(rs.getInt("ultimo"));
                }
            }
            catch(SQLException ex){
                Logger.getLogger(CabecerasControlador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return cab;
    }
    
}
