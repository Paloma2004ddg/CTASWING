/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ctaswing.vista;

import ctaswing.controlador.CabecerasControlador;
import ctaswing.controlador.DetallesControlador;
import ctaswing.modelo.Cabeceras;
import ctaswing.modelo.Detalles;

/**
 *
 * @author ALUMNO
 */
public class Frmcabdetvista {
   public static boolean agregar(Cabeceras cabecera){
        boolean valor = false;
        valor = CabecerasControlador.agregar(cabecera);
       return valor;
   }
   
    public static boolean agregardet(Detalles detalle){
        boolean valor = false;
        valor = DetallesControlador.agregar(detalle);
       return valor;
    }
   
   public static Cabeceras nuevoform(Cabeceras cab){
      return CabecerasControlador.nuevoformulario(cab);
  }
}
