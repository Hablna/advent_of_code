public class day6 {
  public String coordonnees(String cible, int[] pos1, int[] pos2, int[] pos3) throws IOException {
        Map<String, Set<String>> grille = realignement();   // grille neuve (middleLight vide la sienne)
        int m = (int) Math.round(Math.sqrt(grille.size())) - 1;   // côté de la grille - 1

        // ---- Étape 1 : dessiner la grille (ligne, colonne) en comptant les pas depuis 2 coins ----

        // Coin A : n'importe quelle lumière avec 2 voisins
        String coinA = null;
        for (Map.Entry<String, Set<String>> entry : grille.entrySet()) {
            if (entry.getValue().size() == 2) {
                coinA = entry.getKey();
                break;
            }
        }
        Map<String, Integer> pasDepuisA = distances(coinA, grille);

        // Coin B : un coin sur le même côté que A, donc à m pas (le coin opposé est à 2m)
        String coinB = null;
        for (Map.Entry<String, Set<String>> entry : grille.entrySet()) {
            if (entry.getValue().size() == 2 && pasDepuisA.get(entry.getKey()) == m) {
                coinB = entry.getKey();
                break;
            }
        }
        Map<String, Integer> pasDepuisB = distances(coinB, grille);

        // pasDepuisA = ligne + colonne  et  pasDepuisB = ligne + (m - colonne)
        Map<String, int[]> dessin = new HashMap<>();
        for (String lumiere : grille.keySet()) {
            int a = pasDepuisA.get(lumiere);
            int b = pasDepuisB.get(lumiere);
            int ligne = (a + b - m) / 2;
            int colonne = (a - b + m) / 2;
            dessin.put(lumiere, new int[]{ligne, colonne});
        }

        // ---- Étape 2 : essayer les 8 façons de poser la feuille ----
        for (int orientation = 0; orientation < 8; orientation++) {
            // Décalage pour que la lumière 1 tombe pile sur pos1
            int[] p1 = orienter(dessin.get("1"), orientation);
            int decalX = pos1[0] - p1[0];
            int decalY = pos1[1] - p1[1];

            int[] p2 = placer(dessin.get("2"), orientation, decalX, decalY);
            int[] p3 = placer(dessin.get("3"), orientation, decalX, decalY);

            if (Arrays.equals(p2, pos2) && Arrays.equals(p3, pos3)) {
                int[] p = placer(dessin.get(cible), orientation, decalX, decalY);
                return p[0] + "," + p[1];
            }
        }
        throw new IllegalStateException("Aucune orientation ne place 1, 2 et 3 correctement");
    }

    /** Nombre de fils à traverser depuis "depart" jusqu'à chaque lumière (parcours en largeur). */
    public Map<String, Integer> distances(String depart, Map<String, Set<String>> grille) {
        Map<String, Integer> pas = new HashMap<>();
        Deque<String> file = new ArrayDeque<>();
        pas.put(depart, 0);
        file.add(depart);

        while (!file.isEmpty()) {
            String courante = file.poll();
            for (String voisin : grille.get(courante)) {
                if (!pas.containsKey(voisin)) {          // pas encore visitée
                    pas.put(voisin, pas.get(courante) + 1);
                    file.add(voisin);
                }
            }
        }
        return pas;
    }

    /**
     * Tourne / retourne une position. Les 3 bits de "orientation" disent :
     * bit 1 : échanger ligne et colonne, bit 2 : inverser la 1re, bit 4 : inverser la 2e.
     * Les 8 combinaisons donnent les 4 rotations et leurs 4 miroirs.
     */
    private int[] orienter(int[] p, int orientation) {
        int x = p[0];
        int y = p[1];
        if ((orientation & 1) != 0) { int tmp = x; x = y; y = tmp; }
        if ((orientation & 2) != 0) { x = -x; }
        if ((orientation & 4) != 0) { y = -y; }
        return new int[]{x, y};
    }

    private int[] placer(int[] p, int orientation, int decalX, int decalY) {
        int[] o = orienter(p, orientation);
        return new int[]{o[0] + decalX, o[1] + decalY};
    }
}
