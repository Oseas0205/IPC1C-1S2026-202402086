package Inventario;

import javax.swing.JOptionPane;

public class AgregarProducto extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AgregarProducto.class.getName());
    private Inventario instanciaDatos;
    
    public AgregarProducto() {
        initComponents();
        this.setLocationRelativeTo(null);
        instanciaDatos = Inventario.getInstancia();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        Field_Codigo = new javax.swing.JTextField();
        Field_Nombre = new javax.swing.JTextField();
        Field_Precio = new javax.swing.JTextField();
        Field_Cantidad = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        BTN_Agregar = new javax.swing.JButton();
        Field_Categoria = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(900, 550));
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Field_Codigo.setBackground(new java.awt.Color(204, 204, 204));
        Field_Codigo.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jPanel1.add(Field_Codigo, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 30, 650, 50));

        Field_Nombre.setBackground(new java.awt.Color(204, 204, 204));
        Field_Nombre.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jPanel1.add(Field_Nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 110, 650, 50));

        Field_Precio.setBackground(new java.awt.Color(204, 204, 204));
        Field_Precio.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jPanel1.add(Field_Precio, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 280, 650, 50));

        Field_Cantidad.setBackground(new java.awt.Color(204, 204, 204));
        Field_Cantidad.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jPanel1.add(Field_Cantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 360, 650, 50));

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Cantidad");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 360, 90, 50));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Nombre");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, 80, 50));

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Código");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, 80, 50));

        jLabel4.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Categoría");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 200, 90, 50));

        jLabel5.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Precio");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 280, 70, 50));

        BTN_Agregar.setBackground(new java.awt.Color(204, 204, 204));
        BTN_Agregar.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        BTN_Agregar.setForeground(new java.awt.Color(0, 0, 0));
        BTN_Agregar.setText("Agregar");
        BTN_Agregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BTN_AgregarActionPerformed(evt);
            }
        });
        jPanel1.add(BTN_Agregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 430, 190, 50));

        Field_Categoria.setBackground(new java.awt.Color(204, 204, 204));
        Field_Categoria.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        jPanel1.add(Field_Categoria, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 200, 650, 50));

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

    private void BTN_AgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BTN_AgregarActionPerformed
       
        String Codigo = Field_Codigo.getText().trim();
        String Nombre = Field_Nombre.getText().trim();
        String Categoria = Field_Categoria.getText().trim();

        double Precio;
        int Cantidad;

        try {
            Precio = Double.parseDouble(Field_Precio.getText().trim());
            Cantidad = Integer.parseInt(Field_Cantidad.getText().trim());
        } catch (NumberFormatException e) {
            instanciaDatos.agregarAccion(new Bitacora("Se intento agregar un producto pero el precio o la cantidad no son numeros validos", false, "Administrador"));
            JOptionPane.showMessageDialog(this, "Precio y cantidad deben ser numeros validos", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        for (Producto p : instanciaDatos.productos) {
            if (p != null && p.codigo.equals(Codigo)) {
                instanciaDatos.agregarAccion(new Bitacora("Se intento agregar un producto pero el codigo ya existe", false, "Administrador"));
                JOptionPane.showMessageDialog(this, "El código ya existe", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        if (Precio <= 0 || Cantidad <= 0) {
            instanciaDatos.agregarAccion(new Bitacora("Se intento agregar un producto pero el precio y/o la cantidad deben ser positivos", false, "Administrador"));
            JOptionPane.showMessageDialog(this, "Precio y/o cantidad deben ser positivos", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Producto nuevo = new Producto(Codigo, Nombre, Categoria, Precio, Cantidad);
        instanciaDatos.agregarProducto(nuevo);
        instanciaDatos.agregarAccion(new Bitacora("El producto " + Nombre + " con codigo " + Codigo + " fue agregado correctamente", true, "Administrador"));
        JOptionPane.showMessageDialog(this, "Producto agregado correctamente", "Exito", JOptionPane.INFORMATION_MESSAGE);
        this.dispose();        
    }//GEN-LAST:event_BTN_AgregarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BTN_Agregar;
    private javax.swing.JTextField Field_Cantidad;
    private javax.swing.JTextField Field_Categoria;
    private javax.swing.JTextField Field_Codigo;
    private javax.swing.JTextField Field_Nombre;
    private javax.swing.JTextField Field_Precio;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}