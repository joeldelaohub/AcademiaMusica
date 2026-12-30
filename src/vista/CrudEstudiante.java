package vista;

import dao.AccesoDatosException;
import java.awt.Color;
import modelo.Estudiante;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import modelo.Nivel;
import modelo.Tipo;
import servicio.EstudianteService;
import servicio.ReglaNegocioException;

public class CrudEstudiante extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CrudEstudiante.class.getName());
    private static EstudianteService estuService;
    private static Estudiante estudianteEditar;
    
    public CrudEstudiante(java.awt.Frame parent, boolean modal, EstudianteService estuService) {
        super(parent, modal);
        initComponents();
        this.estuService = estuService;
        lblAvisoNombre.setVisible(false);
        lblAvisoCorreo.setVisible(false);
        lblAvisoTelefono.setVisible(false);
        
        bgTipo.add(rdRegular);
        bgTipo.add(rdBecado);
    }
    
    public CrudEstudiante(java.awt.Frame parent, boolean modal, EstudianteService estuService, Estudiante estudiante) {
        super(parent, modal);
        initComponents();
        this.estuService = estuService;
        this.estudianteEditar = estudiante;
        
        lblAvisoNombre.setVisible(false);
        lblAvisoCorreo.setVisible(false);
        lblAvisoTelefono.setVisible(false);
        
        lblNivel.setEnabled(false);
        lblTipo.setEnabled(false);
        cmbNivel.setEnabled(false);
        rdRegular.setEnabled(false);
        rdBecado.setEnabled(false);
        
        btnCrud.setText("Guardar");
        btnCrud.setToolTipText("Boton para Actualizar Datos");
        bgTipo.add(rdRegular);
        bgTipo.add(rdBecado);
        
        txtNombre.setText(estudiante.getNombre());
        txtCorreo.setText(estudiante.getCorreo());
        txtTelefono.setText(estudiante.getTelefono());
        
    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bgTipo = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        btnCrud = new javax.swing.JButton();
        lblAvisoNombre = new javax.swing.JLabel();
        lblAvisoCorreo = new javax.swing.JLabel();
        lblAvisoTelefono = new javax.swing.JLabel();
        lblNivel = new javax.swing.JLabel();
        cmbNivel = new javax.swing.JComboBox<>();
        lblTipo = new javax.swing.JLabel();
        rdRegular = new javax.swing.JRadioButton();
        rdBecado = new javax.swing.JRadioButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setBackground(new java.awt.Color(204, 204, 204));

        jLabel1.setFont(new java.awt.Font("JetBrains Mono ExtraBold", 0, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Registrar");

        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Nombre");

        txtNombre.setToolTipText("Ingresa el nombre");
        txtNombre.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        txtNombre.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtNombreFocusLost(evt);
            }
        });

        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Correo");

        txtCorreo.setToolTipText("ingresa el correo");
        txtCorreo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        txtCorreo.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtCorreoFocusLost(evt);
            }
        });

        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Telefono");

        txtTelefono.setToolTipText("ingresa el telefono");
        txtTelefono.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        txtTelefono.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtTelefonoFocusLost(evt);
            }
        });

        btnCrud.setText("Registrar");
        btnCrud.setToolTipText("Boton para Registrar");
        btnCrud.addActionListener(this::btnCrudActionPerformed);

        lblAvisoNombre.setForeground(new java.awt.Color(255, 0, 0));
        lblAvisoNombre.setText("El nombre no puede estar vacio");

        lblAvisoCorreo.setForeground(new java.awt.Color(255, 0, 0));
        lblAvisoCorreo.setText("El correo no puede estar vacio");

        lblAvisoTelefono.setForeground(new java.awt.Color(255, 0, 0));
        lblAvisoTelefono.setText("El telefono no puede estar vacio");

        lblNivel.setForeground(new java.awt.Color(0, 0, 0));
        lblNivel.setText("Nivel");

        cmbNivel.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "PRINCIPIANTE", "INTERMEDIO", "AVANZADO" }));

        lblTipo.setForeground(new java.awt.Color(0, 0, 0));
        lblTipo.setText("Tipo");

        rdRegular.setText("REGULAR");

        rdBecado.setText("BECADO");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 48, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addGroup(layout.createSequentialGroup()
                                            .addComponent(lblNivel, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(18, 18, 18)
                                            .addComponent(cmbNivel, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addGap(4, 4, 4))
                                        .addGroup(layout.createSequentialGroup()
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 53, Short.MAX_VALUE))
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(lblAvisoCorreo)
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                    .addComponent(lblAvisoNombre, javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(txtNombre, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 208, Short.MAX_VALUE)
                                                    .addComponent(txtCorreo, javax.swing.GroupLayout.Alignment.LEADING))
                                                .addComponent(lblAvisoTelefono))))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(lblTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(rdRegular, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(rdBecado, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(125, 125, 125)
                .addComponent(btnCrud)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(jLabel2))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblAvisoNombre)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblAvisoCorreo)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblAvisoTelefono)
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNivel)
                    .addComponent(cmbNivel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTipo)
                    .addComponent(rdRegular)
                    .addComponent(rdBecado))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 36, Short.MAX_VALUE)
                .addComponent(btnCrud)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCrudActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrudActionPerformed
        // TODO add your handling code here:
        String nombreLimpio = txtNombre.getText().trim();
        String correoLimpio = txtCorreo.getText().trim();
        String telefonoLimpio = txtTelefono.getText().trim();
        Nivel nivel = Nivel.valueOf((String) cmbNivel.getSelectedItem());
        Tipo tipo;
        
        switch(btnCrud.getText()) {
            case "Registrar":
                int confirmacion = JOptionPane.showConfirmDialog(this, "Deseas agregar este estudiante", "Nuevo Estudiante", JOptionPane.YES_NO_OPTION);
        
                if(confirmacion == JOptionPane.YES_OPTION) {
                        try {
                            if(rdRegular.isSelected()) {
                                tipo = Tipo.valueOf(rdRegular.getText());

                            } else {
                                tipo = Tipo.valueOf(rdBecado.getText());
                            }

                            estuService.registrarEstudiante(new Estudiante(nombreLimpio, correoLimpio, telefonoLimpio,nivel, tipo));

                            JOptionPane.showMessageDialog(this, "Estudiante Registrado Correctamente!");

                            this.dispose();
                        }catch(ReglaNegocioException ex) {
                            JOptionPane.showMessageDialog(this, ex.getMessage(), "Sin Resultados", JOptionPane.ERROR_MESSAGE);
                        }catch(AccesoDatosException ex) {
                            JOptionPane.showMessageDialog(this, ex.getMessage(), "Sin Resultados", JOptionPane.ERROR_MESSAGE);
                        }
                } // fin del if
                this.dispose();
                break;
                
            case "Guardar":
                int opcion = JOptionPane.showConfirmDialog(this, "Deseas actualizar este estudiante", "Nuevo Estudiante", JOptionPane.YES_NO_OPTION);
                
                if(opcion == JOptionPane.YES_OPTION) {
                    try {
                        
                        estudianteEditar.setNombre(nombreLimpio);
                        estudianteEditar.setCorreo(correoLimpio);
                        estudianteEditar.setTelefono(telefonoLimpio);
                        
                        estuService.actualizarEstudiante(estudianteEditar);
                        
                        JOptionPane.showMessageDialog(this, "Estudiante Actualizado!");
                    }catch(ReglaNegocioException ex) {
                        JOptionPane.showMessageDialog(this, ex.getMessage(), "Sin Resultados", JOptionPane.ERROR_MESSAGE);
                    }catch(AccesoDatosException ex) {
                        JOptionPane.showMessageDialog(this, ex.getMessage(), "Sin Resultados", JOptionPane.ERROR_MESSAGE);
                    }
                }
                
                this.dispose();
                break;
        }
    }//GEN-LAST:event_btnCrudActionPerformed

    private void txtNombreFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtNombreFocusLost
        // TODO add your handling code here:
        String nombreLimpio = txtNombre.getText().trim();
        
        if(nombreLimpio.isEmpty()) {
            txtNombre.setBorder(BorderFactory.createLineBorder(Color.RED, 2));
            lblAvisoNombre.setVisible(true);
        } else {
            txtNombre.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            lblAvisoNombre.setVisible(false);
        }
    }//GEN-LAST:event_txtNombreFocusLost

    private void txtCorreoFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtCorreoFocusLost
        // TODO add your handling code here:
        String correoLimpio = txtCorreo.getText().trim();
        
        if(correoLimpio.isEmpty()) {
            txtCorreo.setBorder(BorderFactory.createLineBorder(Color.RED, 1));
            lblAvisoCorreo.setVisible(true);
        } else if(!correoLimpio.matches("^[\\w\\-\\.]+@[A-Za-z0-9-]+(\\.[A-Za-z]{2,4})+$")) {
            txtCorreo.setBorder(BorderFactory.createLineBorder(Color.RED, 1));
            lblAvisoCorreo.setText("Correo Invalido");
            lblAvisoCorreo.setVisible(true);
            
        } else {
            txtCorreo.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            lblAvisoCorreo.setVisible(false);
        }
    }//GEN-LAST:event_txtCorreoFocusLost

    private void txtTelefonoFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtTelefonoFocusLost
        // TODO add your handling code here:
        String telefonoLimpio = txtTelefono.getText().trim();
        
         if(telefonoLimpio.isEmpty()) {
            txtTelefono.setBorder(BorderFactory.createLineBorder(Color.RED, 1));
            lblAvisoTelefono.setVisible(true);
            
        } else {
            txtTelefono.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            lblAvisoTelefono.setVisible(false);
         }
    }//GEN-LAST:event_txtTelefonoFocusLost


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup bgTipo;
    private javax.swing.JButton btnCrud;
    private javax.swing.JComboBox<String> cmbNivel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel lblAvisoCorreo;
    private javax.swing.JLabel lblAvisoNombre;
    private javax.swing.JLabel lblAvisoTelefono;
    private javax.swing.JLabel lblNivel;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JRadioButton rdBecado;
    private javax.swing.JRadioButton rdRegular;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
