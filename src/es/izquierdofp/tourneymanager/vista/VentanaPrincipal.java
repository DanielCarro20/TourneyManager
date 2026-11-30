/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package es.izquierdofp.tourneymanager.vista;
import es.izquierdofp.tourneymanager.datos.EquipoDAO;
import es.izquierdofp.tourneymanager.datos.JugadorDAO;
import es.izquierdofp.tourneymanager.datos.TorneoDAO;

/**
 *
 * @author dan38
 */
public class VentanaPrincipal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName());

    /**
     * Creates new form VentanaPrincipal
     */
        private PanelEquipos panelEquipos;
        private PanelTorneos panelTorneos;
        private PanelInscripciones panelInscripciones;
    
        
        
        
        
    
          public VentanaPrincipal() {
        initComponents();
        setSize(1000, 650);
        setLocationRelativeTo(null);
        panelEquipos = new PanelEquipos();
        pestanas.addTab("Equipos", panelEquipos);
        panelEquipos.setAlCambiar(this::actualizarEstado);
                panelTorneos = new PanelTorneos();
        pestanas.addTab("Torneos", panelTorneos);
        panelTorneos.setAlCambiar(this::actualizarEstado);
        panelInscripciones = new PanelInscripciones();
        pestanas.addTab("Inscripciones", panelInscripciones);
        panelInscripciones.setAlCambiar(this::actualizarEstado);
        actualizarEstado();
        itemEditar.addActionListener(e -> {
            PanelDatos p = panelActivo();
            if (p != null) p.editar();
        });
        itemEliminar.addActionListener(e -> {
            PanelDatos p = panelActivo();
            if (p != null) p.eliminar();
        });
                    itemExportar.addActionListener(e -> exportarCsv());
                    itemTemaOscuro.setSelected(Tema.isOscuro());
                    itemTemaOscuro.addActionListener(e -> Tema.cambiar(itemTemaOscuro.isSelected()));
                            itemAcercaDe.addActionListener(e -> javax.swing.JOptionPane.showMessageDialog(this,
                "TourneyManager 1.0\nTrabajo Nº2 - Desarrollo de Interfaces (2º DAM)\nAutores: Daniel Carazo y WiizMark",
                "Acerca de", javax.swing.JOptionPane.INFORMATION_MESSAGE));
                         javax.swing.JLabel lblHora = new javax.swing.JLabel();
        jPanel1.add(lblHora);
        new Reloj(lblHora).iniciar();
                javax.swing.JMenuItem itemClasificacion = new javax.swing.JMenuItem("Clasificación...");
        jMenu3.add(itemClasificacion);
        itemClasificacion.addActionListener(e -> new ClasificacionDialog(this).setVisible(true));
                            
                            
    }
       
           private PanelDatos panelActivo() {
        java.awt.Component c = pestanas.getSelectedComponent();
        if (c instanceof PanelDatos) {
            return (PanelDatos) c;
        }
        return null;
    }
           
               private java.io.File elegirArchivoCsv() {
        javax.swing.JFileChooser selector = new javax.swing.JFileChooser();
        selector.setDialogTitle("Exportar a CSV");
        selector.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Archivos CSV (*.csv)", "csv"));
        if (selector.showSaveDialog(this) != javax.swing.JFileChooser.APPROVE_OPTION) {
            return null;
        }
        java.io.File archivo = selector.getSelectedFile();
        if (!archivo.getName().toLowerCase().endsWith(".csv")) {
            archivo = new java.io.File(archivo.getParentFile(), archivo.getName() + ".csv");
        }
        return archivo;
    }

         private String celdaCsv(Object valor) {
        String texto = valor == null ? "" : valor.toString();
        if (texto.contains(";") || texto.contains("\"") || texto.contains("\n")) {
            texto = "\"" + texto.replace("\"", "\"\"") + "\"";
        }
        return texto;
    }

    private void escribirCsv(javax.swing.JTable tabla, java.io.File archivo) throws java.io.IOException {
        try (java.io.PrintWriter pw = new java.io.PrintWriter(archivo, "UTF-8")) {
            pw.print('\uFEFF');
            StringBuilder linea = new StringBuilder();
            for (int c = 0; c < tabla.getColumnCount(); c++) {
                if (c > 0) linea.append(';');
                linea.append(celdaCsv(tabla.getColumnName(c)));
            }
            pw.println(linea);
            for (int f = 0; f < tabla.getRowCount(); f++) {
                linea = new StringBuilder();
                for (int c = 0; c < tabla.getColumnCount(); c++) {
                    if (c > 0) linea.append(';');
                    linea.append(celdaCsv(tabla.getValueAt(f, c)));
                }
                pw.println(linea);
            }
        }
    }
        private void exportarCsv() {
        PanelDatos p = panelActivo();
        if (p == null) return;
        java.io.File archivo = elegirArchivoCsv();
        if (archivo == null) return;
        try {
            escribirCsv(p.getTabla(), archivo);
            javax.swing.JOptionPane.showMessageDialog(this, "Exportadas " + p.getTabla().getRowCount() + " filas a " + archivo.getName());
        } catch (java.io.IOException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "No se pudo guardar el archivo: " + ex.getMessage(), "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }
               
    private void actualizarEstado() {
        lblEquipos.setText("Equipos: " + new EquipoDAO().contar());
        lblJugadores.setText("Jugadores: " + new JugadorDAO().contar());
        lblTorneos.setText("Torneos: " + new TorneoDAO().contar());
    }
    
    
    
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pestanas = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        lblEquipos = new javax.swing.JLabel();
        lblJugadores = new javax.swing.JLabel();
        lblTorneos = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        itemExportar = new javax.swing.JMenuItem();
        itemSalir = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        itemNuevo = new javax.swing.JMenuItem();
        itemEditar = new javax.swing.JMenuItem();
        itemEliminar = new javax.swing.JMenuItem();
        itemCatalogos = new javax.swing.JMenuItem();
        jMenu3 = new javax.swing.JMenu();
        itemTemaOscuro = new javax.swing.JCheckBoxMenuItem();
        jMenu4 = new javax.swing.JMenu();
        itemAcercaDe = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("TourneyManager");
        getContentPane().add(pestanas, java.awt.BorderLayout.CENTER);

        lblEquipos.setText("jLabel1");
        jPanel1.add(lblEquipos);

        lblJugadores.setText("jLabel2");
        jPanel1.add(lblJugadores);

        lblTorneos.setText("jLabel3");
        jPanel1.add(lblTorneos);

        getContentPane().add(jPanel1, java.awt.BorderLayout.SOUTH);

        jMenu1.setText("Archivo");

        itemExportar.setText("Exportar CSV...");
        jMenu1.add(itemExportar);

        itemSalir.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_Q, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        itemSalir.setText("Salir");
        itemSalir.addActionListener(this::itemSalirActionPerformed);
        jMenu1.add(itemSalir);

        jMenuBar1.add(jMenu1);

        jMenu2.setText("Edición");

        itemNuevo.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_N, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        itemNuevo.setText("Nuevo");
        itemNuevo.addActionListener(this::itemNuevoActionPerformed);
        jMenu2.add(itemNuevo);

        itemEditar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_E, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        itemEditar.setText("Editar");
        jMenu2.add(itemEditar);

        itemEliminar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_DELETE, 0));
        itemEliminar.setText("Eliminar");
        jMenu2.add(itemEliminar);

        itemCatalogos.setText("Catálogos...");
        itemCatalogos.addActionListener(this::itemCatalogosActionPerformed);
        jMenu2.add(itemCatalogos);

        jMenuBar1.add(jMenu2);

        jMenu3.setText("Ver");

        itemTemaOscuro.setSelected(true);
        itemTemaOscuro.setText("Tema oscuro");
        jMenu3.add(itemTemaOscuro);

        jMenuBar1.add(jMenu3);

        jMenu4.setText("Ayuda");

        itemAcercaDe.setText("Acerca de...");
        jMenu4.add(itemAcercaDe);

        jMenuBar1.add(jMenu4);

        setJMenuBar(jMenuBar1);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void itemSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemSalirActionPerformed
                System.exit(0);
    }//GEN-LAST:event_itemSalirActionPerformed

    private void itemNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemNuevoActionPerformed
                PanelDatos p = panelActivo();
        if (p != null) p.nuevo();
    }//GEN-LAST:event_itemNuevoActionPerformed

    private void itemCatalogosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemCatalogosActionPerformed
                new CatalogosDialog(this).setVisible(true);
        panelEquipos.refrescar();
        actualizarEstado();
    }//GEN-LAST:event_itemCatalogosActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem itemAcercaDe;
    private javax.swing.JMenuItem itemCatalogos;
    private javax.swing.JMenuItem itemEditar;
    private javax.swing.JMenuItem itemEliminar;
    private javax.swing.JMenuItem itemExportar;
    private javax.swing.JMenuItem itemNuevo;
    private javax.swing.JMenuItem itemSalir;
    private javax.swing.JCheckBoxMenuItem itemTemaOscuro;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblEquipos;
    private javax.swing.JLabel lblJugadores;
    private javax.swing.JLabel lblTorneos;
    private javax.swing.JTabbedPane pestanas;
    // End of variables declaration//GEN-END:variables
}
