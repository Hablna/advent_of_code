package AOC;

import java.util.HashSet;
import java.util.Set;

public class day5 {

    public long combinaison() {
        String[] boutons = "[/3] [*5] [*8] [bksp] [9] [1->9] [2] [oct] [0->3]".replace("[", "").replace("]", "").trim().split(" ");
        Set<Long> vus = new HashSet<>(Set.of(0L));
        boolean change = true;

        while (change) {
            Set<Long> suivants = new HashSet<>();
            for (String b : boutons) {
                for (long ecran : vus) {
                    suivants.add(appliquer(ecran, b));
                }
            }
            change = vus.addAll(suivants);
        }
        return vus.stream().mapToLong(Long::longValue).sum();
    }

    public long appliquer(long ecran, String bouton) {
        if (bouton.startsWith("*")) {
            long facteur = Long.parseLong(bouton.substring(1));
            long rendu = ecran * facteur;
            if (isTooLong(rendu)){
                return ecran;
            }
            return rendu;
        }

        if (bouton.startsWith("/")) {
            long deno = Long.parseLong(bouton.substring(1));
            return ecran / deno;
        }

        if (bouton.contains("->")) {
            String[] s = bouton.split("->");
            String ecranString = Long.toString(ecran);
            long rendu = Long.parseLong(ecranString.replace(s[0], s[1]));
            if (isTooLong(rendu)){
                return ecran;
            }
            return rendu;
        }

        if (bouton.equals("oct")) {
            long rendu =  Long.parseLong(Long.toOctalString(ecran));
            if (isTooLong(rendu)){
                return ecran;
            }
            return rendu;
        }

        if (bouton.equals("bksp")) {
            return ecran / 10;
        }
        long rendu = Long.parseLong(ecran + bouton);
        if (isTooLong(rendu)){
            return ecran;
        }
        return rendu;
    }

    public boolean isTooLong (Long ecran) {
        return String.valueOf(ecran).length() > 4;
    }
}

