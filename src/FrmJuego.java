import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

/**
 * Ventana principal del juego "Apuntado".
 * Contiene dos pestañas (una por jugador) con las cartas repartidas,
 * un botón para repartir y otro para verificar figuras y puntaje.
 * La interfaz replica el diseño original de la imagen de referencia.
 */
public class FrmJuego extends JFrame {

    private JPanel      pnlJugador1;
    private JPanel      pnlJugador2;
    private Jugador     jugador1 = new Jugador();
    private Jugador     jugador2 = new Jugador();
    private JTabbedPane tpJugadores;

    public FrmJuego() {
        // --- Configuración de la ventana ---
        setSize(500, 300);
        setTitle("Juguemos al Apuntado!");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // --- Botón Repartir ---
        JButton btnRepartir = new JButton("Repartir");
        btnRepartir.setBounds(10, 10, 100, 25);
        add(btnRepartir);

        // --- Botón Verificar ---
        JButton btnVerificar = new JButton("Verificar");
        btnVerificar.setBounds(120, 10, 100, 25);
        add(btnVerificar);

        // --- Panel de pestañas (JTabbedPane) ---
        tpJugadores = new JTabbedPane();
        tpJugadores.setBounds(10, 50, 470, 200);
        add(tpJugadores);

        // Panel jugador 1 – fondo verde (igual a la imagen de referencia)
        pnlJugador1 = new JPanel();
        pnlJugador1.setBackground(new Color(0, 200, 0));

        // Panel jugador 2 – también verde para mantener consistencia visual
        pnlJugador2 = new JPanel();
        pnlJugador2.setBackground(new Color(0, 200, 0));

        tpJugadores.addTab("Martín Estrada Contreras", pnlJugador1);
        tpJugadores.addTab("Raúl Vidal",               pnlJugador2);

        // --- Eventos ---
        btnRepartir.addActionListener(e -> repartir());
        btnVerificar.addActionListener(e -> verificar());
    }

    /** Reparte cartas a ambos jugadores y las muestra en sus respectivos paneles. */
    private void repartir() {
        jugador1.repartir();
        jugador2.repartir();
        jugador1.mostrar(pnlJugador1);
        jugador2.mostrar(pnlJugador2);
    }

    /**
     * Verifica la mano del jugador actualmente seleccionado:
     * muestra grupos, escaleras de la misma pinta y el puntaje de las cartas sobrantes.
     */
    private void verificar() {
        Jugador jugadorActual = (tpJugadores.getSelectedIndex() == 0) ? jugador1 : jugador2;
        String resumen = jugadorActual.getResumenVerificacion();
        JOptionPane.showMessageDialog(this, resumen, "Resultado", JOptionPane.INFORMATION_MESSAGE);
    }
}
