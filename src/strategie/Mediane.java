package strategie;

import java.util.Collections;
import java.util.List;

public class Mediane implements MethodeStatistique {

    public double calculer(List<Double> donnees) {
        Collections.sort(donnees);
        int n = donnees.size();
        if (n % 2 == 0)
            return (donnees.get(n/2 - 1) + donnees.get(n/2)) / 2;
        return donnees.get(n/2);
    }

    public String getNom() {
        return "Médiane";
    }
}
