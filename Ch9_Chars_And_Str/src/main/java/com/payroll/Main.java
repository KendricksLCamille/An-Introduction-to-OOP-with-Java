package com.payroll;

import java.io.*;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        var main = new Main();
        var nonNullResource = Objects.requireNonNull(Main.class.getClassLoader().getResource("input.txt"));
        var inputPath = Path.of(nonNullResource.getPath());
        var outputPath = Path.of("output.txt");
        try {
            var words = main.getListOfWordsFromPath(inputPath);
            var wordOccurrence = main.getWordAccordance(words.stream());
            var resultString = main.wordOccurenceToString(wordOccurrence);
            main.saveWordOccurrenceStringToPath(outputPath, resultString);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public List<String> getListOfWordsFromPath(Path path) throws FileNotFoundException {
        List<String> words = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path.toFile()))) {
            br.lines().forEach(line -> {
                var innerWords = Stream.of(line.split(" "));
                words.addAll(innerWords.toList());
            });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return words;
    }

    public Map<String, Long> getWordAccordance(Stream<String> words) {
        var wordAccordance = new HashMap<String, Long>();
        words.forEach(word -> {
            if(!wordAccordance.containsKey(word)) {
                wordAccordance.put(word, 1L);
            }
            wordAccordance.put(word, wordAccordance.get(word) + 1);
        });
        return wordAccordance;
    }

    public String wordOccurenceToString(Map<String, Long> textToOccurrence) {
        var sb = new StringBuilder();
        textToOccurrence.forEach((key, value) -> sb.append(key).append(" ").append(value).append("\n"));
        return sb.toString();
    }

    public void saveWordOccurrenceStringToPath(Path path, String text) throws IOException {
        FileWriter fw = new FileWriter(path.toString());
        fw.write(text);
        fw.close();
    }
}