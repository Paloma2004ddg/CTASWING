
package ctaswing.vista;

import ctaswing.modelo.Clientes;
import ctaswing.controlador.ClientesControlador;

import java.util.ArrayList;

public class FrmClienteBuscarVista {
    
    public static ArrayList<Clientes> encontrarnombre(String nombre){
        return ClientesControlador.encontrarnombre(nombre);
    }
    
}
