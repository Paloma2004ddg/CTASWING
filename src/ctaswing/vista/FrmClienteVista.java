
package ctaswing.vista;

import ctaswing.modelo.Clientes;
import ctaswing.controlador.ClientesControlador;

public class FrmClienteVista {
    
   public static boolean agregar(Clientes cliente){
       System.out.println("1)"+cliente.getNombre_cliente());
       return ClientesControlador.agregar(cliente);
   }
   
   public static Clientes buscarId(Clientes cliente){
        return ClientesControlador.buscarId(cliente);
    }
    public static boolean eliminar (Clientes clientes){
        return ClientesControlador.eliminar(clientes);
    }
}
