package AOC;

public class day8 {
    public String getPassword(String seed, long passwordStart, int passwordLong) {
        StringBuilder mdp = new StringBuilder();
        for (long p = passwordStart; p < passwordStart + passwordLong; p++) {
            mdp.append(lettreA(seed, p));
        }
        return mdp.toString();
    }

    /** La lettre en position "position" (en comptant à partir de 1), sans construire la chaîne. */
    public char lettreA(String seed, long position) {
        long taille = seed.length();
        while (position > taille) {                     // tant qu'on n'est pas dans la graine
            long n = etape(position - taille);          // l'étape qui a ajouté cette lettre
            long avant = taille + (n - 1) * n / 2;      // longueur de la chaîne avant l'étape n
            long k = position - avant;                  // k-ième lettre du bloc ajouté
            position = 2 * n - k;                       // c'est une copie de cette lettre-là
        }
        return seed.charAt((int) (position - 1));
    }

    /** Le plus petit n tel que 1 + 2 + ... + n >= reste. */
    private long etape(long reste) {
        long n = (long) Math.sqrt(2.0 * reste);         // estimation, puis on ajuste
        while (n * (n + 1) / 2 < reste) n++;
        while (n > 1 && (n - 1) * n / 2 >= reste) n--;
        return n;
    }
}
