import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Objects;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final String FOLDER_NAME = "notes_storage";


    public static void main(String[] args) {
        // Create notes directory if not exists
        File folder = new File(FOLDER_NAME);
        if (!folder.exists()) {
            folder.mkdir();
        }
        while (true) { // Infinite loop
            printDetails();
            String choice = sc.nextLine(); // Consume newline

            switch (choice) {
                case "1":
                    createNote();
                    break;
                case "2":
                    viewNotes();
                    break;
                case "3":
                    updateNote();
                    break;
                case "4":
                    deleteNote();
                    break;
                case "5":
                    resetNotes();
                    break;
                case "0":
                    System.out.println("Exit.Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Create new file
    public static void createNote() {
        try {
            System.out.print("Enter note content: ");
            String content = sc.nextLine();
            if (content.isBlank()) {
                System.out.println("Note cannot be empty!");
                return;
            }
            int id = Objects.requireNonNull(new File(FOLDER_NAME).listFiles()).length + 1;

            FileWriter fw = new FileWriter(FOLDER_NAME + "/note-" + id + ".txt");
            fw.write(content);
            fw.close();

            System.out.println("Note saved successfully!");
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }

    // read file

    public static void viewNotes() {
        File folder = new File(FOLDER_NAME);
        File[] files = folder.listFiles();

        assert files != null;
        if (files.length == 0) {
            System.out.println("No notes found.");
            return;
        }
        System.out.println("\n--- All Notes ---");
        for (File file : files) {
            try {
                System.out.println("\n" + file.getName());
                Scanner reader = new Scanner(file);
                while (reader.hasNextLine()) {
                    System.out.println(reader.nextLine());
                }
                reader.close();
            } catch (IOException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    // Update file
    public static void updateNote() {
        viewNotes();
        System.out.print("Enter note file name to update (e.g. note-1.txt): ");
        String fileName = sc.nextLine();
        File file = new File(FOLDER_NAME + "/" + fileName);
        if (!file.exists()) {
            System.out.println("Note not found!");
            return;
        }
        System.out.println("1. Replace");
        System.out.println("2. Append");
        System.out.print("Choose option: ");
        String option = sc.nextLine();

        if (option.equals("1")) {
            System.out.print("Enter replace new content: ");
        } else {
            System.out.print("Enter append new content: ");
        }

        String content = sc.nextLine();
        if (option.equals("2")) {
            try {
                FileWriter fw = new FileWriter(file, true);
                fw.write("\n" + content);
                fw.close();

                System.out.println("Note append successfully!");
            } catch (IOException ex) {
                System.out.println(ex.getMessage());
            }
        } else {
            try {
                FileWriter fw = new FileWriter(file, false);
                fw.write(content);
                fw.close();
                System.out.println("Note updated successfully!");
            } catch (IOException ex) {
                System.out.println(ex.getMessage());
            }
        }

    }

    // Delete File
    public static void deleteNote() {
        viewNotes();
        System.out.print("Enter note file name to delete (e.g. note-1.txt): ");
        String fileName = sc.nextLine();
        File file = new File(FOLDER_NAME + "/" + fileName);
        if (file.delete()) {
            System.out.println("Note deleted.");
        } else {
            System.out.println("Note not found!");
        }
    }

    // Delete all files
    static void resetNotes() {
        File folder = new File(FOLDER_NAME);
        File[] files = folder.listFiles();

        assert files != null;
        for (File file : files) {
            boolean del;
            del = file.delete();
        }
        System.out.println("All notes deleted!");
    }

    public static void printDetails() {
        System.out.println("\n===== Note Taking Application =====");
        System.out.println("1. Create New Note");
        System.out.println("2. View All Notes");
        System.out.println("3. Update Note");
        System.out.println("4. Delete Note");
        System.out.println("5. Reset (Delete All Notes)");
        System.out.println("0. Exit");
        System.out.print("Choose option: ");
    }

}