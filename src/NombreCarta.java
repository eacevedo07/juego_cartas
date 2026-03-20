/**
 * Enum que representa los 13 nombres posibles de una carta de baraja inglesa.
 * El valor numérico de cada carta se usa para calcular el puntaje:
 * AS, JACK, QUEEN y KING valen 10; el resto vale su número correspondiente.
 */
public enum NombreCarta {
    AS(10),
    DOS(2),
    TRES(3),
    CUATRO(4),
    CINCO(5),
    SEIS(6),
    SIETE(7),
    OCHO(8),
    NUEVE(9),
    DIEZ(10),
    JACK(10),
    QUEEN(10),
    KING(10);

    private final int valor;

    NombreCarta(int valor) {
        this.valor = valor;
    }

    /** Retorna el valor numérico de la carta para el cálculo de puntaje. */
    public int getValor() {
        return valor;
    }

    /**
     * Indica si esta carta es una "figura de escalera", es decir,
     * si puede participar en una secuencia ordenada de la misma pinta.
     * Para el juego, las escaleras se forman con cartas consecutivas
     * según su ordinal (AS=0, DOS=1, ..., KING=12).
     */
    public boolean esFigura() {
        // AS, JACK, QUEEN, KING no forman escaleras en este juego
        // (se tratan con valor 10 y no participan en escaleras numéricas)
        return this != AS && this != JACK && this != QUEEN && this != KING;
    }
}
