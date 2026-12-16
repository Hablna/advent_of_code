package AOC;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class day4 {
    public static Path ENTREE = Path.of("C:\\discover\\transverse\\java-entrainement\\AOC\\entree");

    public List<String> lireEntree() throws IOException {
        List<String> list = Files.readAllLines(ENTREE);
        return list.stream().map(String::trim).toList(); 
    }
    /** PART 2
    public String lireEntree() throws IOException {
        String newList = "";
        List<String> list = Files.readAllLines(ENTREE);
        for (String line : list) {
            newList = newList + line;
        }
        return newList;
    }**/

    // Vrai si un motif de cette longueur, répété en boucle, peut redonner le code-barres.
    public boolean estPossible(String code, int longueur) {
        char[] motif = new char[longueur]; // '\0' = case encore vide
        for (int i = 0; i < code.length(); i++) {
            char couleur = code.charAt(i);
            if (couleur == '?') continue;

            int position = i % longueur;
            if (motif[position] == '\0') {
                motif[position] = couleur;
            } else if (motif[position] != couleur) {
                return false;
            }
        }
        return true;
    }

    // La plus petite longueur de motif possible.
    public int coutMinimal(String code) {
        for (int longueur = 1; longueur < code.length(); longueur++) {
            if (estPossible(code, longueur)) {
                return longueur;
            }
        }
        return code.length(); // au pire, le motif est le code-barres entier
    }

    public int partie1() throws IOException {
        int total = 0;
        for (String code : lireEntree()) {
            total += coutMinimal(code);
        }
        return total;
    }

    /** PART 2
    public int partie2() throws IOException {
        return coutMinimal(lireEntree());
    }**/
}
