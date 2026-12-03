package org.example.AOC2026;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class day1 {
    String filePath = "C:\\Users\\HALIROUNAMANOU-32255\\IdeaProjects\\test\\src\\main\\java\\org\\example\\entree";

    public List<Integer> tronque() throws IOException {
        List<Integer> nombres = Files.lines(Path.of(filePath))
                .map(Integer::parseInt)
                .toList();

        return nombres;
    }

    public int ProduiTop3(List<Integer> nombres){
        List<Integer> top3 = nombres.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<Integer, Long>comparingByValue().reversed()) //DELETE .reversed for part 2
                .limit(3)
                .map(Map.Entry::getKey)
                .toList();

        return top3.stream().reduce(1, (a, b) -> a * b);
    }
}
