package es.izquierdofp.tourneymanager.vista;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JLabel;
import javax.swing.Timer;

public class Reloj {

    private final Timer temporizador;

    public Reloj(JLabel etiqueta) {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm:ss");
        temporizador = new Timer(1000, e -> etiqueta.setText(LocalTime.now().format(formato)));
        temporizador.setInitialDelay(0);
    }

    public void iniciar() {
        temporizador.start();
    }

    public void parar() {
        temporizador.stop();
    }
}