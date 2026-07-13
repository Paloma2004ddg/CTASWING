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
public class Cabeceras {
    
    int id_cab;
    String cliente;

    public Cabeceras() {
    }

    public Cabeceras(int id_cab, String cliente) {
        this.id_cab = id_cab;
        this.cliente = cliente;
    }

    public int getId_cab() {
        return id_cab;
    }

    public void setId_cab(int id_cab) {
        this.id_cab = id_cab;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    
    
    
    
}
