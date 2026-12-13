package AOC.day3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class day3 {
    public static Path ENTREE = Path.of("C:\\discover\\transverse\\java-entrainement\\AOC\\entree");

    public List<String> lireEntree() throws IOException {
        List<String> entrees = Files.readAllLines(ENTREE);
        return entrees;
    }

    public int compteCarree(List<Arbre> arbres) {
        Set<Arbre> ensemble = new HashSet<>(arbres);
        int compte = 0;
        for (Arbre a : arbres) {          // a = coin haut-gauche
            for (Arbre b : arbres) {      // b = coin bas-droite
                int cote = b.x() - a.x();
                if (cote > 0 && b.y() - a.y() == cote
                        && ensemble.contains(new Arbre(a.x(), b.y()))
                        && ensemble.contains(new Arbre(b.x(), a.y()))) {
                    compte++;
                }
            }
        }
        return compte;
    }

    // Partie 2 : carrés dans n'importe quelle orientation.
    // On prend chaque couple (a, b) comme un côté du carré, vecteur (dx, dy).
    // En tournant ce vecteur de 90° on obtient (-dy, dx) : les deux autres coins
    // sont alors c = b + (-dy, dx) et d = a + (-dy, dx).
    // Chaque carré est trouvé 4 fois (une fois par côté, parcouru dans le même sens), d'où / 4.
    public int compteCarreesPivotes(List<Arbre> arbres) {
        Set<Arbre> ensemble = new HashSet<>(arbres);
        int compte = 0;
        for (Arbre a : arbres) {
            for (Arbre b : arbres) {
                if (a.equals(b)) continue;
                int dx = b.x() - a.x();
                int dy = b.y() - a.y();
                if (ensemble.contains(new Arbre(b.x() - dy, b.y() + dx))
                        && ensemble.contains(new Arbre(a.x() - dy, a.y() + dx))) {
                    compte++;
                }
            }
        }
        return compte / 4;
    }

    public List<Arbre> getArbres() throws IOException {
        List<String> entree = lireEntree();
        List<Arbre> arbres = new ArrayList<>();
        for (int y = 0; y < entree.size(); y++) {
            for (int x = 0; x < entree.get(0).length(); x++) {
                if (entree.get(y).charAt(x) == '#') {
                    Arbre arbre = new Arbre(x, y);
                    arbres.add(arbre);
                }
            }
        }
        return arbres;
    }
}
