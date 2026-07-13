
package ctaswing.controlador;


import ctaswing.modelo.Clientes;
import ctaswing.utiles.Conexion;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;


public class ClientesControlador {
    
    
    public static boolean agregar (Clientes cliente){
       boolean valor =false;
         if(Conexion.conectar()){
       System.out.println("2)"+cliente.getNombre_cliente());
             String sql = "insert into cliente (nombre_cliente, apellido_cliente, ci_cliente, telefono_cliente, correo_cliente, direccion_cliente)"
                            +"values('"+cliente.getNombre_cliente()+ "','"                     
                            +cliente.getApellido_cliente()+"','"
                            +cliente.getCi_cliente()+"','"
                            +cliente.getTelefono_cliente()+"','"
                            +cliente.getCorreo_cliente()+"','"
                            +cliente.getDireccion_cliente()+"')";
             System.out.println(sql);
             
             try{
                Conexion.getST().executeUpdate(sql);
                valor = true; // aqui se da true cuando se sabe que se hizo la insercion correctamente
            }catch(SQLException ex){
                Logger.getLogger(ClientesControlador.class.getName()).log(Level.SEVERE, null, ex);
            }
         }
        return valor;
    }
    
    /*public static boolean modificar(Clientes cliente) {
    boolean valor = false;

    if (Conexion.conectar()) {
        String sql = "UPDATE cliente SET "
                + "nombre_cliente = ?, "
                + "apellido_cliente = ?, "
                + "telefono_cliente = ?, "
                + "correo_cliente = ?, "
                + "direccion_cliente = ? "
                + "WHERE ci_cliente = ?";

        try  {
            PreparedStatement ps = Conexion.prepareStatement(sql);
            ps.setString(1, cliente.getNombre_cliente());
            ps.setString(2, cliente.getApellido_cliente());
            ps.setString(3, cliente.getTelefono_cliente());
            ps.setString(4, cliente.getCorreo_cliente());
            ps.setString(5, cliente.getDireccion_cliente());
            ps.setString(6, cliente.getCi_cliente());

            ps.executeUpdate();
            valor = true;

        } catch (SQLException ex) {
            Logger.getLogger(ClientesControlador.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    return valor;
}*/

    
     public static boolean modificar (Clientes cliente){
        boolean valor =false; // se da por falso por si tenga error
        if(Conexion.conectar()){
            
            
            try{
                String sql = "UPDATE cliente SET "  
            + "nombre_cliente='" + cliente.getNombre_cliente() + "', "  
            + "apellido_cliente='" + cliente.getApellido_cliente() + "', "
            + "ci_cliente='" + cliente.getCi_cliente()+ "', "
            + "telefono_cliente='" + cliente.getTelefono_cliente() + "', "
            + "correo_cliente='" + cliente.getCorreo_cliente() + "', "
            + "direccion_cliente='" + cliente.getDireccion_cliente() + "' "
            + "WHERE id_cliente=" + cliente.getId_cliente();
                System.out.println("Ejecutando: " + sql);

        
                Conexion.getST().executeUpdate(sql);
                valor = true; // aqui se da true cuando se sabe que se hizo la insercion correctamente
            }catch(SQLException ex){
                Logger.getLogger(ClientesControlador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return valor;
     }
     
     public static Clientes buscarId(Clientes cliente){
        if(Conexion.conectar()){
            String sql = "select * from cliente where id_cliente = '" + cliente.getId_cliente()+ "'";
            
            try{
                ResultSet rs = Conexion.getST().executeQuery(sql);
                if(rs.next()){//si existe datos los tomo y los guardo dentro de usuario
                    cliente.setNombre_cliente(rs.getString("nombre_cliente"));
                    cliente.setApellido_cliente(rs.getString("apellido_cliente"));
                    cliente.setCi_cliente(rs.getString("ci_cliente"));
                    cliente.setCorreo_cliente(rs.getString("correo_cliente"));
                    cliente.setTelefono_cliente(rs.getString("telefono_cliente"));
                    cliente.setDireccion_cliente(rs.getString("direccion_cliente"));
                    
                }
                else{
                    cliente.setId_cliente(0);
                    cliente.setNombre_cliente("");
                    cliente.setApellido_cliente("");
                    cliente.setCi_cliente("");
                    cliente.setCorreo_cliente("");
                    cliente.setTelefono_cliente("");
                    cliente.setDireccion_cliente("");
                    
                }
            }
            catch(SQLException ex){
                Logger.getLogger(UsuariosControlador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return cliente;
    }
     
     
      public static boolean eliminar (Clientes cliente){
        boolean valor =false; // se da por falso por si tenga error
        
        if(Conexion.conectar()){ // aqui se pregunta si la variable valor retorna un valor true
            String sql = "delete from cliente where id_cliente = " + cliente.getId_cliente();
            
            try{
                Conexion.getST().executeUpdate(sql);
                valor = true; // aqui se da true cuando se sabe que se hizo la insercion correctamente
            }
            catch(SQLException ex){
                Logger.getLogger(ClientesControlador.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return valor;
    }
     
     
     public static ArrayList<Clientes> encontrarnombre(String nombre){
        ArrayList<Clientes> clientes = new ArrayList<>();
        if(Conexion.conectar()){
            String sql = "select * from cliente where upper(nombre_cliente) like '%" + nombre.toUpperCase() + "%'";
            
            try{
                ResultSet rs = Conexion.getST().executeQuery(sql);
                while (rs.next()){
                    clientes.add(new Clientes(rs.getInt("id_cliente"),
                    rs.getString("nombre_cliente"),
                    rs.getString("apellido_cliente"),
                    rs.getString("ci_cliente"),
                    rs.getString("correo_cliente"),
                    rs.getString("telefono_cliente"),
                    rs.getString("direccion_cliente")));
                }
            }
            catch(SQLException ex){
                Logger.getLogger(ClientesControlador.class.getName()).log(Level.SEVERE, null, ex);
            }
            Conexion.cerrar();
        }
        return clientes;
    }
}
