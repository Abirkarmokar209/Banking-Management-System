/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Abir Karmokar
 */
public class FileHandler {

    // ─── Read all lines from a file ───────────────────────────────────────────
    public static List<String> readLines(String filePath) {
        List<String> lines = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists()) return lines;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lines.add(line.trim());
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + filePath + " -> " + e.getMessage());
        }
        return lines;
    }

    // ─── Write all lines to a file (overwrites) ───────────────────────────────
    public static void writeLines(String filePath, List<String> lines) {
        ensureParentDirs(filePath);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, false))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error writing file: " + filePath + " -> " + e.getMessage());
        }
    }

    // ─── Append a single line to a file ──────────────────────────────────────
    public static void appendLine(String filePath, String line) {
        ensureParentDirs(filePath);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            writer.write(line);
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Error appending to file: " + filePath + " -> " + e.getMessage());
        }
    }

    // ─── Check if a file exists ───────────────────────────────────────────────
    public static boolean fileExists(String filePath) {
        return new File(filePath).exists();
    }

    // ─── Create parent directories if they don't exist ───────────────────────
    private static void ensureParentDirs(String filePath) {
        File file = new File(filePath);
        if (file.getParentFile() != null) {
            file.getParentFile().mkdirs();
        }
    }
}

