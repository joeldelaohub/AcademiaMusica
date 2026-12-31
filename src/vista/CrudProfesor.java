package vista;

import dao.AccesoDatosException;
import java.awt.Color;
import java.math.BigDecimal;
import modelo.Estudiante;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import modelo.Profesor;
import servicio.ProfesorService;
import servicio.ReglaNegocioException;

public class CrudProfesor extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CrudProfesor.class.getName());
    private static ProfesorService profesorService;
    private static Profesor profesorEditar;
    
    public CrudProfesor(java.awt.Frame parent, boolean modal, ProfesorService profesorService) {
        super(parent, modal);
        initComponents();
        this.profesorService = profesorService;
        lblAvisoNombre.setVisible(false);
        lblAvisoCorreo.setVisible(false);
        lblAvisoTelefono.setVisible(false);
        lblAvisoTarifa.setVisible(false);
        
    }
    
    public CrudProfesor(java.awt.Frame parent, boolean modal, ProfesorService profesorService,  Profesor profesor) {
        super(parent, modal);
        initComponents();
        this.profesorService = profesorService;
        this.profesorEditar = profesor;
        
        lblAvisoNombre.setVisible(false);
        lblAvisoCorreo.setVisible(false);
        lblAvisoTelefono.setVisible(false);
        lblAvisoTarifa.setVisible(false);
        
        lblTarifa.setEnabled(false);
        txtTarifa.setEnabled(false);
        
        btnCrud.setText("Guardar");
        btnCrud.setToolTipText("Boton para Actualizar Datos");
        
        
        txtNombre.setText(profesor.getNombre());
        txtCorreo.setText(profesor.getCorreo());
        txtTelefono.setText(profesor.getTelefono());
        
    }
    
    public boolean contieneSoloNumeros(String texto) {
        return texto != null && texto.matches("^\\d{1,8}(\\.\\d{1,2})?$");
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
        lblTarifa = new javax.swing.JLabel();
        txtTarifa = new javax.swing.JTextField();
        lblAvisoTarifa = new javax.swing.JLabel();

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

        lblTarifa.setForeground(new java.awt.Color(0, 0, 0));
        lblTarifa.setText("Tarifa Por Hora");

        txtTarifa.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        txtTarifa.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        txtTarifa.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtTarifaFocusLost(evt);
            }
        });

        lblAvisoTarifa.setForeground(new java.awt.Color(255, 0, 0));
        lblAvisoTarifa.setText("La tarifa no puede estar vacia");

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
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 53, Short.MAX_VALUE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(lblAvisoCorreo)
                                            .addComponent(lblAvisoNombre)
                                            .addComponent(txtNombre, javax.swing.GroupLayout.DEFAULT_SIZE, 208, Short.MAX_VALUE)
                                            .addComponent(lblAvisoTelefono)
                                            .addComponent(txtCorreo)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(lblTarifa, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lblAvisoTarifa)
                                            .addComponent(txtTarifa, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE))))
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
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTarifa)
                    .addComponent(txtTarifa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblAvisoTarifa)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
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
        
        
        switch(btnCrud.getText()) {
            case "Registrar":
                int confirmacion = JOptionPane.showConfirmDialog(this, "Deseas agregar este profesor", "Nuevo Profesor", JOptionPane.YES_NO_OPTION);
        
                if(confirmacion == JOptionPane.YES_OPTION) {
                        try {
                            BigDecimal tarifa = new BigDecimal(txtTarifa.getText().trim());
                            
                            profesorService.registrarProfesor(new Profesor(nombreLimpio, correoLimpio, telefonoLimpio, tarifa));
                            
                            JOptionPane.showMessageDialog(this, "Profesor Registrado Correctamente!");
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
                int opcion = JOptionPane.showConfirmDialog(this, "Deseas actualizar este profesor", "Actualizar Profesor", JOptionPane.YES_NO_OPTION);
                
                if(opcion == JOptionPane.YES_OPTION) {
                    try {
                        
                        profesorEditar.setNombre(nombreLimpio);
                        profesorEditar.setCorreo(correoLimpio);
                        profesorEditar.setTelefono(telefonoLimpio);
                        
                        profesorService.actualizarProfesor(profesorEditar);
                        
                        JOptionPane.showMessageDialog(this, "Profesor Actualizado!");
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

    private void txtTarifaFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtTarifaFocusLost
        // TODO add your handling code here:
        String tarifaLimpia = txtTarifa.getText().trim();
        
        if(tarifaLimpia.isEmpty()) {
            
            txtTarifa.setBorder(BorderFactory.createLineBorder(Color.RED, 1));
            lblAvisoTarifa.setVisible(true);
            
        } else {
            if(!contieneSoloNumeros(tarifaLimpia)) {
                txtTarifa.setBorder(BorderFactory.createLineBorder(Color.RED, 1));
                lblAvisoTarifa.setText("La tarifa solo pueden ser numeros");
                lblAvisoTarifa.setVisible(true);
                
            } else {
                txtTarifa.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
                lblAvisoTarifa.setVisible(false);
            }
        }
    }//GEN-LAST:event_txtTarifaFocusLost
    
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup bgTipo;
    private javax.swing.JButton btnCrud;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel lblAvisoCorreo;
    private javax.swing.JLabel lblAvisoNombre;
    private javax.swing.JLabel lblAvisoTarifa;
    private javax.swing.JLabel lblAvisoTelefono;
    private javax.swing.JLabel lblTarifa;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTarifa;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
