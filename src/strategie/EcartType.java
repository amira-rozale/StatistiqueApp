package strategie;

import java.util.List;

public class EcartType implements MethodeStatistique {

    public double calculer(List<Double> donnees) {
        double moyenne = donnees.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0);

        double variance = donnees.stream()
                .mapToDouble(x -> Math.pow(x - moyenne, 2))
                .average()
                .orElse(0);

        return Math.sqrt(variance);
    }

    public String getNom() {
        return "Écart-Type";
    }
}
