import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import javax.swing.JPanel;


public class Jugador {

    private static final int TOTAL_CARTAS    = 10;
    private static final int MARGEN_SUPERIOR  = 10;
    private static final int MARGEN_IZQUIERDA = 10;
    private static final int DISTANCIA        = 40;

    private Carta[] cartas = new Carta[TOTAL_CARTAS];
    private Random  r      = new Random();

    public void repartir() {
        for (int i = 0; i < cartas.length; i++) {
            cartas[i] = new Carta(r);
        }
    }

    public void mostrar(JPanel pnl) {
        pnl.setLayout(null);
        pnl.removeAll();
        int posicion = MARGEN_IZQUIERDA + DISTANCIA * (TOTAL_CARTAS - 1);
        for (Carta carta : cartas) {
            carta.mostrar(pnl, posicion, MARGEN_SUPERIOR);
            posicion -= DISTANCIA;
        }
        pnl.repaint();
    }

    public String getGrupos() {
        int[] contadores = new int[NombreCarta.values().length];

        for (Carta carta : cartas) {
            contadores[carta.getNombre().ordinal()]++;
        }

        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i < contadores.length; i++) {
            if (contadores[i] >= 2) {
                resultado.append(Grupo.values()[contadores[i]].name())
                         .append(" de ")
                         .append(NombreCarta.values()[i])
                         .append("\n");
            }
        }
        return resultado.toString();
    }

    public List<Escalera> getEscaleras() {
        List<Escalera> resultado = new ArrayList<>();

        for (Pinta pinta : Pinta.values()) {
            List<Carta> cartasPinta = new ArrayList<>();
            for (Carta carta : cartas) {
                if (carta.getPinta() == pinta) {
                    cartasPinta.add(carta);
                }
            }
            if (cartasPinta.size() < 4) continue;  

            cartasPinta.sort(Comparator.comparingInt(c -> c.getNombre().ordinal()));

            List<Carta> sinDuplicados = new ArrayList<>();
            Set<NombreCarta> vistos = new HashSet<>();
            for (Carta c : cartasPinta) {
                if (vistos.add(c.getNombre())) {
                    sinDuplicados.add(c);
                }
            }

            int inicio = 0;
            while (inicio < sinDuplicados.size()) {
                int fin = inicio;
                while (fin + 1 < sinDuplicados.size() &&
                       sinDuplicados.get(fin + 1).getNombre().ordinal() ==
                       sinDuplicados.get(fin).getNombre().ordinal() + 1) {
                    fin++;
                }
                int longitud = fin - inicio + 1;
                if (longitud >= 4) {
                    resultado.add(new Escalera(pinta,
                        sinDuplicados.subList(inicio, fin + 1)));
                }
                inicio = fin + 1;
            }
        }
        return resultado;
    }

    
    public String getEscalerasTexto() {
        List<Escalera> escaleras = getEscaleras();
        if (escaleras.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        for (Escalera e : escaleras) {
            sb.append(e.toString()).append("\n");
        }
        return sb.toString();
    }

    public int getPuntaje() {
        boolean[] enFigura = new boolean[TOTAL_CARTAS];

        int[] contadores = new int[NombreCarta.values().length];
        for (Carta carta : cartas) {
            contadores[carta.getNombre().ordinal()]++;
        }
        for (int i = 0; i < cartas.length; i++) {
            if (contadores[cartas[i].getNombre().ordinal()] >= 2) {
                enFigura[i] = true;
            }
        }

        List<Escalera> escaleras = getEscaleras();
        for (Escalera escalera : escaleras) {
            Set<NombreCarta> nombresEscalera = new HashSet<>();
            for (Carta c : escalera.getCartas()) {
                nombresEscalera.add(c.getNombre());
            }
            for (int i = 0; i < cartas.length; i++) {
                if (cartas[i].getPinta() == escalera.getPinta() &&
                    nombresEscalera.contains(cartas[i].getNombre())) {
                    enFigura[i] = true;
                }
            }
        }

        int puntaje = 0;
        for (int i = 0; i < cartas.length; i++) {
            if (!enFigura[i]) {
                puntaje += cartas[i].getValor();
            }
        }
        return puntaje;
    }

   
    public String getResumenVerificacion() {
        StringBuilder sb = new StringBuilder();

        String grupos = getGrupos();
        if (!grupos.isEmpty()) {
            sb.append("=== GRUPOS ===\n").append(grupos).append("\n");
        }

        String escaleras = getEscalerasTexto();
        if (!escaleras.isEmpty()) {
            sb.append("=== ESCALERAS ===\n").append(escaleras).append("\n");
        }

        if (sb.length() == 0) {
            sb.append("Sin figuras.\n\n");
        }

        sb.append("=== PUNTAJE (cartas sobrantes) ===\n")
          .append(getPuntaje()).append(" puntos");

        return sb.toString();
    }
}
