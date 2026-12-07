package org.example.AOC2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class day2 {
    private static final List<String> COULEURS = List.of("r","o","y","g","b","v");;
    private static final Path ENTREE = Path.of("C:\\Users\\HALIROUNAMANOU-32255\\IdeaProjects\\test\\src\\main\\java\\org\\example\\entree");
    public String lireEntree() throws IOException {

        return Files.readString(Path.of(ENTREE.toUri())).trim();
    }

    public int recherche() throws IOException {
        int position = 0;

        for (char couleur : lireEntree().toCharArray()){
            if ("roygbv".indexOf(couleur) < 0){
                throw new IllegalArgumentException("caractere inattendu "+ couleur +"'" );
            }
            position++;

            while(couleur != getValeur(position).charAt(0)){
                position++;
            }
        }
        return position;
    }

    public String getValeur(int i){
        int index = i % COULEURS.size();
        return COULEURS.get(index);
    }

}
