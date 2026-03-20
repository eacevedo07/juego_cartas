import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 * Representa una carta individual de la baraja inglesa (52 cartas).
 * Cada carta tiene un índice del 1 al 52, del cual se derivan su pinta y nombre.
 *
 * Distribución de índices:
 *   1–13  : Trébol  (AS, 2, 3, ..., KING)
 *  14–26  : Pica    (AS, 2, 3, ..., KING)
 *  27–39  : Corazón (AS, 2, 3, ..., KING)
 *  40–52  : Diamante(AS, 2, 3, ..., KING)
 */
public class Carta {
    private int indice;

    public Carta(Random r) {
        indice = r.nextInt(52) + 1;
    }

    /** Muestra la carta gráficamente en el panel en la posición (x, y). */
    public void mostrar(JPanel pnl, int x, int y) {
        String nombreImagen = "imagenes/Carta" + indice + ".jpg";
        ImageIcon imgCarta = new ImageIcon(getClass().getResource(nombreImagen));

        JLabel lblCarta = new JLabel(imgCarta);
        lblCarta.setBounds(x, y, imgCarta.getIconWidth(), imgCarta.getIconHeight());

        pnl.add(lblCarta);

        lblCarta.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                JOptionPane.showMessageDialog(null, getNombre() + " de " + getPinta());
            }
        });
    }

    /** Retorna la pinta (TREBOL, PICA, CORAZON o DIAMANTE) de la carta. */
    public Pinta getPinta() {
        if (indice <= 13)  return Pinta.TREBOL;
        if (indice <= 26)  return Pinta.PICA;
        if (indice <= 39)  return Pinta.CORAZON;
        return Pinta.DIAMANTE;
    }

    /** Retorna el nombre (AS, DOS, ..., KING) de la carta. */
    public NombreCarta getNombre() {
        int residuo = indice % 13;
        if (residuo == 0) residuo = 13;
        return NombreCarta.values()[residuo - 1];
    }

    /**
     * Retorna el valor numérico de la carta para el cálculo de puntaje.
     * AS, JACK, QUEEN y KING valen 10; el resto vale su número.
     */
    public int getValor() {
        return getNombre().getValor();
    }

    /** Índice interno de la carta (1–52), usado para comparaciones. */
    public int getIndice() {
        return indice;
    }
}
