import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class BookstoreApp {

    public static void main(String[] args) {
        ArrayList<Book> books = new ArrayList<>();

        // Load books from file
        try {
            File file = new File("books.txt");
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] data = line.split(",");

                String title = data[0];
                String author = data[1];
                String publisher = data[2];
                int yop = Integer.parseInt(data[3]);
                double price = Double.parseDouble(data[4]);

                books.add(new Book(title, author, publisher, yop, price));
            }

            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Books file not found.");
            return;
        }

        // Display books
        System.out.println("Available Books:");
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }

        // Sales interaction
        Scanner input = new Scanner(System.in);
        double total = 0.0;

        while (true) {
            System.out.print("\nEnter book number to buy (0 to checkout): ");
            int choice = input.nextInt();

            if (choice == 0) {
                break;
            }

            if (choice > 0 && choice <= books.size()) {
                total += books.get(choice - 1).getPrice();
                System.out.println("Added to cart.");
            } else {
                System.out.println("Invalid choice.");
            }
        }

        System.out.println("\nTotal amount due: $" + total);
        input.close();
    }
}
