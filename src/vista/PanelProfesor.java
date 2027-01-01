/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package vista;

import dao.AccesoDatosException;
import java.awt.Color;
import java.awt.Component;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import modelo.EstadoPersona;
import modelo.Profesor;
import servicio.InstrumentoService;
import servicio.ProfesorService;
import servicio.ReglaNegocioException;

/**
 *
 * @author joeld
 */
public class PanelProfesor extends javax.swing.JPanel {
    private final DefaultTableModel modelo;
    private final ProfesorService profeService;
    private final Timer tiempo;
    private final InstrumentoService instrumentoServ;
    /**
     * Creates new form PanelEstudiante
     */
    public PanelProfesor( ProfesorService profeService, InstrumentoService instrumentoServ) {
        initComponents();
        this.profeService = profeService;
        this.instrumentoServ = instrumentoServ;
        
        String[] columnas = {"nombre", "correo", "tarifa_hora", "telefono", "estado"};
        
        tiempo = new Timer(500, e ->  {
            String textoLimpio = txtBuscar.getText().trim();
            filtrar(textoLimpio);
        });
        tiempo.setRepeats(false);
        
        txtBuscar.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void changedUpdate(DocumentEvent e) {
                tiempo.restart();
            }

            @Override
            public void insertUpdate(DocumentEvent e) {
                tiempo.restart();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                tiempo.restart();
            }
        });
        
        this.modelo = new DefaultTableModel(columnas, 0) {
             @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        JTablaProfesor.setModel(modelo);
        
        JTablaProfesor.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
           @Override
           public Component getTableCellRendererComponent(
                    JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                
                Component comp = super.getTableCellRendererComponent(t, v, sel, foc, r, c);
                if(!sel) {
                    String s = String.valueOf(v);
                    
                    switch(s) {
                        case "ACTIVO":
                            comp.setBackground(Color.GREEN);
                            break;
                        case "INACTIVO":
                            comp.setBackground(Color.GRAY);
                            break;
                    }
                    comp.setForeground(Color.BLACK);
                }
                
                return comp;
            }
        });
        
        DefaultTableCellRenderer rightRender = new DefaultTableCellRenderer();
        rightRender.setHorizontalAlignment(SwingConstants.RIGHT);
        
        JTablaProfesor.getColumnModel().getColumn(2).setCellRenderer(rightRender);
        
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                actualizarTabla();
            }
        });
        
       actualizarTabla();
    }
    
    public void actualizarTabla() {
        modelo.setRowCount(0);
        
        try {
            for (Profesor p: profeService.listar()) {
                Object[] profesor = {
                    p.getNombre(),
                    p.getCorreo(),
                    "LPS. "+ p.getTarifaHora(),
                    p.getTelefono(),
                    p.getEstado().name()
                };
                modelo.addRow(profesor);
            }
        }catch(AccesoDatosException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Sin Resultados", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void filtrar(String texto) {
        modelo.setRowCount(0);
        
        try {
            for (Profesor p: profeService.filtrar(texto.trim())) {
                Object[] profesor = {
                    p.getNombre(),
                    p.getCorreo(),
                    "LPS. "+ p.getTarifaHora(),
                    p.getTelefono(),
                    p.getEstado().name()
                };
                modelo.addRow(profesor);
            }
        }catch(AccesoDatosException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Sin Resultados", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtBuscar = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        JTablaProfesor = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        btnNuevo = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnActivacion = new javax.swing.JButton();
        btnInstrumento = new javax.swing.JButton();

        setBackground(new java.awt.Color(204, 204, 204));
        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("JetBrains Mono ExtraBold", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Tabla de Profesores");

        jLabel2.setFont(new java.awt.Font("JetBrains Mono ExtraBold", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Buscar");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 456, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(89, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        add(jPanel1, java.awt.BorderLayout.PAGE_START);

        JTablaProfesor.setModel(new javax.swing.table.DefaultTableModel(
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
        JTablaProfesor.setToolTipText("doble click en la columna 3 para actualizar la tarifa");
        JTablaProfesor.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JTablaProfesorMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(JTablaProfesor);

        add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setForeground(new java.awt.Color(50, 50, 50));

        btnNuevo.setText("Nuevo");
        btnNuevo.addActionListener(this::btnNuevoActionPerformed);

        btnEditar.setText("Editar");
        btnEditar.addActionListener(this::btnEditarActionPerformed);

        btnActivacion.setText("Desactivar");
        btnActivacion.addActionListener(this::btnActivacionActionPerformed);

        btnInstrumento.setText("Ver Instrumento");
        btnInstrumento.setToolTipText("ver los instrumentos del profesor");
        btnInstrumento.addActionListener(this::btnInstrumentoActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(197, 197, 197)
                .addComponent(btnNuevo)
                .addGap(39, 39, 39)
                .addComponent(btnEditar)
                .addGap(47, 47, 47)
                .addComponent(btnActivacion)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 141, Short.MAX_VALUE)
                .addComponent(btnInstrumento)
                .addGap(38, 38, 38))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNuevo)
                    .addComponent(btnEditar)
                    .addComponent(btnActivacion)
                    .addComponent(btnInstrumento))
                .addContainerGap(37, Short.MAX_VALUE))
        );

        add(jPanel2, java.awt.BorderLayout.PAGE_END);
    }// </editor-fold>//GEN-END:initComponents

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        // TODO add your handling code here:
        
        CrudProfesor dialogo = new CrudProfesor((JFrame) SwingUtilities.getWindowAncestor(this), true, profeService);
        dialogo.setLocationRelativeTo(this);
        dialogo.setVisible(true);
        
        actualizarTabla();
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        // TODO add your handling code here:
        int fila = JTablaProfesor.getSelectedRow();
        
        if(fila == -1) {
            JOptionPane.showConfirmDialog(this, "No Se Selecciono una fila", "Fila Invalida", JOptionPane.WARNING_MESSAGE);
        } else {
            
            try {
                Profesor profe = profeService.listar().get(fila);

                CrudProfesor dialogo = new CrudProfesor((JFrame) SwingUtilities.getWindowAncestor(this), true, profeService, profe);
                dialogo.setLocationRelativeTo(this);
                dialogo.setVisible(true);

                actualizarTabla();
                
            }catch(AccesoDatosException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Sin Resultados", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    private void JTablaProfesorMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_JTablaProfesorMouseClicked
        // TODO add your handling code here:
        if(evt.getClickCount() == 2) {
            int filaSeleccionada = JTablaProfesor.getSelectedRow();
            int columnaSeleccionada = JTablaProfesor.columnAtPoint(evt.getPoint()); // en que columna se hizo click
            
            if(filaSeleccionada != -1 && columnaSeleccionada == 2) {
                Object correo = JTablaProfesor.getValueAt(filaSeleccionada, 1);
                
                try {
                    Profesor profe = profeService.buscarPorCorreo((String) correo);
                    
                    JDActualizarTarifa dialogo = new JDActualizarTarifa((JFrame) SwingUtilities.getWindowAncestor(this), true, profeService, profe);
                    dialogo.setLocationRelativeTo(this);
                    dialogo.setVisible(true);
                    
                    actualizarTabla();
                }catch(AccesoDatosException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Sin Resultados", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }//GEN-LAST:event_JTablaProfesorMouseClicked

    private void btnActivacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActivacionActionPerformed
        // TODO add your handling code here:
        int fila = JTablaProfesor.getSelectedRow();
        
        if(fila == -1) {
            JOptionPane.showMessageDialog(this, "No se Selecciono ninguna fila", "Fila Invalida", JOptionPane.WARNING_MESSAGE);
        }else {
            try {
                Profesor profesorEncontrado = profeService.listar().get(fila);
                
                if(profesorEncontrado.getEstado() == EstadoPersona.ACTIVO) {
                    
                    profeService.desactivar(EstadoPersona.INACTIVO, profesorEncontrado);
                    
                    actualizarTabla();
                } else {
                    profeService.reactivar(EstadoPersona.ACTIVO, profesorEncontrado);
                    
                    actualizarTabla();
                }

            }catch(AccesoDatosException ex) {
                JOptionPane.showMessageDialog(this, "No se pudo realizar la Edicion", "Sin Respuesta", JOptionPane.ERROR_MESSAGE);
            }catch(ReglaNegocioException ex) {
                JOptionPane.showMessageDialog(this, "No se pudo realizar la Edicion", "Sin Respuesta", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnActivacionActionPerformed

    private void btnInstrumentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInstrumentoActionPerformed
        // TODO add your handling code here:
        int fila = JTablaProfesor.getSelectedRow();
        
        if(fila == -1) {
            JOptionPane.showConfirmDialog(this, "No se selecciono ninguna fila", "Fila Invalida", JOptionPane.WARNING_MESSAGE);
        } else {
            try{
                Profesor profe = profeService.listar().get(fila);
                JDInstrumentos dialogo = new JDInstrumentos((JFrame) SwingUtilities.getWindowAncestor(this), true, profeService, profe, instrumentoServ);
                dialogo.setLocationRelativeTo(this);
                dialogo.setVisible(true);
            }catch(AccesoDatosException ex) {
                JOptionPane.showMessageDialog(this, "No se pudo realizar la Consulta", "Sin Respuesta", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnInstrumentoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable JTablaProfesor;
    private javax.swing.JButton btnActivacion;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnInstrumento;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtBuscar;
    // End of variables declaration//GEN-END:variables
}
