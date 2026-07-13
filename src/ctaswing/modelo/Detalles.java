/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ctaswing.modelo;

/**
 *
 * @author ALUMNO
 */
public class Detalles {
   
    int id_cab_det;
    int id_det;
    String producto;
    int cantidad;
    

    public Detalles() {
    }

    public Detalles(int id_cab_det, int id_det, String producto, int cantidad) {
        this.id_cab_det = id_cab_det;
        this.id_det = id_det;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public int getId_cab_det() {
        return id_cab_det;
    }

    public void setId_cab_det(int id_cab_det) {
        this.id_cab_det = id_cab_det;
    }

    public int getId_det() {
        return id_det;
    }

    public void setId_det(int id_det) {
        this.id_det = id_det;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

   

   
    
    
    
}
