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


    public boolean isCarre(Arbre a, Arbre b, Arbre c, Arbre d) {
        double[] distances = {
                distance(a, b),
                distance(a, c),
                distance(b, d),
                distance(c, b),
                distance(d, a),
                distance(d, c)
        };
        Arrays.sort(distances);

        return distances[0] > 0 &&
                distances[0] == distances[1] &&
                distances[0] == distances[2] &&
                distances[0] == distances[3] &&
                distances[4] == distances[5];

    }

    public double distance(Arbre p1, Arbre p2) {
        int deltax = p1.x() - p2.x();
        int deltay = p1.y() - p2.y();
        return Math.sqrt(Math.pow(deltax, 2) + Math.pow(deltay, 2));
    }
}
