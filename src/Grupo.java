/**
 * Enum que representa los posibles grupos (figuras) formados por cartas del mismo nombre.
 * El ordinal corresponde a la cantidad de cartas que forman el grupo:
 *   0 -> no aplica (no se usa), 1 -> no aplica (1 carta sola),
 *   2 -> PAR, 3 -> TERNA, 4 -> CUARTA, 5 -> QUINTA, ...
 */
public enum Grupo {
    NINGUNO,   // 0 - no usado
    SOLA,      // 1 - no usado
    PAR,       // 2 - dos cartas iguales
    TERNA,     // 3 - tres cartas iguales
    CUARTA,    // 4 - cuatro cartas iguales
    QUINTA,    // 5
    SEXTA,     // 6
    SEPTIMA,   // 7
    OCTAVA,    // 8
    NOVENA,    // 9
    DECIMA     // 10
}
