package com.nursery.util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileIOHandler {
    public static void saveLines(String filename, List<String> lines, boolean append) {
        try (PrintWriter out = new PrintWriter(new FileWriter(filename, append))) {
            for (String line : lines) {
                out.println(line);
            }
        } catch (IOException e) {
            System.err.println("Error saving to " + filename + ": " + e.getMessage());
        }
    }

    public static List<String> readLines(String filename) {
        List<String> lines = new ArrayList<>();
        File file = new File(filename);
        if (!file.exists())
            return lines;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading from " + filename + ": " + e.getMessage());
        }
        return lines;
    }
}
