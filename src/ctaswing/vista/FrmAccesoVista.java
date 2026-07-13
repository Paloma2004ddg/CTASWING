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
public class FrmAccesoVista {
    
    public static boolean validadAcceso(Usuarios usuario){
        boolean valor = false;
        
        if(usuario.getUsuario_usuario().equals("")){
            JOptionPane.showMessageDialog(null, "Usuario no puede estar vacio", "Mensaje del Sistema", JOptionPane.ERROR_MESSAGE);
        }
        else if(usuario.getClave_usuario().equals("")){
           JOptionPane.showMessageDialog(null, "Clave no puede estar vacio", "Mensaje del Sistema", JOptionPane.ERROR_MESSAGE); 
        }
        else{
            if(UsuariosControlador.validarAcceso(usuario)){
                valor = true;
            }
            else{
                JOptionPane.showMessageDialog(null, "Credencial invalida", "Mensaje del Sistema", JOptionPane.ERROR_MESSAGE);
            }
        }
        return valor;
    }
    
}
