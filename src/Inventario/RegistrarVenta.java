package Inventario;

import javax.swing.JOptionPane;
import java.util.logging.Logger;

import Inventario.Venta;
import Inventario.Producto;

public class RegistrarVenta extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RegistrarVenta.class.getName());
    private Inventario instanciaDatos;
    
    public RegistrarVenta() {
        initComponents();
        this.setLocationRelativeTo(null);
        instanciaDatos = Inventario.getInstancia();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        Field_Codigo = new javax.swing.JTextField();
        Field_Cantidad = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 550));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Cantidad vendida");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 220, 160, 30));

        jLabel4.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Código del producto");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 190, 30));

        Field_Codigo.setBackground(new java.awt.Color(204, 204, 204));
        Field_Codigo.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jPanel1.add(Field_Codigo, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 60, 580, 50));

        Field_Cantidad.setBackground(new java.awt.Color(204, 204, 204));
        Field_Cantidad.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jPanel1.add(Field_Cantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 200, 580, 50));

        jButton1.setBackground(new java.awt.Color(204, 204, 204));
        jButton1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(0, 0, 0));
        jButton1.setText("Registrar venta");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 300, 190, 40));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 381, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String codigo = Field_Codigo.getText().trim();
        int cantidad;

        try {
            cantidad = Integer.parseInt(Field_Cantidad.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "La cantidad debe ser un numero valido", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (cantidad <= 0) {
            JOptionPane.showMessageDialog(this, "La cantidad debe ser mayor a cero", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Producto[] productos = instanciaDatos.productos;
        Producto productoEncontrado = null;
        for (Producto p : productos) {
            if (p != null && p.codigo.equals(codigo)) {
                productoEncontrado = p;
                break;
            }
        }

        if (productoEncontrado == null) {
            instanciaDatos.agregarAccion(new Bitacora("Se intento registrar una venta pero el codigo no existe", false, "Administrador"));
            JOptionPane.showMessageDialog(this, "El producto con ese codigo no existe", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (productoEncontrado.cantidad < cantidad) {
            instanciaDatos.agregarAccion(new Bitacora("Se intento registrar una venta pero no hay stock suficiente", false, "Administrador"));
            JOptionPane.showMessageDialog(this, "No hay stock suficiente para realizar la venta", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        productoEncontrado.cantidad -= cantidad;

        Venta nuevaVenta = new Venta(codigo, cantidad, productoEncontrado.precio);
        instanciaDatos.agregarVenta(nuevaVenta);

        instanciaDatos.agregarAccion(new Bitacora("Venta registrada correctamente del producto " + codigo, true, "Administrador"));

        JOptionPane.showMessageDialog(this, "Venta registrada correctamente\nTotal: " + nuevaVenta.total, "Exito", JOptionPane.INFORMATION_MESSAGE);

        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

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

        java.awt.EventQueue.invokeLater(() -> new RegistrarVenta().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField Field_Cantidad;
    private javax.swing.JTextField Field_Codigo;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}