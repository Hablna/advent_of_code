package AOC;

import java.util.HashSet;
import java.util.Set;

public class day5 {

    public long combinaison() {
        String[] boutons = "[/3] [*5] [*8] [bksp] [9] [1->9] [2] [oct] [0->3]".replace("[", "").replace("]", "").trim().split(" ");
        Set<Long> vus = new HashSet<>(Set.of(0L));

        for (int i = 0; i < 3; i++) {
            Set<Long> suivants = new HashSet<>();
            for (String b : boutons) {
                for (long ecran : vus) {
                    suivants.add(appliquer(ecran, b));
                }
            }
            vus.addAll(suivants);
        }
        return vus.stream().mapToLong(Long::longValue).sum();
    }

    public long appliquer(long ecran, String bouton) {
        if (bouton.startsWith("*")) {
            long facteur = Long.parseLong(bouton.substring(1));
            return ecran * facteur;
        }

        if (bouton.startsWith("/")) {
            long deno = Long.parseLong(bouton.substring(1));
            return ecran / deno;
        }

        if (bouton.contains("->")) {
            String[] s = bouton.split("->");
            String ecranString = Long.toString(ecran);
            return Long.parseLong(ecranString.replace(s[0], s[1]));
        }

        if (bouton.equals("oct")) {
            return Long.parseLong(Long.toOctalString(ecran));
        }

        if (bouton.equals("bksp")) {
            return ecran / 10;
        }

        return Long.parseLong(ecran + bouton);
    }

}

