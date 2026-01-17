import analyse.Analyseur;
import journal.JournalCalculs;
import strategie.*;
import utils.CSVLoader;

import java.util.List;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) throws Exception {

        List<Double> donnees = CSVLoader.charger("data.csv");
        Analyseur analyseur = new Analyseur();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nChoisissez une méthode statistique (0 pour quitter) :");
            for (TypeStatistique t : TypeStatistique.values()) {
                System.out.println(t.getCode() + " - " + t.getLabel());
            }

            int choix = scanner.nextInt();
            if (choix == 0) break;

            TypeStatistique type = TypeStatistique.fromCode(choix);
            if (type == null) {
                System.out.println("Choix invalide !");
                continue;
            }

            MethodeStatistique methode = StrategieFactory.creerStrategie(type);
            analyseur.setMethode(methode);
            double resultat = analyseur.analyser(donnees);
            System.out.println("Résultat : " + resultat);
        }

        System.out.println("\n📘 Journal des calculs (historique complet) :");
        JournalCalculs.getInstance().afficherJournal();
    }
}
