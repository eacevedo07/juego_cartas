import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class FrmJuego extends JFrame {

    private JPanel      pnlJugador1;
    private JPanel      pnlJugador2;
    private Jugador     jugador1 = new Jugador();
    private Jugador     jugador2 = new Jugador();
    private JTabbedPane tpJugadores;

    public FrmJuego() {
        setSize(500, 300);
        setTitle("Juguemos al Apuntado!");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JButton btnRepartir = new JButton("Repartir");
        btnRepartir.setBounds(10, 10, 100, 25);
        add(btnRepartir);

        JButton btnVerificar = new JButton("Verificar");
        btnVerificar.setBounds(120, 10, 100, 25);
        add(btnVerificar);

        tpJugadores = new JTabbedPane();
        tpJugadores.setBounds(10, 50, 470, 200);
        add(tpJugadores);

        pnlJugador1 = new JPanel();
        pnlJugador1.setBackground(new Color(0, 200, 0));

        pnlJugador2 = new JPanel();
        pnlJugador2.setBackground(new Color(0, 200, 0));

        tpJugadores.addTab("Martín Estrada Contreras", pnlJugador1);
        tpJugadores.addTab("Raúl Vidal",               pnlJugador2);

        btnRepartir.addActionListener(e -> repartir());
        btnVerificar.addActionListener(e -> verificar());
    }

    private void repartir() {
        jugador1.repartir();
        jugador2.repartir();
        jugador1.mostrar(pnlJugador1);
        jugador2.mostrar(pnlJugador2);
    }

    private void verificar() {
        Jugador jugadorActual = (tpJugadores.getSelectedIndex() == 0) ? jugador1 : jugador2;
        String resumen = jugadorActual.getResumenVerificacion();
        JOptionPane.showMessageDialog(this, resumen, "Resultado", JOptionPane.INFORMATION_MESSAGE);
    }
}
