import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        // File name
        String filename = "joyce1922_ulysses.text";

        // HashMap to store signatures and their corresponding words
        HashMap<String, ArrayList<String>> anagramDict = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = br.readLine()) != null) {
                // Split line into words
                String[] words = line.split("\\s+");

                 for (String word : words) {
                    // Clean the word: remove punctuation except apostrophes, lowercase it
                    word = word.replaceAll("[.,;:_!\\-–]", "").toLowerCase();

                    if (word.isEmpty()) continue;

                    // Generate signature: sort the characters
                    char[] chars = word.toCharArray();
                    Arrays.sort(chars);
                    String key = new String(chars);  
                    // Add word to HashMap

                    if (!anagramDict.containsKey(key)) {
                        anagramDict.put(key, new ArrayList<>());
                    }
                    anagramDict.get(key).add(word);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
                // Print all anagram lists (only lists with 2 or more words)
        System.out.println("Anagram dictionary:");
        for (String key : anagramDict.keySet()) {
            ArrayList<String> list = anagramDict.get(key);
            if (list.size() > 1) {
                System.out.println(key + " : " + list);
            }
        }
        // Optionally, you could write to the LATEX file here
        try (PrintWriter writer = new PrintWriter("theAnagrams.tex")) {
            writer.println("\\documentclass{article}");
            writer.println("\\begin{document}");
            writer.println("\\section*{Anagram Dictionary}");
            for (String key : anagramDict.keySet()) {
                ArrayList<String> list = anagramDict.get(key);
                if (list.size() > 1) {
                    writer.println("\\textbf{" + key + "}: " + list + "\\\\");
                }
            }
            writer.println("\\end{document}");
        } catch (IOException e) {
            System.err.println("Error writing LATEX file: " + e.getMessage());
        }
    }
}
            