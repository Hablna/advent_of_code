package org.example.AOC2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class day7 {
    public Path INPUT = Path.of("C:\\Users\\HALIROUNAMANOU-32255\\IdeaProjects\\test\\src\\main\\java\\org\\example\\AOC2026\\entree");
    public Map<String, String> coordonnees() throws IOException {
        List<String> input = Files.readAllLines(INPUT);
        Map<String, String> coordonneesTexte = new HashMap<>();

        for (String i : input){
            String nom = i.split(" is ")[0].trim();
            String coordoneeTexte = i.split("is")[1].trim();
            coordonneesTexte.put(nom, coordoneeTexte);
        }

        return coordonneesTexte;
    }

    public long [] findPosition(String nom) throws IOException {
        Map<String, String> coordoneesTextes = coordonnees();
        String positionTexte = coordoneesTextes.get(nom);
        String[] instructionSplit = positionTexte.split("[ ,]");

        if (positionTexte.contains("from")){
            long[] position = findPosition(instructionSplit[3]);
            long x = Long.parseLong(instructionSplit[0]);
            long y = Long.parseLong(instructionSplit[1]);

            return new long[]{position[0] + x, position[1] + y};
        } else if (positionTexte.contains("between")) {
            long[] positionA = findPosition(instructionSplit[1]);
            long[] positionB = findPosition(instructionSplit[3]);

            long x = (positionA[0] + positionB[0])/2;
            long y = (positionA[1] + positionB[1])/2;

            return new long[]{ x, y};
        }

        long x = Long.parseLong(instructionSplit[1]);
        long y = Long.parseLong(instructionSplit[2]);

        return new long[]{x, y};
    }
    
    public long[] part1() throws IOException {
        return findPosition("SHOVEL");
    }
}
