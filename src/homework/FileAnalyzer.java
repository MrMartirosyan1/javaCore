package homework;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FileAnalyzer {

    public String readFile(String path) throws IOException {
        StringBuilder text = new StringBuilder();
        try (FileReader reader = new FileReader(path, StandardCharsets.UTF_8)) {
            int c;
            while ((c = reader.read()) != -1) {
                text.append((char) c);
            }
        }
        return text.toString();
    }

    private String[] getWords(String path) throws IOException {
        String text = readFile(path).replaceAll("[^\\p{L}\\p{N}]+", " ").trim();
        if (text.isEmpty()) {
            return new String[0];
        }
        return text.split(" ");
    }

    public int countWords(String path) throws IOException {
        return getWords(path).length;
    }

    public int countCharacters(String path) throws IOException {
        return readFile(path).length();
    }

    public int countLines(String path) throws IOException {
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(path, StandardCharsets.UTF_8))) {
            while (reader.readLine() != null) {
                count++;
            }
        }
        return count;
    }

    public int countWordOccurrences(String path, String word) throws IOException {
        int count = 0;
        for (String w : getWords(path)) {
            if (w.equalsIgnoreCase(word)) {
                count++;
            }
        }
        return count;
    }

    public String findLongestWord(String path) throws IOException {
        String longest = "";
        for (String w : getWords(path)) {
            if (w.length() > longest.length()) {
                longest = w;
            }
        }
        return longest;
    }

    public int countCharacter(String path, char c) throws IOException {
        String text = readFile(path);
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == c) {
                count++;
            }
        }
        return count;
    }

    public String findLongestLine(String path) throws IOException {
        String longest = "";
        try (BufferedReader reader = new BufferedReader(new FileReader(path, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.length() > longest.length()) {
                    longest = line;
                }
            }
        }
        return longest;
    }

    // Bonus 1
    public int countSentences(String path) throws IOException {
        String text = readFile(path);
        int count = 0;
        boolean previousWasEnd = false;
        for (int i = 0; i < text.length(); i++) {
            boolean isEnd = ".!?".indexOf(text.charAt(i)) != -1;
            if (isEnd && !previousWasEnd) {
                count++;
            }
            previousWasEnd = isEnd;
        }
        return count;
    }

    // Bonus 2
    public String replaceWord(String path, String oldWord, String newWord) throws IOException {
        String regex = "(?iu)(?<![\\p{L}\\p{N}])" + Pattern.quote(oldWord) + "(?![\\p{L}\\p{N}])";
        return readFile(path).replaceAll(regex, Matcher.quoteReplacement(newWord));
    }

    // Bonus 3
    public void writeAnalysisToFile(String path, String outputPath) throws IOException {
        String report = "File Analysis Report\n\n"
                + "Total words: " + countWords(path) + "\n"
                + "Total characters: " + countCharacters(path) + "\n"
                + "Total lines: " + countLines(path) + "\n"
                + "Longest word: " + findLongestWord(path) + "\n"
                + "Longest line: " + findLongestLine(path) + "\n";
        try (FileWriter writer = new FileWriter(outputPath, StandardCharsets.UTF_8)) {
            writer.write(report);
        }
    }
}

