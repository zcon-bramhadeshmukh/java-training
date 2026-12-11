import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileHandling {
    public static void main(String[] args) {

        File file = new File("data.txt");

        //create file
        try {
            if (file.createNewFile()) {
                System.out.println("Created file: " + file.getName());
            } else {
                System.out.println("File already exists.");
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        //write to the file, overwrite the data
        try (FileWriter writer = new FileWriter("data.txt")) {
            writer.write("This is Bramha Deshmukh\n");
            writer.write("Software Developer\n");
            System.out.println("Write completed");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        //read from the file
        try (Scanner reader = new Scanner(file)) {
            System.out.println("\nFile data:");
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        }

        //append to the file, adds to existing data
        try (FileWriter writer = new FileWriter("data.txt", true)) {
            writer.write("appended data\n");
            System.out.println("Append completed");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        //read from the file
        try (Scanner reader = new Scanner(file)) {
            System.out.println("\nAppended file data:");
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        }

        //delete file
        if (file.delete()) {
            System.out.println("\nFile deleted");
        } else {
            System.out.println("\nFailed to delete file.");
        }

        //try-with-resources- opening FileWriter or Scanner inside try (...)
        //automatically closes the stream when the block finishes, preventing resource leaks.
    }
}

/*
Created file: data.txt
Write completed

File data:
This is Bramha Deshmukh
Software Developer
Append completed

Appended file data:
This is Bramha Deshmukh
Software Developer
appended data

File deleted
 */