import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        int choice = 0;
        String[] menuOptions = {
            "1 - Add Book",
            "2 - Display Book",
            "3 - Search Book",
            "4 - Exit"
        };

        int menuWidth = "Menu".length();
        for (String option : menuOptions) {
            if (option.length() > menuWidth) {
                menuWidth = option.length();
            }
        }
        String menuBorder = "-".repeat(menuWidth);

        do {
            System.out.println("\nMenu");
            System.out.println(menuBorder);
            for (String option : menuOptions) {
                System.out.println(option);
            }
            System.out.println(menuBorder);
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid input. Please enter a number (1-4): ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    String title = getValidTextInput(sc, "Enter title: ");
                    String author = getValidTextInput(sc, "Enter author: ");
                    int year = getValidYearInput(sc, "Enter year: ");
                    library.addBook(new Book(title, author, year));
                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    System.out.print("Enter a book to search: ");
                    String searchTitle = sc.nextLine();
                    library.searchBook(searchTitle);
                    break;

                case 4:
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1-4.");
            }

        } while (choice != 4);

        sc.close();
    }

    public static String getValidTextInput(Scanner sc, String prompt) {
        String input = "";

        while (true) {
            System.out.print(prompt);
            input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Input cannot be empty. Please try again.");
            } else if (input.matches(".*\\d.*")) {
                System.out.println("Invalid input. Numbers are not allowed here.");
            } else {
                break;
            }
        }
        return input;
    }

    public static int getValidYearInput(Scanner sc, String prompt) {
        String input;
        int year = 0;
        boolean isValid = true;

        while (isValid) {
            System.out.print(prompt);
            input = sc.nextLine().trim();

            if (!input.matches("\\d+")) {
                System.out.println("Invalid input. Year must be a whole number (no letters or decimals).");
                continue;
            }

            year = Integer.parseInt(input);

            if (year < 1450 || year > 2026) {
                System.out.println("Invalid input. Year must be between 1450 and 2026.");
                continue;
            }

            break;
        }

        return year;
    }
}
