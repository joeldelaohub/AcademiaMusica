package vista;

import dao.AccesoDatosException;
import java.awt.Color;
import java.awt.Component;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import modelo.EstadoPersona;
import modelo.Estudiante;
import servicio.EstudianteService;
import servicio.ReglaNegocioException;

/**
 *
 * @author joeld
 */
public class PanelEstudiante extends javax.swing.JPanel {
    private final DefaultTableModel modelo;
    private final EstudianteService estudianteService;
    private final Timer tiempo;
    /**
     * Creates new form PanelEstudiante
     */
    public PanelEstudiante(EstudianteService estudianteService) {
        initComponents();
        this.estudianteService = estudianteService;
        String[] columnas = {"nombre", "telefono", "correo", "fecha_inscripcion", "nivel", "tipo", "estado"};
        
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
        
        JTablaEstudiante.setModel(modelo);
        
        
        JTablaEstudiante.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
           @Override
           public void valueChanged(ListSelectionEvent e) {
               if(!e.getValueIsAdjusting()) {
                   int indice = JTablaEstudiante.getSelectedRow();
                   
                   if(indice == -1) {
                       
                   } else {
                        try {
                            Estudiante estudiante = estudianteService.listar().get(indice);

                            if(estudiante.getEstado() == EstadoPersona.ACTIVO) {
                                btnEstado.setText("Desactivar");
                            } else {
                                btnEstado.setText("Reactivar");
                            }
                        }catch(AccesoDatosException ex) {
                            JOptionPane.showMessageDialog(JTablaEstudiante, ex.getMessage(), "Sin Resultados", JOptionPane.ERROR_MESSAGE);
                        }
                   }
                   
               } 
           }
       });
        
       JTablaEstudiante.getColumnModel().getColumn(6).setCellRenderer(new DefaultTableCellRenderer() {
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
            for (Estudiante e: estudianteService.listar()) {
                Object[] estudiante = {
                    e.getNombre(),
                    e.getCorreo(),
                    e.getTelefono(),
                    e.getFechaInscripcion().toString(),
                    e.getNivel().name(),
                    e.getTipo().name(),
                    e.getEstado().name()
                };
                modelo.addRow(estudiante);
            }
        }catch(AccesoDatosException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Sin Resultados", JOptionPane.ERROR_MESSAGE);
        }
    }
    
     public void filtrar(String texto) {
        modelo.setRowCount(0);
        
        try {
            for (Estudiante e: estudianteService.filtrar(texto)) {
                Object[] estudiante = {
                    e.getNombre(),
                    e.getCorreo(),
                    e.getTelefono(),
                    e.getFechaInscripcion().toString(),
                    e.getNivel().name(),
                    e.getTipo().name(),
                    e.getEstado().name()
                };
                modelo.addRow(estudiante);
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
        JTablaEstudiante = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        btnNuevo = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnEstado = new javax.swing.JButton();

        setBackground(new java.awt.Color(204, 204, 204));
        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("JetBrains Mono ExtraBold", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Tabla de Estudiantes");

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
                .addContainerGap(98, Short.MAX_VALUE))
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

        JTablaEstudiante.setModel(new javax.swing.table.DefaultTableModel(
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
        JTablaEstudiante.setMinimumSize(new java.awt.Dimension(50, 80));
        jScrollPane1.setViewportView(JTablaEstudiante);

        add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setForeground(new java.awt.Color(50, 50, 50));

        btnNuevo.setText("Nuevo");
        btnNuevo.addActionListener(this::btnNuevoActionPerformed);

        btnEditar.setText("Editar");
        btnEditar.addActionListener(this::btnEditarActionPerformed);

        btnEstado.setText("Desactivar");
        btnEstado.addActionListener(this::btnEstadoActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(222, 222, 222)
                .addComponent(btnNuevo)
                .addGap(39, 39, 39)
                .addComponent(btnEditar)
                .addGap(41, 41, 41)
                .addComponent(btnEstado)
                .addContainerGap(287, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNuevo)
                    .addComponent(btnEditar)
                    .addComponent(btnEstado))
                .addContainerGap(37, Short.MAX_VALUE))
        );

        add(jPanel2, java.awt.BorderLayout.PAGE_END);
    }// </editor-fold>//GEN-END:initComponents

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        // TODO add your handling code here:
        
        CrudEstudiante dialogo = new CrudEstudiante((JFrame) SwingUtilities.getWindowAncestor(this), true, estudianteService);
        dialogo.setLocationRelativeTo(this);
        dialogo.setVisible(true);
        
        actualizarTabla();
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        // TODO add your handling code here:
        int fila = JTablaEstudiante.getSelectedRow();
        
        if(fila == -1) {
            JOptionPane.showMessageDialog(this, "No se Selecciono ninguna fila", "Fila Invalida", JOptionPane.WARNING_MESSAGE);
        } else {
            try {
                Estudiante estudianteEncontrado = estudianteService.listar().get(fila);

                CrudEstudiante dialogo = new CrudEstudiante((JFrame) SwingUtilities.getWindowAncestor(this), true, 
                                estudianteService, estudianteEncontrado);
                
                dialogo.setLocationRelativeTo(this);
                dialogo.setVisible(true);

                actualizarTabla();
            }catch(AccesoDatosException ex) {
                JOptionPane.showMessageDialog(this, "No se pudo realizar la Edicion", "Sin Respuesta", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEstadoActionPerformed
        // TODO add your handling code here:
        int fila = JTablaEstudiante.getSelectedRow();
        
        if(fila == -1) {
            JOptionPane.showMessageDialog(this, "No se Selecciono ninguna fila", "Fila Invalida", JOptionPane.WARNING_MESSAGE);
        }else {
            try {
                Estudiante estudianteEncontrado = estudianteService.listar().get(fila);
                
                if(estudianteEncontrado.getEstado() == EstadoPersona.ACTIVO) {
                    
                    estudianteService.desactivar(EstadoPersona.INACTIVO, estudianteEncontrado);
                    
                    actualizarTabla();
                } else {
                    estudianteService.reactivar(EstadoPersona.ACTIVO, estudianteEncontrado);
                    
                    actualizarTabla();
                }

            }catch(AccesoDatosException ex) {
                JOptionPane.showMessageDialog(this, "No se pudo realizar la Edicion", "Sin Respuesta", JOptionPane.ERROR_MESSAGE);
            }catch(ReglaNegocioException ex) {
                JOptionPane.showMessageDialog(this, "No se pudo realizar la Edicion", "Sin Respuesta", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnEstadoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable JTablaEstudiante;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEstado;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtBuscar;
    // End of variables declaration//GEN-END:variables
}
