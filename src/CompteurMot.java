import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class CompteurMot {

    public static void main(String[] args) {

        // Chemin du fichier à lire
        String filePath = "data/fichier.txt";

        // Compteur total de mots
        int totalMots = 0;

        try {
            // Scanner pour lire le fichier ligne par ligne
            File file = new File(filePath);
            Scanner reader = new Scanner(file);

            // Boucle sur chaque ligne du fichier
            while (reader.hasNextLine()) {

                String line = reader.nextLine();

                // Supprime les espaces inutiles au début et à la fin
                line = line.trim();

                // Vérifie que la ligne n'est pas vide
                if (!line.isEmpty()) {

                    // Découpe la ligne en mots
                    String[] mots = line.split("\\s+");
                    // \\s+ = un ou plusieurs espaces

                    // Ajoute le nombre de mots de la ligne au total
                    totalMots += mots.length;
                }
            }

            reader.close();

        } catch (FileNotFoundException e) {
            System.out.println("Fichier introuvable !");
            e.printStackTrace();
        }

        // Résultat final
        System.out.println("Nombre total de mots : " + totalMots);
    }
}
