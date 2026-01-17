package utils;

import java.io.*;
import java.util.*;

public class CSVLoader {

    public static List<Double> charger(String fichier) throws IOException {
        List<Double> donnees = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(fichier));
        String ligne;
        while ((ligne = br.readLine()) != null) {
            donnees.add(Double.parseDouble(ligne));
        }
        br.close();
        return donnees;
    }
}
