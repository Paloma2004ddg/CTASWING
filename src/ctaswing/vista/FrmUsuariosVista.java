/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ctaswing.vista;

import ctaswing.controlador.UsuariosControlador;
import ctaswing.modelo.Usuarios;
import javax.swing.JOptionPane;

/**
 *
 * @author ALUMNO
 */
public class FrmUsuariosVista {
    
    public static Usuarios buscarId(Usuarios usuario){
        return UsuariosControlador.buscarId(usuario);
    }
    
    public static boolean agregar(Usuarios usuario){
        boolean valor = false;
        
        if(usuario.getNombre_usuario().equals("")){
            JOptionPane.showMessageDialog(null, "Nombre no puede estar vacio", "Mensaje del Sistema", JOptionPane.ERROR_MESSAGE);
        }
        else if(usuario.getUsuario_usuario().equals("")){
            JOptionPane.showMessageDialog(null, "Usuario no puede estar vacio", "Mensaje del Sistema", JOptionPane.ERROR_MESSAGE);
        }
        else if(usuario.getClave_usuario().equals("")){
            JOptionPane.showMessageDialog(null, "Clave no puede estar vacio", "Mensaje del Sistema", JOptionPane.ERROR_MESSAGE);
        }
        else{
            valor = UsuariosControlador.agregar(usuario);
        }
        return valor;
    }
    
    public static boolean modificar(Usuarios usuario){
        boolean valor = false;
        
        if(usuario.getNombre_usuario().equals("")){
            JOptionPane.showMessageDialog(null, "Nombre no puede estar vacio", "Mensaje del Sistema", JOptionPane.ERROR_MESSAGE);
        }
        else if(usuario.getUsuario_usuario().equals("")){
            JOptionPane.showMessageDialog(null, "Usuario no puede estar vacio", "Mensaje del Sistema", JOptionPane.ERROR_MESSAGE);
        }
        else if(usuario.getClave_usuario().equals("")){
            JOptionPane.showMessageDialog(null, "Clave no puede estar vacio", "Mensaje del Sistema", JOptionPane.ERROR_MESSAGE);
        }
        else{
            valor = UsuariosControlador.modificar(usuario);
        }
        return valor;
    }
    
    public static boolean eliminar (Usuarios usuario){
        return UsuariosControlador.eliminar(usuario);
    }
    
    public static void listar (String empresa, String usuario, String desde, String hasta){
        UsuariosControlador.listar(empresa, usuario, desde, hasta);
    }
}
