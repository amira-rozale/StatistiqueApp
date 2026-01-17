package strategie;

import java.util.List;

public interface MethodeStatistique {
    double calculer(List<Double> donnees);
    String getNom();
}
