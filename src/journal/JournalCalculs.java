package journal;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class JournalCalculs {

    private static JournalCalculs instance;
    private List<String> journal;
    private final String FICHIER = "journal.txt";

    private JournalCalculs() {
        journal = new ArrayList<>();
        // Charger l’historique existant si le fichier existe
        try (BufferedReader br = new BufferedReader(new FileReader(FICHIER))) {
            String ligne;
            while ((ligne = br.readLine()) != null) {
                journal.add(ligne);
            }
        } catch (IOException e) {
            // fichier inexistant : pas grave
        }
    }

    public static JournalCalculs getInstance() {
        if (instance == null)
            instance = new JournalCalculs();
        return instance;
    }

    public void enregistrer(String methode, double resultat) {
        String ligne = LocalDateTime.now() + " | " + methode + " = " + resultat;
        journal.add(ligne);
        // sauvegarder dans le fichier
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FICHIER, true))) {
            bw.write(ligne);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Erreur écriture journal : " + e.getMessage());
        }
    }

    public void afficherJournal() {
        journal.forEach(System.out::println);
    }
}
