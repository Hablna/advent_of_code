package AOC;

import java.util.HashSet;
import java.util.Set;

public class day5 {

    public long combinaison(){
        String[] boutons = "[/3] [*5] [*8] [bksp] [9] [1->9] [2] [oct] [0->3]".replace("[", "").replace("]", "").trim().split(" ");
        Set<Long> set1 = new HashSet<Long>();
        Set<Long> set2 = new HashSet<Long>();
        Set<Long> set3 = new HashSet<Long>();

        for (int i = 0; i < 3; i++){
            //Appuie 1
            if (i==0){
                long ecran = 0;
                for (String b : boutons){
                    set1.add(appliquer(ecran, b));
                }
                //Appuie 2
            } else if (i == 1) {
                for (String b : boutons){
                    for (long ecran : set1){
                        set2.add(appliquer(ecran, b));
                    }
                }
                //Appuie 3
            } else if (i == 2 ) {
                for (String b : boutons){
                    for (long ecran : set2){
                        set3.add(appliquer(ecran, b));
                    }
                }
            }

        }

        set3.addAll(set2);
        set3.addAll(set1);
        return set3.stream().mapToLong(Long::longValue).sum();
    }

    public long appliquer(long ecran, String bouton){
        if (bouton.startsWith("*")){
            long facteur = Long.parseLong(bouton.substring(1));
            return ecran * facteur;
        }

        if (bouton.startsWith("/")){
            long deno = Long.parseLong(bouton.substring(1));
            return ecran / deno;
        }

        if (bouton.contains("->")){
            String[] s = bouton.split("->");
            String ecranString = Long.toString(ecran);
            return Long.parseLong(ecranString.replace(s[0], s[1]));
        }

        if (bouton.equals("oct")){
            return Long.parseLong(Long.toOctalString(ecran));
        }

        if (bouton.equals("bksp")){
            return ecran/10;
        }

        return Long.parseLong(ecran+bouton);
    }

}
