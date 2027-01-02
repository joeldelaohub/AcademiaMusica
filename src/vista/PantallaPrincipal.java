package vista;

import java.awt.BorderLayout;
import java.awt.Color;
import servicio.ClaseService;
import servicio.EstudianteService;
import servicio.InstrumentoService;
import servicio.PagoService;
import servicio.ProfesorService;
import servicio.SaldoService;

public class PantallaPrincipal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PantallaPrincipal.class.getName());
    private final Navegador navegador;
    private final Color COLOR_HOVER = new Color(65, 105, 225);
    private final Color COLOR_SIDEBAR = new Color(240, 248, 255);
    
    public PantallaPrincipal(Navegador navegador, EstudianteService estudianteService, ProfesorService profeService,
            ClaseService claseService, PagoService pagoService, SaldoService saldoService, InstrumentoService instrumentoService) {
        initComponents();
        setTitle("App de Gestion Academica");
        this.navegador = navegador;
        
        navegador.agregar(new PanelEstudiante(estudianteService), "estudiante");
        navegador.agregar(new PanelProfesor(profeService, instrumentoService), "profesor");
        navegador.agregar(new PanelClase(claseService,profeService, estudianteService, instrumentoService), "clase");
        navegador.agregar(new PanelPago(pagoService, estudianteService, saldoService), "pago");
        panelPrincipal.add(navegador.getPanel(), BorderLayout.CENTER);
        
        navegador.mostrar("estudiante");
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelPrincipal = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        btnEstudiantes = new javax.swing.JButton();
        btnProfesores = new javax.swing.JButton();
        btnClases = new javax.swing.JButton();
        btnPagos = new javax.swing.JButton();
        btnReportes = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        panelPrincipal.setBackground(new java.awt.Color(51, 51, 51));
        panelPrincipal.setPreferredSize(new java.awt.Dimension(1024, 640));
        panelPrincipal.setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(240, 248, 255));
        jPanel1.setForeground(new java.awt.Color(30, 30, 30));
        jPanel1.setPreferredSize(new java.awt.Dimension(255, 640));

        btnEstudiantes.setBackground(new java.awt.Color(240, 248, 255));
        btnEstudiantes.setFont(new java.awt.Font("JetBrains Mono ExtraBold", 0, 14)); // NOI18N
        btnEstudiantes.setForeground(new java.awt.Color(0, 0, 0));
        btnEstudiantes.setIcon(new javax.swing.ImageIcon("C:\\Users\\joeld\\Downloads\\study icon.png")); // NOI18N
        btnEstudiantes.setText("Estudiantes");
        btnEstudiantes.setToolTipText("boton de acceso a la tabla de estudiantes");
        btnEstudiantes.setBorderPainted(false);
        btnEstudiantes.setContentAreaFilled(false);
        btnEstudiantes.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnEstudiantes.setFocusPainted(false);
        btnEstudiantes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnEstudiantesMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnEstudiantesMouseExited(evt);
            }
        });
        btnEstudiantes.addActionListener(this::btnEstudiantesActionPerformed);

        btnProfesores.setBackground(new java.awt.Color(240, 248, 255));
        btnProfesores.setFont(new java.awt.Font("JetBrains Mono NL ExtraBold", 0, 14)); // NOI18N
        btnProfesores.setForeground(new java.awt.Color(0, 0, 0));
        btnProfesores.setIcon(new javax.swing.ImageIcon("C:\\Users\\joeld\\Downloads\\teacher icon.png")); // NOI18N
        btnProfesores.setText("Profesores");
        btnProfesores.setBorderPainted(false);
        btnProfesores.setContentAreaFilled(false);
        btnProfesores.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnProfesores.setFocusPainted(false);
        btnProfesores.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnProfesoresMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnProfesoresMouseExited(evt);
            }
        });
        btnProfesores.addActionListener(this::btnProfesoresActionPerformed);

        btnClases.setBackground(new java.awt.Color(240, 248, 255));
        btnClases.setFont(new java.awt.Font("JetBrains Mono ExtraBold", 0, 14)); // NOI18N
        btnClases.setForeground(new java.awt.Color(0, 0, 0));
        btnClases.setIcon(new javax.swing.ImageIcon("C:\\Users\\joeld\\Downloads\\classroom icon.png")); // NOI18N
        btnClases.setText("Clases");
        btnClases.setToolTipText("boton para ir al panel de Clases");
        btnClases.setBorderPainted(false);
        btnClases.setContentAreaFilled(false);
        btnClases.setFocusPainted(false);
        btnClases.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnClasesMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnClasesMouseExited(evt);
            }
        });
        btnClases.addActionListener(this::btnClasesActionPerformed);

        btnPagos.setBackground(new java.awt.Color(240, 248, 255));
        btnPagos.setFont(new java.awt.Font("JetBrains Mono NL ExtraBold", 0, 14)); // NOI18N
        btnPagos.setForeground(new java.awt.Color(0, 0, 0));
        btnPagos.setIcon(new javax.swing.ImageIcon("C:\\Users\\joeld\\Downloads\\sponsorship icon.png")); // NOI18N
        btnPagos.setText("Pagos");
        btnPagos.setToolTipText("boton para ir al panel de Pagos");
        btnPagos.setBorderPainted(false);
        btnPagos.setContentAreaFilled(false);
        btnPagos.setFocusPainted(false);
        btnPagos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnPagosMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnPagosMouseExited(evt);
            }
        });
        btnPagos.addActionListener(this::btnPagosActionPerformed);

        btnReportes.setBackground(new java.awt.Color(240, 248, 255));
        btnReportes.setFont(new java.awt.Font("JetBrains Mono NL ExtraBold", 0, 14)); // NOI18N
        btnReportes.setForeground(new java.awt.Color(0, 0, 0));
        btnReportes.setIcon(new javax.swing.ImageIcon("C:\\Users\\joeld\\Downloads\\report icon.png")); // NOI18N
        btnReportes.setText("Reportes");
        btnReportes.setToolTipText("boton para ir la panel de reportes");
        btnReportes.setBorderPainted(false);
        btnReportes.setContentAreaFilled(false);
        btnReportes.setFocusPainted(false);
        btnReportes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnReportesMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnReportesMouseExited(evt);
            }
        });

        jPanel2.setBackground(new java.awt.Color(65, 105, 225));

        jLabel1.setFont(new java.awt.Font("JetBrains Mono ExtraBold", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Academia De Musica");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 244, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 31, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnReportes, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnPagos, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnClases, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnProfesores, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnEstudiantes, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(104, 104, 104)
                .addComponent(btnEstudiantes)
                .addGap(18, 18, 18)
                .addComponent(btnProfesores)
                .addGap(18, 18, 18)
                .addComponent(btnClases)
                .addGap(18, 18, 18)
                .addComponent(btnPagos)
                .addGap(18, 18, 18)
                .addComponent(btnReportes)
                .addContainerGap(210, Short.MAX_VALUE))
        );

        panelPrincipal.add(jPanel1, java.awt.BorderLayout.LINE_START);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, 1170, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelPrincipal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnEstudiantesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEstudiantesActionPerformed
        // TODO add your handling code here:
        navegador.mostrar("estudiante");
    }//GEN-LAST:event_btnEstudiantesActionPerformed

    private void btnProfesoresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProfesoresActionPerformed
        // TODO add your handling code here:
        navegador.mostrar("profesor");
    }//GEN-LAST:event_btnProfesoresActionPerformed

    private void btnEstudiantesMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEstudiantesMouseEntered
        // TODO add your handling code here:
        btnEstudiantes.setForeground(COLOR_HOVER);
    }//GEN-LAST:event_btnEstudiantesMouseEntered

    private void btnEstudiantesMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEstudiantesMouseExited
        // TODO add your handling code here:
        btnEstudiantes.setForeground(Color.BLACK);
    }//GEN-LAST:event_btnEstudiantesMouseExited

    private void btnProfesoresMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnProfesoresMouseEntered
        // TODO add your handling code here:
        btnProfesores.setForeground(COLOR_HOVER);
    }//GEN-LAST:event_btnProfesoresMouseEntered

    private void btnProfesoresMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnProfesoresMouseExited
        // TODO add your handling code here:
        btnProfesores.setForeground(Color.BLACK);
    }//GEN-LAST:event_btnProfesoresMouseExited

    private void btnClasesMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnClasesMouseEntered
        // TODO add your handling code here:
        btnClases.setForeground(COLOR_HOVER);
    }//GEN-LAST:event_btnClasesMouseEntered

    private void btnClasesMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnClasesMouseExited
        // TODO add your handling code here:
        btnClases.setForeground(Color.BLACK);
    }//GEN-LAST:event_btnClasesMouseExited

    private void btnPagosMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnPagosMouseEntered
        // TODO add your handling code here:
        btnPagos.setForeground(COLOR_HOVER);
    }//GEN-LAST:event_btnPagosMouseEntered

    private void btnPagosMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnPagosMouseExited
        // TODO add your handling code here:
        btnPagos.setForeground(Color.BLACK);
    }//GEN-LAST:event_btnPagosMouseExited

    private void btnReportesMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnReportesMouseEntered
        // TODO add your handling code here:
        btnReportes.setForeground(COLOR_HOVER);
    }//GEN-LAST:event_btnReportesMouseEntered

    private void btnReportesMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnReportesMouseExited
        // TODO add your handling code here:
        btnReportes.setForeground(Color.BLACK);
    }//GEN-LAST:event_btnReportesMouseExited

    private void btnClasesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClasesActionPerformed
        // TODO add your handling code here:
        navegador.mostrar("clase");
    }//GEN-LAST:event_btnClasesActionPerformed

    private void btnPagosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPagosActionPerformed
        // TODO add your handling code here:
        navegador.mostrar("pago");
    }//GEN-LAST:event_btnPagosActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClases;
    private javax.swing.JButton btnEstudiantes;
    private javax.swing.JButton btnPagos;
    private javax.swing.JButton btnProfesores;
    private javax.swing.JButton btnReportes;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel panelPrincipal;
    // End of variables declaration//GEN-END:variables
}
