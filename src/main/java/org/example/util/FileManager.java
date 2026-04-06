package org.example.util;

import org.example.model.Task;

import java.io.*;
import java.util.List;

public class FileManager {




    public void save(List<Task> tasks) {





        try (BufferedWriter writer = new BufferedWriter(new FileWriter("tasks.txt"))) {


            for (Task t : tasks) {
                writer.write(t.getDetails());
                writer.newLine();
            }



            System.out.println("Saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving file.");
        }




    }
}
