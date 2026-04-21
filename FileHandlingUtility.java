import java.io.*;
import java.util.*;

public class FileHandlingUtility {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fileName = "example.txt";
        int choice;

        while (true) {
            System.out.println("\n==== File Handling Utility ====");
            System.out.println("1. Write to file");
            System.out.println("2. Read from file");
            System.out.println("3. Modify file");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    writeFile(fileName, sc);
                    break;
                case 2:
                    readFile(fileName);
                    break;
                case 3:
                    modifyFile(fileName, sc);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    public static void writeFile(String fileName, Scanner sc) {
        try (FileWriter fw = new FileWriter(fileName)) {
            System.out.println("Enter text to write:");
            String text = sc.nextLine();
            fw.write(text);
            System.out.println("File written successfully!");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    public static void readFile(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            System.out.println("File not found!");
            return;
        }
        try (Scanner reader = new Scanner(file)) {
            System.out.println("\n--- File Content ---");
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public static void modifyFile(String fileName, Scanner sc) {
        try (FileWriter fw = new FileWriter(fileName, true)) {
            System.out.println("Enter text to append:");
            String text = sc.nextLine();
            fw.write("\n" + text);
            System.out.println("File modified successfully!");
        } catch (IOException e) {
            System.out.println("Error modifying file: " + e.getMessage());
        }
    }
}
