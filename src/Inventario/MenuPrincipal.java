package Inventario;

import javax.swing.JOptionPane;
import java.util.logging.Logger;

public class MenuPrincipal extends javax.swing.JFrame {
    
    private static final Logger logger = Logger.getLogger(MenuPrincipal.class.getName());
    private Inventario instanciaDatos;
    
    public MenuPrincipal() {
        initComponents();
        this.setLocationRelativeTo(null);
        instanciaDatos = Inventario.getInstancia();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        BTN_Agregar = new javax.swing.JButton();
        BTN_Buscar = new javax.swing.JButton();
        BTN_Eliminar = new javax.swing.JButton();
        BTN_Registrar = new javax.swing.JButton();
        BTN_Reportes = new javax.swing.JButton();
        BTN_DatosDesarrollador = new javax.swing.JButton();
        BTN_Bitacora = new javax.swing.JButton();
        BTN_Salir = new javax.swing.JButton();
        BTN_Reportes1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 550));
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        BTN_Agregar.setBackground(new java.awt.Color(255, 255, 255));
        BTN_Agregar.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        BTN_Agregar.setForeground(new java.awt.Color(0, 0, 0));
        BTN_Agregar.setText("Agregar Producto");
        BTN_Agregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_AgregarActionPerformed(evt);
            }
        });
        jPanel1.add(BTN_Agregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 20, 230, 60));

        BTN_Buscar.setBackground(new java.awt.Color(255, 255, 255));
        BTN_Buscar.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        BTN_Buscar.setForeground(new java.awt.Color(0, 0, 0));
        BTN_Buscar.setText("Buscar Producto");
        BTN_Buscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_BuscarActionPerformed(evt);
            }
        });
        jPanel1.add(BTN_Buscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 20, 240, 60));

        BTN_Eliminar.setBackground(new java.awt.Color(255, 255, 255));
        BTN_Eliminar.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        BTN_Eliminar.setForeground(new java.awt.Color(0, 0, 0));
        BTN_Eliminar.setText("Eliminar Producto");
        BTN_Eliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_EliminarActionPerformed(evt);
            }
        });
        jPanel1.add(BTN_Eliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 100, 230, 60));

        BTN_Registrar.setBackground(new java.awt.Color(255, 255, 255));
        BTN_Registrar.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        BTN_Registrar.setForeground(new java.awt.Color(0, 0, 0));
        BTN_Registrar.setText("Registrar Venta");
        BTN_Registrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_RegistrarActionPerformed(evt);
            }
        });
        jPanel1.add(BTN_Registrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 100, 240, 60));

        BTN_Reportes.setBackground(new java.awt.Color(255, 255, 255));
        BTN_Reportes.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        BTN_Reportes.setForeground(new java.awt.Color(0, 0, 0));
        BTN_Reportes.setText("Reporte de stock");
        BTN_Reportes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_ReportesActionPerformed(evt);
            }
        });
        jPanel1.add(BTN_Reportes, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 180, 230, 60));

        BTN_DatosDesarrollador.setBackground(new java.awt.Color(255, 255, 255));
        BTN_DatosDesarrollador.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        BTN_DatosDesarrollador.setForeground(new java.awt.Color(0, 0, 0));
        BTN_DatosDesarrollador.setText("Ver Datos del desarrollador");
        BTN_DatosDesarrollador.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_DatosDesarrolladorActionPerformed(evt);
            }
        });
        jPanel1.add(BTN_DatosDesarrollador, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 260, 230, 60));

        BTN_Bitacora.setBackground(new java.awt.Color(255, 255, 255));
        BTN_Bitacora.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        BTN_Bitacora.setForeground(new java.awt.Color(0, 0, 0));
        BTN_Bitacora.setText(" Bitácora");
        BTN_Bitacora.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_BitacoraActionPerformed(evt);
            }
        });
        jPanel1.add(BTN_Bitacora, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 260, 240, 60));

        BTN_Salir.setBackground(new java.awt.Color(255, 51, 51));
        BTN_Salir.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        BTN_Salir.setForeground(new java.awt.Color(0, 0, 0));
        BTN_Salir.setText("Salir");
        BTN_Salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_SalirActionPerformed(evt);
            }
        });
        jPanel1.add(BTN_Salir, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 350, 190, 50));

        BTN_Reportes1.setBackground(new java.awt.Color(255, 255, 255));
        BTN_Reportes1.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        BTN_Reportes1.setForeground(new java.awt.Color(0, 0, 0));
        BTN_Reportes1.setText("Reporte de ventas");
        BTN_Reportes1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_Reportes1ActionPerformed(evt);
            }
        });
        jPanel1.add(BTN_Reportes1, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 180, 240, 60));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 593, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BTN_SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_SalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_BTN_SalirActionPerformed

    private void BTN_AgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_AgregarActionPerformed
        AgregarProducto ventana = new AgregarProducto();
        ventana.setVisible(true);
    }//GEN-LAST:event_BTN_AgregarActionPerformed

    private void BTN_BitacoraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_BitacoraActionPerformed
        try {
            Bitacora[] acciones = instanciaDatos.acciones;

            java.time.LocalDateTime ahora = java.time.LocalDateTime.now();
            java.time.format.DateTimeFormatter formato = java.time.format.DateTimeFormatter.ofPattern("dd_MM_yyyy_HH_mm_ss");
            String nombreArchivo = formato.format(ahora) + "_Bitacora.html";

            StringBuilder html = new StringBuilder();
            html.append("<html><head><title>Bitacora</title>");
            html.append("<style>");
            html.append("body { font-family: Arial, sans-serif; text-align: center; background-color: #f4f4f4; }");
            html.append("h2 { color: #333; }");
            html.append("table { margin: auto; border-collapse: collapse; width: 90%; }");
            html.append("th, td { border: 1px solid #555; padding: 8px; }");
            html.append("th { background-color: #007bff; color: white; }");
            html.append("tr:nth-child(even) { background-color: #cce5ff; }");
            html.append("</style></head><body>");
            html.append("<h2>Bitacora</h2>");
            html.append("<table>");
            html.append("<tr><th>Indice</th><th>Descripcion</th><th>Exito</th><th>Usuario</th><th>Fecha y Hora</th></tr>");

            for (int i = 0; i < acciones.length; i++) {
                if (acciones[i] != null) {
                    html.append("<tr>");
                    html.append("<td>").append(i).append("</td>");
                    html.append("<td>").append(acciones[i].tipoAccion).append("</td>");
                    html.append("<td>").append(acciones[i].esCorrecta ? "Si" : "No").append("</td>");
                    html.append("<td>").append(acciones[i].usuario).append("</td>");
                    html.append("<td>").append(acciones[i].getFechaHoraFormateada()).append("</td>");
                    html.append("</tr>");
                }
            }

            html.append("</table></body></html>");

            java.nio.file.Path ruta = java.nio.file.Paths.get(nombreArchivo);
            java.nio.file.Files.write(ruta, html.toString().getBytes());

            java.awt.Desktop.getDesktop().browse(ruta.toUri());

            JOptionPane.showMessageDialog(this, "Bitacora generada correctamente: " + nombreArchivo, "Exito", JOptionPane.PLAIN_MESSAGE);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al generar la bitacora: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_BTN_BitacoraActionPerformed

    private void BTN_EliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_EliminarActionPerformed
        String codigo = JOptionPane.showInputDialog("Ingrese el codigo del producto a eliminar: ");
    
        Producto[] productos = instanciaDatos.productos;

        for (int i = 0; i < productos.length; i++) {
            if (productos[i] != null && productos[i].codigo.equals(codigo)) {

                for (int j = i; j < productos.length - 1; j++) {
                    productos[j] = productos[j + 1];
                }
                
                productos[productos.length - 1] = null;

                Bitacora accionEliminar = new Bitacora("Se elimino el producto con codigo " + codigo, true, "Administrador");
                instanciaDatos.agregarAccion(accionEliminar);
                JOptionPane.showMessageDialog(this, "Producto eliminado correctamente", "Exito", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
        }

        Bitacora accionError = new Bitacora("Se intento eliminar un producto con codigo inexistente", false, "Administrador");
        instanciaDatos.agregarAccion(accionError);
        JOptionPane.showMessageDialog(this, "El producto con ese codigo no existe", "Error", JOptionPane.ERROR_MESSAGE);
    }//GEN-LAST:event_BTN_EliminarActionPerformed

    private void BTN_RegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_RegistrarActionPerformed
        RegistrarVenta ventana = new RegistrarVenta();
        ventana.setVisible(true);
    }//GEN-LAST:event_BTN_RegistrarActionPerformed

    private void BTN_DatosDesarrolladorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_DatosDesarrolladorActionPerformed
        JOptionPane.showMessageDialog(null, "Proyecto de IPC1\nNombre: Oseas Bran\nID: 202402086\nFacultad de ingenieria\nUniversidad de San Carlos de Guatemala", "Datos", JOptionPane.PLAIN_MESSAGE);
    }//GEN-LAST:event_BTN_DatosDesarrolladorActionPerformed

    private void BTN_ReportesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_ReportesActionPerformed
        try {
            Producto[] productos = instanciaDatos.productos;

            java.time.LocalDateTime ahora = java.time.LocalDateTime.now();
            java.time.format.DateTimeFormatter formato = java.time.format.DateTimeFormatter.ofPattern("dd_MM_yyyy_HH_mm_ss");
            String nombreArchivo = formato.format(ahora) + "_Stock.html";

            StringBuilder html = new StringBuilder();
            html.append("<html><head><title>Reporte de Stock</title>");
            html.append("<style>");
            html.append("body { font-family: Arial, sans-serif; text-align: center; background-color: #f4f4f4; }");
            html.append("h2 { color: #333; }");
            html.append("table { margin: auto; border-collapse: collapse; width: 80%; }");
            html.append("th, td { border: 1px solid #555; padding: 8px; }");
            html.append("th { background-color: #28a745; color: white; }");
            html.append("tr:nth-child(even) { background-color: #d4edda; }");
            html.append("</style></head><body>");
            html.append("<h2>Reporte de Stock</h2>");
            html.append("<table>");
            html.append("<tr><th>Indice</th><th>Codigo</th><th>Nombre</th><th>Categoria</th><th>Cantidad</th><th>Precio</th></tr>");

            for (int i = 0; i < productos.length; i++) {
                if (productos[i] != null) {
                    html.append("<tr>");
                    html.append("<td>").append(i).append("</td>");
                    html.append("<td>").append(productos[i].codigo).append("</td>");
                    html.append("<td>").append(productos[i].nombre).append("</td>");
                    html.append("<td>").append(productos[i].categoria).append("</td>");
                    html.append("<td>").append(productos[i].cantidad).append("</td>");
                    html.append("<td>").append(productos[i].precio).append("</td>");
                    html.append("</tr>");
                }
            }

            html.append("</table></body></html>");

            java.nio.file.Path ruta = java.nio.file.Paths.get(nombreArchivo);
            java.nio.file.Files.write(ruta, html.toString().getBytes());

            java.awt.Desktop.getDesktop().browse(ruta.toUri());

            JOptionPane.showMessageDialog(this, "Reporte de stock generado correctamente: " + nombreArchivo, "Exito", JOptionPane.PLAIN_MESSAGE);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al generar el reporte de stock: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_BTN_ReportesActionPerformed

    private void BTN_Reportes1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_Reportes1ActionPerformed
        try {
            Venta[] ventas = instanciaDatos.ventas;

            java.time.LocalDateTime ahora = java.time.LocalDateTime.now();
            java.time.format.DateTimeFormatter formato = java.time.format.DateTimeFormatter.ofPattern("dd_MM_yyyy_HH_mm_ss");
            String nombreArchivo = formato.format(ahora) + "_Ventas.html";

            StringBuilder html = new StringBuilder();
            html.append("<html><head><title>Reporte de Ventas</title>");
            html.append("<style>");
            html.append("body { font-family: Arial, sans-serif; text-align: center; background-color: #f4f4f4; }");
            html.append("h2 { color: #333; }");
            html.append("table { margin: auto; border-collapse: collapse; width: 80%; }");
            html.append("th, td { border: 1px solid #555; padding: 8px; }");
            html.append("th { background-color: #007acc; color: white; }");
            html.append("tr:nth-child(even) { background-color: #e6f2ff; }");
            html.append("</style></head><body>");
            html.append("<h2>Reporte de Ventas</h2>");
            html.append("<table>");
            html.append("<tr><th>Indice</th><th>Codigo Producto</th><th>Cantidad Vendida</th><th>Fecha y Hora</th><th>Total</th></tr>");

            for (int i = 0; i < ventas.length; i++) {
                if (ventas[i] != null) {
                    html.append("<tr>");
                    html.append("<td>").append(i).append("</td>");
                    html.append("<td>").append(ventas[i].codigoProducto).append("</td>");
                    html.append("<td>").append(ventas[i].cantidadVendida).append("</td>");
                    html.append("<td>").append(ventas[i].getFechaHoraFormateada()).append("</td>");
                    html.append("<td>").append(ventas[i].total).append("</td>");
                    html.append("</tr>");
                }
            }

            html.append("</table></body></html>");

            java.nio.file.Path ruta = java.nio.file.Paths.get(nombreArchivo);
            java.nio.file.Files.write(ruta, html.toString().getBytes());

            java.awt.Desktop.getDesktop().browse(ruta.toUri());

            JOptionPane.showMessageDialog(this, "Reporte de ventas generado correctamente: " + nombreArchivo, "Exito", JOptionPane.PLAIN_MESSAGE);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al generar el reporte de ventas: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_BTN_Reportes1ActionPerformed

    private void BTN_BuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_BuscarActionPerformed
        BuscarProducto ventana = new BuscarProducto();
        ventana.setVisible(true);
    }//GEN-LAST:event_BTN_BuscarActionPerformed

    public static void main(String args[]) {
        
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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(() -> new MenuPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTN_Agregar;
    private javax.swing.JButton BTN_Bitacora;
    private javax.swing.JButton BTN_Buscar;
    private javax.swing.JButton BTN_DatosDesarrollador;
    private javax.swing.JButton BTN_Eliminar;
    private javax.swing.JButton BTN_Registrar;
    private javax.swing.JButton BTN_Reportes;
    private javax.swing.JButton BTN_Reportes1;
    private javax.swing.JButton BTN_Salir;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}