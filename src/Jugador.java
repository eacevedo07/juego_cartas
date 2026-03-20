import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import javax.swing.JPanel;

/**
 * Representa a un jugador del juego.
 * Gestiona sus 10 cartas, muestra la mano en el panel gráfico,
 * detecta grupos (pares, ternas, cuartas por nombre), escaleras (secuencias
 * de la misma pinta) y calcula el puntaje de las cartas sobrantes.
 */
public class Jugador {

    private static final int TOTAL_CARTAS    = 10;
    private static final int MARGEN_SUPERIOR  = 10;
    private static final int MARGEN_IZQUIERDA = 10;
    private static final int DISTANCIA        = 40;

    private Carta[] cartas = new Carta[TOTAL_CARTAS];
    private Random  r      = new Random();

    // ------------------------------------------------------------------
    // Repartir y mostrar
    // ------------------------------------------------------------------

    /** Reparte 10 cartas aleatorias al jugador. */
    public void repartir() {
        for (int i = 0; i < cartas.length; i++) {
            cartas[i] = new Carta(r);
        }
    }

    /** Despliega las cartas gráficamente en el panel indicado. */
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

    // ------------------------------------------------------------------
    // Grupos por nombre (pares, ternas, cuartas de mismo nombre)
    // ------------------------------------------------------------------

    /**
     * Detecta y retorna como texto los grupos de cartas del mismo nombre
     * que tengan 2 o más repeticiones (PAR, TERNA, CUARTA).
     *
     * @return texto con los grupos encontrados, o "" si no hay ninguno.
     */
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

    // ------------------------------------------------------------------
    // Escaleras (secuencias de la misma pinta, longitud >= 4)
    // ------------------------------------------------------------------

    /**
     * Detecta escaleras de la misma pinta (secuencias de 4 o más cartas
     * consecutivas ordenadas por su nombre ordinal).
     *
     * @return lista de objetos {@link Escalera} encontrados.
     */
    public List<Escalera> getEscaleras() {
        List<Escalera> resultado = new ArrayList<>();

        // Procesar cada pinta por separado
        for (Pinta pinta : Pinta.values()) {
            // Recoger cartas de esta pinta y ordenarlas por ordinal de NombreCarta
            List<Carta> cartasPinta = new ArrayList<>();
            for (Carta carta : cartas) {
                if (carta.getPinta() == pinta) {
                    cartasPinta.add(carta);
                }
            }
            if (cartasPinta.size() < 4) continue;  // no puede haber escalera

            // Ordenar por ordinal (AS=0, DOS=1, ..., KING=12)
            cartasPinta.sort(Comparator.comparingInt(c -> c.getNombre().ordinal()));

            // Eliminar duplicados de nombre (si hay dos 7 de pica, solo cuenta uno)
            List<Carta> sinDuplicados = new ArrayList<>();
            Set<NombreCarta> vistos = new HashSet<>();
            for (Carta c : cartasPinta) {
                if (vistos.add(c.getNombre())) {
                    sinDuplicados.add(c);
                }
            }

            // Buscar subsecuencias consecutivas de longitud >= 4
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

    /**
     * Retorna como texto las escaleras detectadas.
     *
     * @return texto con cada escalera en una línea, o "" si no hay ninguna.
     */
    public String getEscalerasTexto() {
        List<Escalera> escaleras = getEscaleras();
        if (escaleras.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        for (Escalera e : escaleras) {
            sb.append(e.toString()).append("\n");
        }
        return sb.toString();
    }

    // ------------------------------------------------------------------
    // Puntaje (cartas que no conforman figuras)
    // ------------------------------------------------------------------

    /**
     * Calcula el puntaje del jugador con base en las cartas que NO forman
     * parte de ninguna figura (ni grupo de igual nombre ni escalera).
     *
     * Regla de valores:
     *   AS, JACK, QUEEN, KING → 10 puntos
     *   Resto                  → valor numérico del nombre (2–10)
     *
     * @return puntaje total de las cartas sobrantes.
     */
    public int getPuntaje() {
        // Marcar qué cartas participan en alguna figura
        boolean[] enFigura = new boolean[TOTAL_CARTAS];

        // --- Marcar cartas en grupos por nombre ---
        int[] contadores = new int[NombreCarta.values().length];
        for (Carta carta : cartas) {
            contadores[carta.getNombre().ordinal()]++;
        }
        for (int i = 0; i < cartas.length; i++) {
            if (contadores[cartas[i].getNombre().ordinal()] >= 2) {
                enFigura[i] = true;
            }
        }

        // --- Marcar cartas en escaleras ---
        List<Escalera> escaleras = getEscaleras();
        for (Escalera escalera : escaleras) {
            // Construir set de nombres de la escalera
            Set<NombreCarta> nombresEscalera = new HashSet<>();
            for (Carta c : escalera.getCartas()) {
                nombresEscalera.add(c.getNombre());
            }
            // Marcar las cartas de esa pinta y esos nombres
            for (int i = 0; i < cartas.length; i++) {
                if (cartas[i].getPinta() == escalera.getPinta() &&
                    nombresEscalera.contains(cartas[i].getNombre())) {
                    enFigura[i] = true;
                }
            }
        }

        // --- Sumar puntaje de cartas sobrantes ---
        int puntaje = 0;
        for (int i = 0; i < cartas.length; i++) {
            if (!enFigura[i]) {
                puntaje += cartas[i].getValor();
            }
        }
        return puntaje;
    }

    /**
     * Retorna el resumen completo de verificación: grupos, escaleras y puntaje.
     *
     * @return cadena de texto con toda la información del jugador.
     */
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
