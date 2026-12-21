package homework;

import java.io.IOException;

public class FileAnalyzerMain {

    public static void main(String[] args) {
        FileAnalyzer analyzer = new FileAnalyzer();
        String[] paths = {"sample.txt", "empty.txt", "not_existing_file.txt"};

        for (String path : paths) {
            System.out.println("\n--- " + path + " ---");
            try {
                System.out.println(analyzer.readFile(path));
                System.out.println("Total words: " + analyzer.countWords(path));
                System.out.println("Total characters: " + analyzer.countCharacters(path));
                System.out.println("Total lines: " + analyzer.countLines(path));
                System.out.println("Word 'java' occurrences: " + analyzer.countWordOccurrences(path, "java"));
                System.out.println("Longest word: " + analyzer.findLongestWord(path));
                System.out.println("Character 'a' count: " + analyzer.countCharacter(path, 'a'));
                System.out.println("Longest line: " + analyzer.findLongestLine(path));
                System.out.println("Sentences: " + analyzer.countSentences(path));
                System.out.println(analyzer.replaceWord(path, "Java", "Python"));
                analyzer.writeAnalysisToFile(path, "report_" + path);
            } catch (IOException e) {
                System.out.println("Error: chhajoghvec kardal fayly: " + e.getMessage());
            }
        }
    }
}
