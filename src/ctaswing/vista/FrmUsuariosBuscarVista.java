/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ctaswing.vista;

import ctaswing.controlador.UsuariosControlador;
import ctaswing.modelo.Usuarios;
import java.util.ArrayList;

/**
 *
 * @author ALUMNO
 */
public class FrmUsuariosBuscarVista {
    public static ArrayList<Usuarios> buscarNombre(String nombre){
        return UsuariosControlador.buscarNombre(nombre);
    }
    
}
