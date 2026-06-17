package main.service;

import main.model.TimeCapsule; // THE MAP TO FIND TIMECAPSULE
import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class FileHandler {
    // Points to a folder named "data" outside the src folder
    private static final String FILE_PATH = "data/capsules.txt";

    public void saveData(ArrayList<TimeCapsule> capsules) {
        File file = new File(FILE_PATH);

        // THIS PREVENTS CRASHES ON THE VERY FIRST RUN
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (TimeCapsule tc : capsules) {
                writer.write(tc.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    public ArrayList<TimeCapsule> loadData() {
        ArrayList<TimeCapsule> loadedList = new ArrayList<>();
        File file = new File(FILE_PATH);

        // If the file doesn't exist yet, just return an empty list
        if (!file.exists()) return loadedList;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Split by the pipe character |
                String[] parts = line.split("\\|");
                if (parts.length == 5) {
                    int id = Integer.parseInt(parts[0]);
                    String creator = parts[1];
                    String msg = parts[2];
                    LocalDateTime dateTime = LocalDateTime.parse(parts[3]);
                    String category = parts[4];

                    loadedList.add(new TimeCapsule(id, creator, msg, dateTime, category));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
        return loadedList;
    }
}