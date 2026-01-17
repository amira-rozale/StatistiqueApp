package analyse;

import journal.JournalCalculs;
import strategie.MethodeStatistique;

import java.util.List;

public class Analyseur {

    private MethodeStatistique methode;

    public void setMethode(MethodeStatistique methode) {
        this.methode = methode;
    }

    public double analyser(List<Double> donnees) {
        double resultat = methode.calculer(donnees);
        JournalCalculs.getInstance()
                .enregistrer(methode.getNom(), resultat);
        return resultat;
    }
}
