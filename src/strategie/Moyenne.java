package strategie;

import java.util.List;

public class Moyenne implements MethodeStatistique {

    public double calculer(List<Double> donnees) {
        return donnees.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0);
    }

    public String getNom() {
        return "Moyenne";
    }
}
