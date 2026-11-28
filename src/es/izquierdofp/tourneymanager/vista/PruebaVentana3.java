package es.izquierdofp.tourneymanager.vista;
 
import es.izquierdofp.tourneymanager.datos.DatabaseManager;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;
 
public class PruebaVentana3 {
 
    public static void main(String[] args) {
        DatabaseManager.inicializar();
        SwingUtilities.invokeLater(() -> {
            Tema.iniciar();
            JFrame ventana = new JFrame("Prueba - Todo");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 
            JTabbedPane pestanas = new JTabbedPane();
            pestanas.addTab("Torneos", new PanelTorneos());
            pestanas.addTab("Inscripciones", new PanelInscripciones());
 
            JButton clasificacion = new JButton("Clasificación");
            clasificacion.addActionListener(e -> new ClasificacionDialog(ventana).setVisible(true));
            JButton tema = new JButton("Cambiar tema");
            tema.addActionListener(e -> Tema.alternar());
            JLabel hora = new JLabel();
            new Reloj(hora).iniciar();
 
            JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT));
            barra.add(clasificacion);
            barra.add(tema);
            barra.add(hora);
 
            ventana.add(pestanas);
            ventana.add(barra, java.awt.BorderLayout.SOUTH);
            ventana.setSize(800, 500);
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
