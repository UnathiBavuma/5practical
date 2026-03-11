import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        // File name
        String filename = "ulysses.text";

        // HashMap to store signatures and their corresponding words
        HashMap<String, ArrayList<String>> anagramDict = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;

            while ((line = br.readLine()) != null) {
                // Split line into words
                String[] words = line.split("\\s+");
     

