import java.util.ArrayList;
import java.util.List;

public class Escalera {
    private final Pinta pinta;
    private final List<Carta> cartas;

    public Escalera(Pinta pinta, List<Carta> cartas) {
        this.pinta   = pinta;
        this.cartas  = new ArrayList<>(cartas);
    }

    public Pinta getPinta() {
        return pinta;
    }

    public int getLongitud() {
        return cartas.size();
    }

    public List<Carta> getCartas() {
        return cartas;
    }

   
    public String getNombreFigura() {
        if (cartas.size() < 4) return "";
        return Grupo.values()[cartas.size()].name();
    }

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
