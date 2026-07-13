
package ctaswing.formularios;


import ctaswing.modelo.Clientes;
import ctaswing.controlador.ClientesControlador;

import ctaswing.vista.FrmClienteVista;



import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Examen extends javax.swing.JFrame {

    
    private DefaultTableModel modelo = new DefaultTableModel();
    private Clientes clientes = new Clientes();
    public Examen() {
        agregarColumnas();
        initComponents();
        jTable1.setModel(modelo);
        btn_cancelar.doClick();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txt_nombre = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txt_telefono = new javax.swing.JTextField();
        txt_ci = new javax.swing.JTextField();
        btn_cancelar = new javax.swing.JButton();
        btn_agregar = new javax.swing.JButton();
        btn_salir = new javax.swing.JButton();
        btn_eliminar = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txt_apellido = new javax.swing.JTextField();
        txt_correo = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txt_direccion = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        btn_añadir = new javax.swing.JButton();
        btn_modificar = new javax.swing.JButton();
        txt_id_cliente = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        btn_añadir1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 24)); // NOI18N
        jLabel1.setText("Carga de Clientes");

        jLabel3.setText("Nombre:");

        txt_nombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_nombreActionPerformed(evt);
            }
        });

        jLabel5.setText("CI:");

        jLabel6.setText("Correo:");

        txt_telefono.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_telefonoActionPerformed(evt);
            }
        });

        txt_ci.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_ciActionPerformed(evt);
            }
        });

        btn_cancelar.setText("Cancelar");
        btn_cancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_cancelarActionPerformed(evt);
            }
        });

        btn_agregar.setText("Agregar");
        btn_agregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_agregarActionPerformed(evt);
            }
        });

        btn_salir.setText("Salir");
        btn_salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_salirActionPerformed(evt);
            }
        });

        btn_eliminar.setText("Eliminar");
        btn_eliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_eliminarActionPerformed(evt);
            }
        });

        jLabel7.setText("Teléfono:");

        jLabel8.setText("Apellido:");

        txt_apellido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_apellidoActionPerformed(evt);
            }
        });

        txt_correo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_correoActionPerformed(evt);
            }
        });

        jLabel9.setText("Dirección");

        txt_direccion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_direccionActionPerformed(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(jTable1);

        btn_añadir.setText("+");
        btn_añadir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_añadirActionPerformed(evt);
            }
        });

        btn_modificar.setText("Modificar");
        btn_modificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_modificarActionPerformed(evt);
            }
        });

        txt_id_cliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_id_clienteActionPerformed(evt);
            }
        });

        jLabel4.setText("Buscar ID:");

        btn_añadir1.setText("Buscar");
        btn_añadir1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_añadir1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 364, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txt_apellido, javax.swing.GroupLayout.DEFAULT_SIZE, 136, Short.MAX_VALUE)
                    .addComponent(txt_correo)
                    .addComponent(txt_direccion))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_agregar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btn_modificar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btn_eliminar)
                .addGap(12, 12, 12)
                .addComponent(btn_cancelar)
                .addGap(49, 49, 49)
                .addComponent(btn_salir)
                .addGap(23, 23, 23))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(42, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 426, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel7))
                                .addGap(25, 25, 25)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txt_telefono)
                                    .addComponent(txt_ci)
                                    .addComponent(txt_nombre))))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(21, 21, 21)
                                        .addComponent(jLabel8))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(18, 18, 18)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel9)
                                            .addComponent(jLabel6))))
                                .addContainerGap(207, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txt_id_cliente, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(56, 56, 56))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btn_añadir)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btn_añadir1)
                        .addGap(129, 129, 129))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txt_id_cliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addGap(40, 40, 40))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txt_nombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_apellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6)
                    .addComponent(txt_correo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_ci, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_telefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7)
                    .addComponent(jLabel9)
                    .addComponent(txt_direccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_añadir)
                    .addComponent(btn_añadir1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 141, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_cancelar)
                    .addComponent(btn_agregar)
                    .addComponent(btn_salir)
                    .addComponent(btn_eliminar)
                    .addComponent(btn_modificar))
                .addGap(14, 14, 14))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    
    private int c;
    
    private void btn_agregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_agregarActionPerformed
        if (txt_nombre.getText().trim().isEmpty() ||
        txt_apellido.getText().trim().isEmpty() ||
        txt_ci.getText().trim().isEmpty() ||
        txt_correo.getText().trim().isEmpty() ||
        txt_telefono.getText().trim().isEmpty() ||
        txt_direccion.getText().trim().isEmpty()) {
        
        JOptionPane.showMessageDialog(null, 
                "No se puede guardar. Todos los campos son obligatorios.",
                "Campos incompletos",
                JOptionPane.WARNING_MESSAGE);
        
        return; // Detener la ejecución, NO guarda
    }
        
        clientes.setNombre_cliente(txt_nombre.getText());
        clientes.setApellido_cliente(txt_apellido.getText());
        clientes.setCi_cliente(txt_ci.getText());
        clientes.setCorreo_cliente(txt_correo.getText());
        clientes.setTelefono_cliente(txt_telefono.getText());
        clientes.setDireccion_cliente(txt_direccion.getText());
        boolean agregado = FrmClienteVista.agregar(clientes);
        btn_cancelar.doClick();
        txt_nombre.requestFocus();
        if (agregado) javax.swing.JOptionPane.showMessageDialog(null, "Se agregó correctamente");
        
    }//GEN-LAST:event_btn_agregarActionPerformed

    private void txt_nombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_nombreActionPerformed
         if(txt_nombre.getText().isEmpty()){
            JOptionPane.showMessageDialog(null, "Debe agregar el nombre de la persona");
       }else{
           txt_apellido.setEnabled(true);
           txt_apellido.requestFocus();
       }
    }//GEN-LAST:event_txt_nombreActionPerformed

    private void txt_ciActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_ciActionPerformed
         if(txt_ci.getText().isEmpty()){
            JOptionPane.showMessageDialog(null, "Debe agregar el ci de la persona");
       }else{
           txt_correo.setEnabled(true);
           txt_correo.requestFocus();
       }
    }//GEN-LAST:event_txt_ciActionPerformed

    private void txt_telefonoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_telefonoActionPerformed
         if(txt_telefono.getText().isEmpty()){
            JOptionPane.showMessageDialog(null, "Debe agregar el telefono de la persona");
       }else{
           txt_direccion.setEnabled(true);
           txt_direccion.requestFocus();
       }
    }//GEN-LAST:event_txt_telefonoActionPerformed

    private void btn_cancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_cancelarActionPerformed
       //Utilizo esto para una finalidad más (Ya no utilizo la vista para hacer la consulta si están vacios los campos)
        txt_nombre.requestFocus();
        txt_nombre.setEnabled(true);
        txt_apellido.setEnabled(false); //al darle btn_cancelar.doclick al principio
        txt_ci.setEnabled(false);       //Lo que hace es que inicie totalmente con casillas sin poder editar
        txt_correo.setEnabled(false);   //Hasta que se cargue algo en el campo habilitado.
        txt_direccion.setEnabled(false);
        txt_telefono.setEnabled(false);
        
        txt_nombre.setText("");
        txt_apellido.setText("");//Limpia los campos al darle click en cancelar
        txt_ci.setText("");
        txt_correo.setText("");
        txt_direccion.setText("");
        txt_telefono.setText("");
    }//GEN-LAST:event_btn_cancelarActionPerformed

    private void btn_eliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_eliminarActionPerformed
       clientes.setId_cliente(Integer.parseInt(txt_id_cliente.getText())); //convierto a integer lo que seria el string
        
        FrmClienteVista.eliminar(clientes); // le paso usuario que es el objeto que cargo
        JOptionPane.showMessageDialog(null, "Eliminado Correctamente");
        txt_id_cliente.requestFocus();
         
        
    }//GEN-LAST:event_btn_eliminarActionPerformed

    private void txt_apellidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_apellidoActionPerformed
        if(txt_apellido.getText().isEmpty()){ //aqui hago la consulta, si está vacío va a dar un mensaje
            JOptionPane.showMessageDialog(null, "Debe agregar el nombre de la persona");
       }else{
           txt_ci.setEnabled(true); //Sino va habilitar el otro campo
           txt_ci.requestFocus(); //Envía el puntero para escribir en el campo
        }
        
    }//GEN-LAST:event_txt_apellidoActionPerformed

    private void txt_correoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_correoActionPerformed
         if(txt_correo.getText().isEmpty()){
            JOptionPane.showMessageDialog(null, "Debe agregar el nombre de la persona");
       }else{
           txt_telefono.setEnabled(true);
           txt_telefono.requestFocus();
        }
    }//GEN-LAST:event_txt_correoActionPerformed

    private void txt_direccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_direccionActionPerformed
        if(txt_direccion.getText().isEmpty()){
            JOptionPane.showMessageDialog(null, "Debe agregar el nombre de la persona");
       }else{
           btn_añadir.doClick();
        }
    }//GEN-LAST:event_txt_direccionActionPerformed

    private void btn_salirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_salirActionPerformed
        dispose();
    }//GEN-LAST:event_btn_salirActionPerformed

    private void agregarColumnas(){
        modelo.addColumn("CI");
        modelo.addColumn("Nombre");
        modelo.addColumn("Apellido");  //Agrego las columnas en el Scroll
        modelo.addColumn("Correo");
        modelo.addColumn("Telefono");
        modelo.addColumn("Direccion");
        
    }
    private void btn_añadirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_añadirActionPerformed
            String cadena [] = new String[6];
            cadena[0] = txt_ci.getText();
            cadena[1] = txt_nombre.getText();
            cadena[2] = txt_apellido.getText();  //Agrego los datos en el Scroll
            cadena[3] = txt_correo.getText();
            cadena[4] = txt_telefono.getText();
            cadena[5] = txt_direccion.getText();
            modelo.addRow(cadena);
            this.txt_ci.setText(String.valueOf(c));
            deshabilitaredicion();
            //btn_cancelar.doClick();
        
    }//GEN-LAST:event_btn_añadirActionPerformed

    
    private void deshabilitaredicion(){
        txt_nombre.setEnabled(false);
        txt_apellido.setEnabled(false);
        txt_ci.setEnabled(false);
        txt_correo.setEnabled(false);
        txt_direccion.setEnabled(false);
        txt_telefono.setEnabled(false);
    }
    private void btn_modificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_modificarActionPerformed
        clientes.setNombre_cliente(txt_nombre.getText());
        clientes.setApellido_cliente(txt_apellido.getText());
        clientes.setCi_cliente(txt_ci.getText());
        clientes.setCorreo_cliente(txt_correo.getText());
        clientes.setTelefono_cliente(txt_telefono.getText());
        clientes.setDireccion_cliente(txt_direccion.getText());
        ClientesControlador.modificar(clientes);
         btn_cancelar.doClick();
        txt_nombre.requestFocus();
        JOptionPane.showMessageDialog(null, "Modificado Correctamente");
    }//GEN-LAST:event_btn_modificarActionPerformed

    private void txt_id_clienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_id_clienteActionPerformed
       buscarId();
       txt_nombre.setEnabled(true);
       txt_nombre.requestFocus();
    }//GEN-LAST:event_txt_id_clienteActionPerformed

    private void btn_añadir1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_añadir1ActionPerformed
        FrmClientesBuscar frmBuscar = new FrmClientesBuscar(this, true);
        
        frmBuscar.setVisible(true);
        
        Clientes clienteseleccionado = frmBuscar.getReturnStatus();
        
        if(clienteseleccionado != null){
            txt_id_cliente.setText(String.valueOf(clienteseleccionado.getId_cliente()));
            txt_nombre.setText(String.valueOf(clienteseleccionado.getNombre_cliente()));
            txt_apellido.setText(String.valueOf(clienteseleccionado.getApellido_cliente()));
            txt_ci.setText(String.valueOf(clienteseleccionado.getCi_cliente()));
            txt_correo.setText(String.valueOf(clienteseleccionado.getCorreo_cliente()));
            txt_telefono.setText(String.valueOf(clienteseleccionado.getTelefono_cliente()));
            txt_direccion.setText(String.valueOf(clienteseleccionado.getDireccion_cliente()));
            clientes = clienteseleccionado;
        }
    }//GEN-LAST:event_btn_añadir1ActionPerformed

   
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Examen.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Examen.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Examen.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Examen.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Examen().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_agregar;
    private javax.swing.JButton btn_añadir;
    private javax.swing.JButton btn_añadir1;
    private javax.swing.JButton btn_cancelar;
    private javax.swing.JButton btn_eliminar;
    private javax.swing.JButton btn_modificar;
    private javax.swing.JButton btn_salir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField txt_apellido;
    private javax.swing.JTextField txt_ci;
    private javax.swing.JTextField txt_correo;
    private javax.swing.JTextField txt_direccion;
    private javax.swing.JTextField txt_id_cliente;
    private javax.swing.JTextField txt_nombre;
    private javax.swing.JTextField txt_telefono;
    // End of variables declaration//GEN-END:variables


    private void buscarId(){
        if(txt_id_cliente.getText().equals("")){//si lo que hay en el test id es vacio se asigna el valor 0
            txt_id_cliente.setText("0");
        }
        clientes.setId_cliente(Integer.parseInt(txt_id_cliente.getText()));
        clientes.setNombre_cliente(txt_nombre.getText());
        clientes.setApellido_cliente(txt_apellido.getText());
        clientes.setCi_cliente(txt_ci.getText());
        clientes.setCorreo_cliente(txt_correo.getText());
        clientes.setTelefono_cliente(txt_telefono.getText());
        clientes.setDireccion_cliente(txt_direccion.getText());
        
        clientes = FrmClienteVista.buscarId(clientes);
        
        txt_id_cliente.setText(String.valueOf(clientes.getId_cliente()));
        txt_nombre.setText(clientes.getNombre_cliente());
        txt_apellido.setText(clientes.getApellido_cliente());
        txt_ci.setText(clientes.getCi_cliente());
        txt_correo.setText(clientes.getCorreo_cliente());
        txt_telefono.setText(clientes.getTelefono_cliente());
        txt_direccion.setText(clientes.getDireccion_cliente());
        txt_nombre.requestFocus();
        
        if(clientes.getId_cliente() == 0){
            btn_agregar.setEnabled(false);
            btn_modificar.setEnabled(true);
            btn_eliminar.setEnabled(true);
        }
        else{//en caso que se hayan recuperado datos agrego bloqueos y dsbloqueos a ciertos botones
            btn_agregar.setEnabled(false);
            btn_modificar.setEnabled(true);
            btn_eliminar.setEnabled(true);
        }
                
    }
}
