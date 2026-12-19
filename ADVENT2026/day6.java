package AOC;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class day6 {
    public static Path ENTREE = Path.of("C:\\discover\\transverse\\java-entrainement\\AOC\\entree");

    public String middleLight() throws IOException {
        Map<String, Set<String>> listLights = realignement();

        while (listLights.size() > 1) {
            List<String> bord = new ArrayList<>();
            for (Map.Entry<String, Set<String>> entry : listLights.entrySet()){
                if (entry.getValue().size() < 4){
                    bord.add(entry.getKey());
                }
            }
            for (String b : bord){
                deleteBoderAndRecurrence(b, listLights);
            }
        }

        return listLights.keySet().iterator().next();
    }

    public Map<String, Set<String>> realignement() throws IOException {
        List<String> input = Files.readAllLines(ENTREE);
        List<String[]> lights = new ArrayList<>();

        HashMap<String, Set<String>> listLights = new HashMap<>();
        for (String in : input) {
            String[] s = in.trim().split("[,-]");

            String firstLight = s[0];
            for (int i = 1; i < s.length; i++) {
                String currentLight = s[i];
                //Si la clé lumière n'existe pas on la crée et lui associe une nouvelle Hashset, puis on ajoute la valeur de la lumière courante
                listLights.computeIfAbsent(firstLight, k -> new HashSet<>()).add(currentLight);
                listLights.computeIfAbsent(currentLight, k -> new HashSet<>()).add(firstLight);
            }
        }
        return listLights;
    }

    public void deleteBoderAndRecurrence(String light, Map<String, Set<String>> listeLumieres) {
        for (String voisin : listeLumieres.remove(light)) {   // remove renvoie les voisins de light
            listeLumieres.get(voisin).remove(light);
        }
    }

}
