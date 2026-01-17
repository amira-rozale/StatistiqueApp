package strategie;

import java.util.List;

public class Correlation implements MethodeStatistique {

    public double calculer(List<Double> donnees) {
        return 0.85; // simplifié
    }

    public String getNom() {
        return "Corrélation";
    }
}
