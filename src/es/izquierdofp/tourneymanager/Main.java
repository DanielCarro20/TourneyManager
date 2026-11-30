package es.izquierdofp.tourneymanager;

import es.izquierdofp.tourneymanager.datos.DatabaseManager;
import es.izquierdofp.tourneymanager.vista.VentanaPrincipal;

public class Main {

    public static void main(String[] args) {
        DatabaseManager.inicializar();
        es.izquierdofp.tourneymanager.vista.Tema.iniciar();
        java.awt.EventQueue.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}