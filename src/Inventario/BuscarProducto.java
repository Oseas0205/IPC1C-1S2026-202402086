package Inventario;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class BuscarProducto extends javax.swing.JFrame {
    
    private Inventario instanciaDatos;
    
    public BuscarProducto() {
        initComponents();
        this.setLocationRelativeTo(null);
        instanciaDatos = Inventario.getInstancia();
        
        String[] columnas = {"Codigo", "Nombre", "Categoria", "Cantidad", "Precio"};
        tablaResultados.setModel(new DefaultTableModel(new Object[0][columnas.length], columnas));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        Field_Codigo = new javax.swing.JTextField();
        Field_Nombre = new javax.swing.JTextField();
        Field_Categoria = new javax.swing.JTextField();
        BTN_BuscarPorCodigo = new javax.swing.JButton();
        BTN_BuscarPorNombre = new javax.swing.JButton();
        BTN_BuscarPorCategoria = new javax.swing.JButton();
        Tabla = new javax.swing.JScrollPane();
        tablaResultados = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 550));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Categoría");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, 100, 40));

        jLabel2.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Código");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 110, 60, 40));

        jLabel3.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Nombre");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 70, 40));

        Field_Codigo.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.add(Field_Codigo, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 110, 310, 40));

        Field_Nombre.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.add(Field_Nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 10, 310, 40));

        Field_Categoria.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.add(Field_Categoria, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 60, 310, 40));

        BTN_BuscarPorCodigo.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        BTN_BuscarPorCodigo.setText("Buscar por código");
        BTN_BuscarPorCodigo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_BuscarPorCodigoActionPerformed(evt);
            }
        });
        jPanel1.add(BTN_BuscarPorCodigo, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 110, 300, 40));

        BTN_BuscarPorNombre.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        BTN_BuscarPorNombre.setText("Buscar por nombre");
        BTN_BuscarPorNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_BuscarPorNombreActionPerformed(evt);
            }
        });
        jPanel1.add(BTN_BuscarPorNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 10, 300, 40));

        BTN_BuscarPorCategoria.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        BTN_BuscarPorCategoria.setText("Buscar por categoría");
        BTN_BuscarPorCategoria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_BuscarPorCategoriaActionPerformed(evt);
            }
        });
        jPanel1.add(BTN_BuscarPorCategoria, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 60, 300, 40));

        tablaResultados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        Tabla.setViewportView(tablaResultados);

        jPanel1.add(Tabla, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 160, 860, 320));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BuscarNombre() {
        String nombre = Field_Nombre.getText().trim().toLowerCase();
        Producto[] resultados = new Producto[instanciaDatos.productos.length];
        int contador = 0;
        
        for (Producto p : instanciaDatos.productos) {
            if (p != null && p.nombre.toLowerCase().contains(nombre)) {
                resultados[contador] = p;
                contador++;
            }
        }
        actualizarTabla(resultados, contador);
    }

    private void BuscarCategoria() {
        String categoria = Field_Categoria.getText().trim().toLowerCase();
        Producto[] resultados = new Producto[instanciaDatos.productos.length];
        int contador = 0;
                
        for (Producto p : instanciaDatos.productos) {
            if (p != null && p.categoria.toLowerCase().contains(categoria)) {
                resultados[contador] = p;
                contador++;
            }
        }
        actualizarTabla(resultados, contador);
    }
    
    private void BuscarCodigo() {
        String codigo = Field_Codigo.getText().trim().toLowerCase();
        Producto[] resultados = new Producto[instanciaDatos.productos.length];
        int contador = 0;
        
        for (Producto p : instanciaDatos.productos) {
            if (p != null && p.codigo.toLowerCase().contains(codigo)) {
                resultados[contador] = p;
                contador++;
            }
        }
        actualizarTabla(resultados, contador);
    }
    
    private void actualizarTabla(Producto[] resultados, int cantidad) {
        String[] columnas = {"Código", "Nombre", "Categoria", "Cantidad", "Precio"};
        Object[][] datos = new Object[cantidad][columnas.length];
        for (int i = 0; i < cantidad; i++) {
            Producto p = resultados[i];
            datos[i][0] = p.codigo;
            datos[i][1] = p.nombre;
            datos[i][2] = p.categoria;
            datos[i][3] = p.cantidad;
            datos[i][4] = p.precio;
        }
        tablaResultados.setModel(new DefaultTableModel(datos, columnas));
    }
        
    private void BTN_BuscarPorNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_BuscarPorNombreActionPerformed
        BuscarNombre();
    }//GEN-LAST:event_BTN_BuscarPorNombreActionPerformed

    private void BTN_BuscarPorCategoriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_BuscarPorCategoriaActionPerformed
       BuscarCategoria();
    }//GEN-LAST:event_BTN_BuscarPorCategoriaActionPerformed

    private void BTN_BuscarPorCodigoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_BuscarPorCodigoActionPerformed
       BuscarCodigo();
    }//GEN-LAST:event_BTN_BuscarPorCodigoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTN_BuscarPorCategoria;
    private javax.swing.JButton BTN_BuscarPorCodigo;
    private javax.swing.JButton BTN_BuscarPorNombre;
    private javax.swing.JTextField Field_Categoria;
    private javax.swing.JTextField Field_Codigo;
    private javax.swing.JTextField Field_Nombre;
    private javax.swing.JScrollPane Tabla;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTable tablaResultados;
    // End of variables declaration//GEN-END:variables
}