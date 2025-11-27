package org.uv.tcswpractica03;

import javax.swing.JOptionPane;

/**
 *
 * @author pedro
 */
public class GUIEmpleados extends javax.swing.JInternalFrame {

    public GUIEmpleados() {
        initComponents();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        txtDireccion = new javax.swing.JTextField();
        Guardar = new javax.swing.JButton();

        setClosable(true);
        setResizable(true);
        setMinimumSize(new java.awt.Dimension(650, 450));
        setPreferredSize(new java.awt.Dimension(650, 450));
        getContentPane().setLayout(null);

        jLabel2.setText("Nombre:");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(15, 12, 49, 17);
        getContentPane().add(txtTelefono);
        txtTelefono.setBounds(76, 67, 120, 23);

        jLabel3.setText("Dirección:");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(6, 41, 58, 17);

        jLabel4.setText("Télefono:");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(12, 73, 52, 17);
        getContentPane().add(txtNombre);
        txtNombre.setBounds(76, 9, 120, 23);
        getContentPane().add(txtDireccion);
        txtDireccion.setBounds(76, 38, 120, 23);

        Guardar.setText("Guardar");
        Guardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GuardarActionPerformed(evt);
            }
        });
        getContentPane().add(Guardar);
        Guardar.setBounds(236, 9, 76, 23);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void GuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GuardarActionPerformed
        DAOEmpleado dao= new DAOEmpleado();
        Empleados pojo = new Empleados();
        pojo.setNombre(txtNombre.getText());
        pojo.setDireccion(txtDireccion.getText());
        pojo.setTelefono(txtTelefono.getText());
        
        boolean res=dao.guardar(pojo);
        if(res){
            JOptionPane.showMessageDialog(this, "Se guardo correctamente");
            txtNombre.setText("");
            txtDireccion.setText("");
            txtTelefono.setText("");
        }
        else
            JOptionPane.showMessageDialog(this, "Error al guardar");
    }//GEN-LAST:event_GuardarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Guardar;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
