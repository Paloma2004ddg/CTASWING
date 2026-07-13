/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ctaswing.controlador;

//import ctaswing.modelo.Cabeceras;
import ctaswing.modelo.Detalles;
import ctaswing.utiles.Conexion;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ALUMNO
 */
public class DetallesControlador {

    
    public static boolean agregar(Detalles detalle){
        boolean valor = false;//se da por falso por si tenga un error
        
        if(Conexion.conectar()){
            String sql = "insert into detalle(id_cab_det, id_det, producto, cantidad) values (" + detalle.getId_cab_det() + "," + detalle.getId_det() + ",'" + detalle.getProducto() + "'," + detalle.getCantidad() + ")";
                    
                    try{
                        Conexion.getST().executeUpdate(sql);
                        valor = true;//aqui se da true cuando se sabe que se hizo la insercion correctamente
                    }
                    catch(SQLException ex){
                        Logger.getLogger(CabecerasControlador.class.getName()).log(Level.SEVERE, null, ex);
                    }
        }
        return valor;
    }
    
}
