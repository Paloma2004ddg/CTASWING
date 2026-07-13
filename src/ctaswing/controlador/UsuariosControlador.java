/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ctaswing.controlador;


import ctaswing.utiles.Conexion;
import java.sql.ResultSet;
import java.sql.SQLException;
import ctaswing.modelo.Usuarios;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.view.JasperViewer;

/**
 *
 * @author ALUMNO
 */
public class UsuariosControlador {

    public static boolean validarAcceso(Usuarios usuario) {
        boolean valor = false;

        if (Conexion.conectar()) {
            String sql = "select * from usuarios where usuario_usuario = '" + usuario.getUsuario_usuario() + "' and clave_usuario = '" + usuario.getClave_usuario() + "'";
        
            try {
                    ResultSet rs = Conexion.getST().executeQuery(sql);
                    if (rs.next()) {
                        valor = true;
                    }
                } catch (SQLException ex) {
                    Logger.getLogger(UsuariosControlador.class.getName()).log(Level.SEVERE, null, ex);
                }
        }
        return valor;
    }
    
    public static Usuarios buscarId(Usuarios usuario){
        if(Conexion.conectar()){
            String sql = "select * from usuarios where id_usuario = '" + usuario.getId_usuario() + "'";
            
            try{
                ResultSet rs = Conexion.getST().executeQuery(sql);
                if(rs.next()){//si existe datos los tomo y los guardo dentro de usuario
                    usuario.setNombre_usuario(rs.getString("nombre_usuario"));
                    usuario.setUsuario_usuario(rs.getString("usuario_usuario"));
                    usuario.setClave_usuario(rs.getString("clave_usuario"));
                }
                else{
                    usuario.setId_usuario(0);
                    usuario.setNombre_usuario("");
                    usuario.setUsuario_usuario("");
                    usuario.setClave_usuario("");
                    
                }
            }
            catch(SQLException ex){
                Logger.getLogger(UsuariosControlador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return usuario;
    }
    
    public static boolean agregar (Usuarios usuario){
        boolean valor =false;
        
        if(Conexion.conectar()){
            String sql = "insert into usuarios (nombre_usuario, usuario_usuario, clave_usuario)"
                    + "values ('" + usuario.getNombre_usuario() + "','"
                    + usuario.getUsuario_usuario() + "','"
                    + usuario.getClave_usuario() + "')";
            try{
                Conexion.getST().executeUpdate(sql);
                valor = true; // aqui se da true cuando se sabe que se hizo la insercion correctamente
            }
            catch(SQLException ex){
                Logger.getLogger(UsuariosControlador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return valor;
    }
    
    public static boolean modificar (Usuarios usuario){
        boolean valor =false; // se da por falso por si tenga error
        
        if(Conexion.conectar()){ // aqui se pregunta si la variable valor retorna un valor true
            String sql = "update usuarios set nombre_usuario = '" + usuario.getNombre_usuario() + "',"
                    + "usuario_usuario = '" + usuario.getUsuario_usuario() + "',"
                    + "clave_usuario = '" + usuario.getClave_usuario() + "'"
                    + "where id_usuario = " + usuario.getId_usuario();
            try{
                Conexion.getST().executeUpdate(sql);
                valor = true; // aqui se da true cuando se sabe que se hizo la insercion correctamente
            }
            catch(SQLException ex){
                Logger.getLogger(UsuariosControlador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return valor;
    }
    
    public static boolean eliminar (Usuarios usuario){
        boolean valor =false; // se da por falso por si tenga error
        
        if(Conexion.conectar()){ // aqui se pregunta si la variable valor retorna un valor true
            String sql = "delete from usuarios where id_usuario = " + usuario.getId_usuario();
            
            try{
                Conexion.getST().executeUpdate(sql);
                valor = true; // aqui se da true cuando se sabe que se hizo la insercion correctamente
            }
            catch(SQLException ex){
                Logger.getLogger(UsuariosControlador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return valor;
    }
    
    public static ArrayList<Usuarios> buscarNombre(String nombre){
        ArrayList<Usuarios> usuarios = new ArrayList<>();
        if(Conexion.conectar()){
            String sql = "select * from usuarios where upper(nombre_usuario) like '%" + nombre.toUpperCase() + "%'";
            
            try{
                ResultSet rs = Conexion.getST().executeQuery(sql);
                while (rs.next()){
                    usuarios.add(new Usuarios(rs.getInt("id_usuario"),
                    rs.getString("nombre_usuario"),
                    rs.getString("usuario_usuario"),
                    rs.getString("clave_usuario")));
                }
            }
            catch(SQLException ex){
                Logger.getLogger(UsuariosControlador.class.getName()).log(Level.SEVERE, null, ex);
            }
            Conexion.cerrar();
        }
        return usuarios;
    }
    
    public static void listar (String empresa, String usuario, String desde, String hasta){
        try{
            Conexion.conectar();
            JasperReport reporte = (JasperReport) JRLoader.loadObject("rpt/usuarios.jasper");
            Map<String, Object> parametros = new HashMap<String, Object>();
            parametros.put("EMPRESA", empresa);
            parametros.put("USUARIOS", usuario);
            parametros.put("DESDE_ID", Integer.parseInt(desde));
            parametros.put("HASTA_ID", Integer.parseInt(hasta));
            
            JasperPrint jasperPrint = JasperFillManager.fillReport(reporte, parametros, Conexion.getConn());
            JasperViewer visor = new JasperViewer(jasperPrint, false);
            visor.setTitle("Impresion de Usuarios");
            visor.setVisible(true);
                       
        }
        catch(JRException ex){
            
            ex.printStackTrace();
        }
        Conexion.cerrar();
    }
    
}
