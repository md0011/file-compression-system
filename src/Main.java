import java.util.Scanner;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        FileCompressor compressor = new FileCompressor();
        FileDecompressor decompressor = new FileDecompressor();

        boolean running = true;

        // Main application loop
        while (running) {

            System.out.println("\n================================");
            System.out.println("      FILE COMPRESSION SYSTEM");
            System.out.println("================================");

            System.out.println("1. Compress File");
            System.out.println("2. Decompress File");
            System.out.println("3. Exit");

            System.out.print("\nEnter your choice: ");

            String choice = scanner.nextLine().trim();

            try {

                switch (choice) {

                    case "1":

                        // Get original file path from user
                        System.out.print("Enter input file path: ");
                        String inputFile = scanner.nextLine().trim();

                        // Get compressed output path
                        System.out.print("Enter output file path: ");
                        String compressedFile = scanner.nextLine().trim();

                        compressor.compress(inputFile, compressedFile);

                        break;

                    case "2":

                        // Get compressed file path
                        System.out.print("Enter compressed file path: ");
                        String compressedInput = scanner.nextLine().trim();

                        // Get restored output path
                        System.out.print("Enter output file path: ");
                        String restoredFile = scanner.nextLine().trim();

                        decompressor.decompress(
                            compressedInput,
                            restoredFile
                        );

                        break;

                    case "3":

                        running = false;

                        System.out.println("\nThank you for using File Compression System!");
                        System.out.println();

                        break;

                    default:

                        System.out.println("\nInvalid choice! Please select 1, 2 or 3.");

                }

            } catch (IOException e) {

                // Handle file-related errors without terminating the application.
                System.out.println("\nError: " + e.getMessage());

            }
        }

        scanner.close();
    }
}
