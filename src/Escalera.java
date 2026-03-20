import java.util.ArrayList;
import java.util.List;

/**
 * Representa una escalera: secuencia de 4 o más cartas consecutivas de la misma pinta.
 * Ejemplo: 10, J, Q, K de Pica → "Cuarta de PICA".
 *
 * Reglas para determinar si una carta participa en la escalera:
 *  - Las cartas se ordenan por su posición ordinal dentro de NombreCarta
 *    (AS=0, DOS=1, ..., KING=12).
 *  - Se consideran escaleras secuencias de longitud >= 4.
 */
public class Escalera {
    private final Pinta pinta;
    private final List<Carta> cartas;

    public Escalera(Pinta pinta, List<Carta> cartas) {
        this.pinta   = pinta;
        this.cartas  = new ArrayList<>(cartas);
    }

    /** Retorna la pinta de la escalera. */
    public Pinta getPinta() {
        return pinta;
    }

    /** Retorna el número de cartas que forman la escalera. */
    public int getLongitud() {
        return cartas.size();
    }

    /** Retorna las cartas que conforman la escalera. */
    public List<Carta> getCartas() {
        return cartas;
    }

    /**
     * Retorna la denominación de la escalera según su longitud,
     * usando el enum Grupo (CUARTA, QUINTA, SEXTA, ...).
     * Escaleras de menos de 4 cartas no se nombran como figura.
     */
    public String getNombreFigura() {
        if (cartas.size() < 4) return "";
        return Grupo.values()[cartas.size()].name();
    }

    /**
     * Descripción completa de la escalera, por ejemplo:
     *   "CUARTA de PICA (10, JACK, QUEEN, KING)"
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getNombreFigura()).append(" de ").append(pinta).append(" (");
        for (int i = 0; i < cartas.size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(cartas.get(i).getNombre());
        }
        sb.append(")");
        return sb.toString();
    }
}
