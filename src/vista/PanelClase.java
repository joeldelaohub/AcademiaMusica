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
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import modelo.Clase;
import servicio.ClaseService;
import servicio.EstudianteService;
import servicio.InstrumentoService;
import servicio.ProfesorService;
import servicio.ReglaNegocioException;

/**
 *
 * @author joeld
 */
public class PanelClase extends javax.swing.JPanel {
    private final DefaultTableModel modelo;
    private final ClaseService claseService;
    private final ProfesorService profeServ;
    private final EstudianteService estudianteServ;
    private final InstrumentoService instrumentoServ;
    private final ClaseService claseServ;
    private final Timer time;
    /**
     * Creates new form PanelEstudiante
     */
    public PanelClase(ClaseService claseService, ProfesorService profeServ, 
            EstudianteService estudianteServ, InstrumentoService instrumentoServ) {
        initComponents();
        this.claseService = claseService;
        this.profeServ = profeServ;
        this.estudianteServ = estudianteServ;
        this.instrumentoServ = instrumentoServ;
        this.claseServ = claseService;
        
        String[] columnas = {"id","Estudiante", "Profesor", 
            "Instrumento", "fecha", "hora_inicio", "duracion", "estado", "Detalles"};
        
        time = new Timer(1000, e -> {
            String textoLimpio = txtBuscar.getText().trim();
            filtrar(textoLimpio);
        });
        time.setRepeats(false);
        
        txtBuscar.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void changedUpdate(DocumentEvent e) {
                time.restart();
            }

            @Override
            public void insertUpdate(DocumentEvent e) {
                time.restart();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                time.restart();
            }
        });
        
        
        this.modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        JTablaClase.setModel(modelo);
        
        
        JTablaClase.getColumnModel().getColumn(7).setCellRenderer(new DefaultTableCellRenderer(){
            @Override
            public Component getTableCellRendererComponent(
                    JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                
                Component comp = super.getTableCellRendererComponent(t, v, sel, foc, r, c);
                if(!sel) {
                    String s = String.valueOf(v);
                    
                    switch (s) {
                        case "PROGRAMADA" -> comp.setBackground(new Color(65, 105, 225));
                        case "REALIZADA" -> comp.setBackground(new Color(124, 252, 0));
                        case "CANCELADA" -> comp.setBackground(Color.lightGray);
                        default -> comp.setBackground(new Color(250, 210, 210));
                    }
                    comp.setForeground(Color.BLACK);
                }
                
                return comp;
            }
        });
        
        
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
            for (Clase c: claseService.mostrarClases()) {
                Object[] clase = {
                    c.getId(),
                    c.getEstudiante().getNombre(),
                    c.getProfesor().getNombre(),
                    c.getInstrumento().getNombre(),
                    c.getFecha().toString(),
                    c.getHoraInicio().toString(),
                    c.getDuracion(),
                    c.getEstado().name(),
                    "Ver mas Detalles"
                };
                modelo.addRow(clase);
            }
        }catch(AccesoDatosException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Sin Resultados", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void filtrar(String texto) {
        modelo.setRowCount(0);
        
        try {
            for (Clase c: claseService.filtrar(texto)) {
                Object[] clase = {
                    c.getEstudiante().getNombre(),
                    c.getProfesor().getNombre(),
                    c.getInstrumento().getNombre(),
                    c.getFecha().toString(),
                    c.getHoraInicio().toString(),
                    c.getDuracion(),
                    c.getEstado().name(),
                    "Ver mas Detalles"
                };
                modelo.addRow(clase);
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
        jScrollPane1 = new javax.swing.JScrollPane();
        JTablaClase = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        btnProgramar = new javax.swing.JButton();
        btnMarcarRealizar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();

        setBackground(new java.awt.Color(204, 204, 204));
        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("JetBrains Mono ExtraBold", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Tabla de Clases");

        txtBuscar.setText("buscar por palabra");
        txtBuscar.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtBuscarFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtBuscarFocusLost(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 456, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(168, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        add(jPanel1, java.awt.BorderLayout.PAGE_START);

        JTablaClase.setModel(new javax.swing.table.DefaultTableModel(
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
        JTablaClase.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JTablaClaseMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(JTablaClase);

        add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setForeground(new java.awt.Color(50, 50, 50));

        btnProgramar.setText("programar");
        btnProgramar.addActionListener(this::btnProgramarActionPerformed);

        btnMarcarRealizar.setText("Marcar como Realizada");
        btnMarcarRealizar.addActionListener(this::btnMarcarRealizarActionPerformed);

        btnCancelar.setText("Cancelar Clase");
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(153, 153, 153)
                .addComponent(btnProgramar, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38)
                .addComponent(btnMarcarRealizar)
                .addGap(43, 43, 43)
                .addComponent(btnCancelar)
                .addContainerGap(208, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnProgramar)
                    .addComponent(btnMarcarRealizar)
                    .addComponent(btnCancelar))
                .addContainerGap(37, Short.MAX_VALUE))
        );

        add(jPanel2, java.awt.BorderLayout.PAGE_END);
    }// </editor-fold>//GEN-END:initComponents

    private void btnProgramarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProgramarActionPerformed
        // TODO add your handling code here:
        
        JDProgramarClase dialogo = new JDProgramarClase((JFrame) SwingUtilities.getWindowAncestor(this), true, 
                profeServ, estudianteServ, instrumentoServ, claseServ);
        dialogo.setLocationRelativeTo(this);
        dialogo.setVisible(true);
        
        actualizarTabla();
    }//GEN-LAST:event_btnProgramarActionPerformed

    private void btnMarcarRealizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMarcarRealizarActionPerformed
        // TODO add your handling code here:
        int fila = JTablaClase.getSelectedRow();
        
        if(fila == -1) {
            JOptionPane.showMessageDialog(this, "No se selecciono ninguna fila", "Fila invalida", JOptionPane.WARNING_MESSAGE);
            
        } else {
            try {
                Clase clase = claseServ.mostrarClases().get(fila);
                
                claseServ.marcarRealizadaClase(clase.getId());
                
                actualizarTabla();
            }catch(AccesoDatosException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Sin Resultados", JOptionPane.ERROR_MESSAGE);
            }catch(ReglaNegocioException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnMarcarRealizarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        // TODO add your handling code here:
        int fila = JTablaClase.getSelectedRow();
        
        if(fila == -1) {
            JOptionPane.showMessageDialog(this, "No se selecciono ninguna fila", "Fila invalida", JOptionPane.WARNING_MESSAGE);
            
        } else {
            try {
                Clase clase = claseServ.mostrarClases().get(fila);
                
                claseServ.cancelarClase(clase.getId());
                
                actualizarTabla();
            }catch(AccesoDatosException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Sin Resultados", JOptionPane.ERROR_MESSAGE);
            }catch(ReglaNegocioException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void txtBuscarFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtBuscarFocusGained
        // TODO add your handling code here:
        txtBuscar.setText("");
    }//GEN-LAST:event_txtBuscarFocusGained

    private void txtBuscarFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtBuscarFocusLost
        // TODO add your handling code here:
        txtBuscar.setText("Buscar por una palabra");
    }//GEN-LAST:event_txtBuscarFocusLost

    private void JTablaClaseMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_JTablaClaseMouseClicked
        // TODO add your handling code here:
        if(evt.getClickCount() == 2) {
            int fila = JTablaClase.getSelectedRow();
            int columnaSeleccionada = JTablaClase.columnAtPoint(evt.getPoint());
            
            if(fila != -1 && columnaSeleccionada == 8) {
               int filaModelo = JTablaClase.convertRowIndexToModel(fila);
               Object rawId  = JTablaClase.getModel().getValueAt(filaModelo, 0);
               
               if(rawId == null) {
                   JOptionPane.showMessageDialog(this, "La fila Seleccionada no tiene id");
                   return;
               }
                
               int id;
               if(rawId instanceof Number) {
                   id = ((Number) rawId).intValue();
               } else {
                   id = Integer.parseInt(rawId.toString().trim());
               }
               
                try {
                    Clase clase = claseServ.buscarPorId(id);
                    
                    DetalleClase dialogo = new DetalleClase((JFrame) SwingUtilities.getWindowAncestor(this), true, clase);
                    dialogo.setLocationRelativeTo(this);
                    dialogo.setVisible(true);
                    
                    actualizarTabla();
                }catch(AccesoDatosException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Sin Resultados", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }//GEN-LAST:event_JTablaClaseMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable JTablaClase;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnMarcarRealizar;
    private javax.swing.JButton btnProgramar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtBuscar;
    // End of variables declaration//GEN-END:variables
}