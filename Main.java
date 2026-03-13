import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/*
Main Class
Contains all menu functionality for TCG Card Database program.
On start, program loads cards from data file, "ExampleCards.txt", which contains example cards used for testing.
Main Menu:
User Input - Name, Game, Rarity, Condition, Market Price, Release Date, Quantity

View Binder:
Functions - View, Search, Sort, Filter, Update, Delete

Import .txt File:
User can import .txt files. Format should be as follows:
ID|Card Name|Card Game|Rarity|Condition|Price|ReleaseDate|Quantity
 */

public class Main {
    private static final String DATA_FILE = "ExampleImport.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CardManager manager = new CardManager();

        if (manager.loadFromFile(DATA_FILE)) {
            System.out.println("Card data loaded successfully.");
        } else {
            System.out.println("Could not load card data. Starting with an empty collection.");
        }

        boolean running = true;

        while (running) {
            /*Main Menu
            Allows user to add cards, view collection, and import files.
            Case 2: Main Menu -> View Binder
            Import File pulls .txt document from local files. It is formatted like so:
            ID|Card Name|Card Game|Rarity|Condition|Price|Quantity

             */
            printMenu(manager);
            int choice = getIntInput(scanner, "Enter your choice: ");

            switch (choice) {

                case 1:
                    //1) Add Card
                    addCard(scanner, manager);
                    break;

                case 2:
                    //2) View Your Binder
                    binderMenu(scanner, manager);
                    break;

                case 3:
                    //3) Import from .txt File
                    importFile(scanner, manager);
                    break;

                case 4:
                    //4) Save and Exit
                    if (manager.saveToFile(DATA_FILE)) {
                        System.out.println("Data saved successfully. Exiting program.");
                    } else {
                        System.out.println("Data could not be saved, but the program will now exit.");
                    }
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please choose a number from the menu.");
            }

            System.out.println();
        }

        scanner.close();
    }

    public static void printMenu(CardManager manager) {
        double totalValue = manager.calculateCollectionValue();

        System.out.println("TCG Card Storage Database");

        System.out.println("Main Menu");
        System.out.println("-----------------------------------------");
        System.out.println("Enter a number to select an item.");
        System.out.println("1) Add a Card");
        System.out.println("2) View Your Binder");
        System.out.println("3) Import .txt File");
        System.out.println("4) Save and Exit");
        System.out.println("-----------------------------------------");
    }

    public static void binderMenu(Scanner scanner, CardManager manager) {
        boolean inBinder = true;
        /*View Binder
        Main Menu -> View Binder
        User can view all cards in current list, as well as
        search/sort/filter, and update specific cards.
        Case 2: View Binder -> Search/Sort/Filter
        Case 5: View Binder -> Main Menu
         */

        while (inBinder) {

            System.out.println("View Binder");
            System.out.println("-----------------------------------------");
            System.out.println("1) View All Cards");
            System.out.println("2) Search/Sort/Filter");
            System.out.println("3) Update Values");
            System.out.println("4) Delete a Card");
            System.out.println("5) Return to Main Menu");
            System.out.println("-----------------------------------------");

            int choice = getIntInput(scanner, "Enter your choice: ");

            switch (choice) {
                case 1:
                    viewAllCards(manager.viewAllCards());
                    break;
                case 2:
                    searchMenu(scanner, manager);
                    break;
                case 3:
                    updateCard(scanner, manager);
                    break;
                case 4:
                    deleteCard(scanner, manager);
                    break;
                case 5:
                    inBinder = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

            System.out.println();
        }
    }
/*Search Menu:
Main Menu -> View Binder -> Search/Sort/Filter

Allows user to sort and/or filter List, as well as search for specific cards
Searches By - By name
Sorts By - Name, Price, Condition, Quantity
Filters By - Game, Rarity

Selecting option 8 returns to the to "View Binder"

 */
    public static void searchMenu(Scanner scanner, CardManager manager) {
        boolean inSearchMenu = true;

        while (inSearchMenu) {
            System.out.println("Search/Sort/Filter Menu");
            System.out.println("-----------------------------------------");
            System.out.println("1) Search Card By Name");
            System.out.println("2) Sort by Name");
            System.out.println("3) Sort by Price");
            System.out.println("4) Sort by Condition");
            System.out.println("5) Sort by Quantity");
            System.out.println("6) Sort by Release Date");
            System.out.println("7) Filter Cards By Game");
            System.out.println("8) Filter Cards By Rarity");
            System.out.println("9) Filter Cards By Condition");
            System.out.println("10) Return to Binder");
            System.out.println("-----------------------------------------");

            int choice = getIntInput(scanner, "Select an option: ");

            switch (choice) {
                case 1:
                    // Search by Name
                    searchByName(scanner, manager);
                    break;

                case 2:
                    // Sort by Name
                    sortByName(manager);
                    break;

                case 3:
                    // Sort by Price
                    sortByPrice(manager);
                    break;

                case 4:
                    // Sort by Condition
                    sortByCondition(manager);
                    break;

                case 5:
                    // Sort by Quantity
                    sortByQuantity(manager);
                    break;
                case 6:
                    //Sort by release date
                    sortByReleaseDate(manager);
                    break;

                case 7:
                    // Filter by Game
                    filterByGame(scanner, manager);
                    break;

                case 8:
                    // Filter by Rarity
                    filterByRarity(scanner, manager);
                    break;
                case 9:
                    //Filter by Condition
                    filterByCondition(scanner, manager);
                    break;

                case 10:
                    // Return to previous menu
                    inSearchMenu = false;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

            System.out.println();
        }
    }

    public static void sortByCondition(CardManager manager) {
        System.out.println("Sort by Condition:");
        List<Card> sorted = manager.sortByCondition();

        if (sorted.isEmpty()) {
            System.out.println("No cards available to sort.");
            return;
        }

        for (Card card : sorted) {
            System.out.println(card);
        }
    }

    public static void sortByQuantity(CardManager manager) {
        System.out.println("Sort by Quantity:");
        List<Card> sorted = manager.sortByQuantity();

        if (sorted.isEmpty()) {
            System.out.println("No cards available to sort.");
            return;
        }

        for (Card card : sorted) {
            System.out.println(card);
        }
    }

    public static void sortByReleaseDate(CardManager manager) {
        System.out.println("Sort by Release Date:");
        List<Card> sorted = manager.sortByReleaseDate();
        if (sorted.isEmpty()) {
            System.out.println("No cards available to sort.");
        }

        for (Card card : sorted) {
            System.out.println(card);
        }
    }

    public static void addCard(Scanner scanner, CardManager manager) {
        System.out.println("Add Card");

        String name = getStringInput(scanner, "Name: ");
        String game = getStringInput(scanner, "Game: ");
        String rarity = getStringInput(scanner, "Rarity: ");
        String condition = getStringInput(scanner, "Condition(Bad, Good, Excellent): ");
        double price = getDoubleInput(scanner, "Market Price: ");
        int releaseDate = getIntInput(scanner, "Release Date(DDMMYYY): ");
        int quantity = getIntInput(scanner, "Quantity: ");

        Card card = new Card();
        //Error Handling
        if (!card.setCardName(name)) {
            System.out.println("Error: Card name cannot be blank.");
            return;
        }
        if (!card.setCardGame(game)) {
            System.out.println("Error: Card game cannot be blank.");
            return;
        }
        if (!card.setCardRarity(rarity)) {
            System.out.println("Error: Card rarity cannot be blank.");
            return;
        }
        if (!card.setCardCondition(condition)) {
            System.out.println("Error: Condition must be Good, Bad, or Excellent.");
            return;
        }
        if (!card.setMarketPrice(price)) {
            System.out.println("Error: Price must be zero or greater.");
            return;
        }
        if (!card.setQuantity(quantity)) {
            System.out.println("Error: Quantity must be greater than zero.");
            return;
        }

        if (!card.setReleaseDate(releaseDate)) {
            System.out.println("Error: Release date must be valid(DDMMYYYY)");
        }

        if (manager.addCard(card)) {
            System.out.println("Card added successfully.");
            System.out.println("Assigned Card ID: " + card.getCardID());
        } else {
            System.out.println("Error: Card could not be added.");
        }
    }

    public static void viewAllCards(List<Card> cards) {
        System.out.println("View Collection");

        if (cards.isEmpty()) {
            System.out.println("No cards found in the collection.");
            return;
        }

        for (Card card : cards) {
            System.out.println(card);
        }
    }

    public static void searchByName(Scanner scanner, CardManager manager) {
        System.out.println("Search by name");
        String name = getStringInput(scanner, "Enter card name (similar results accepted): ");

        List<Card> results = manager.searchSimilarName(name);

        if (results.isEmpty()) {
            System.out.println("No cards matched your search.");
            return;
        }

        for (Card card : results) {
            System.out.println(card);
        }
    }

    public static void updateCard(Scanner scanner, CardManager manager) {
        System.out.println("Update By ID");
        int id = getIntInput(scanner, "Enter the card ID to update: ");

        Card existing = manager.findCardById(id);
        if (existing == null) {
            System.out.println("Error: ID does not exist.");
            return;
        }
        //Update Menu
        System.out.println("Update Card Menu");
        String name = getStringInput(scanner, "Enter Name: ");
        String game = getStringInput(scanner, "Enter Game ");
        String rarity = getStringInput(scanner, "Enter Rarity: ");
        String condition = getStringInput(scanner, "Enter condition (Good, Bad, Excellent): ");
        double price = getDoubleInput(scanner, "Enter market price: ");
        int releaseDate = getIntInput(scanner, "Enter release date(DD/MM/YYYY): ");
        int quantity = getIntInput(scanner, "Enter quantity: ");

        if (manager.updateCard(id, name, game, rarity, condition, price, releaseDate, quantity)) {
            System.out.println("Update Successful");
        } else {
            System.out.println("Error: Update failed.");
        }
    }

    public static void deleteCard(Scanner scanner, CardManager manager) {
        System.out.println("Delete Card");
        int id = getIntInput(scanner, "Enter the card ID to delete: ");

        if (manager.deleteCard(id)) {
            System.out.println("Card deleted successfully.");
        } else {
            System.out.println("Error: ID does not exist.");
        }
    }

    public static void updatePrice(Scanner scanner, CardManager manager) {
        System.out.println("Update Card Price");
        int id = getIntInput(scanner, "Enter the card ID: ");
        double newPrice = getDoubleInput(scanner, "Enter the new price: ");

        if (manager.updatePrice(id, newPrice)) {
            System.out.println("Price updated successfully.");
        } else {
            System.out.println("Error: Update failed. ID may not exist or price is invalid.");
        }
    }

    public static void updateCondition(Scanner scanner, CardManager manager) {
        System.out.println("Update Card Condition");
        int id = getIntInput(scanner, "Enter the card ID: ");
        String newCondition = getStringInput(scanner, "Enter the new condition (Good, Bad, Excellent): ");

        if (manager.updateCondition(id, newCondition)) {
            System.out.println("Condition updated successfully.");
        } else {
            System.out.println("Error: Update failed. ID may not exist or condition is invalid.");
        }
    }

    public static void sortByName(CardManager manager) {
        System.out.println("Sort by Name");
        List<Card> sorted = manager.sortByName();

        if (sorted.isEmpty()) {
            System.out.println("No cards available to sort.");
            return;
        }

        for (Card card : sorted) {
            System.out.println(card);
        }
    }

    public static void sortByPrice(CardManager manager) {
        System.out.println("Sort by Price");
        List<Card> sorted = manager.sortByPrice();

        if (sorted.isEmpty()) {
            System.out.println("No cards available to sort.");
            return;
        }

        for (Card card : sorted) {
            System.out.println(card);
        }
    }
/* Filter Section. Filter by Game, Rarity, Condition
 */
    public static void filterByGame(Scanner scanner, CardManager manager) {
        System.out.println("Filter by game");
        String game = getStringInput(scanner, "Enter the game name: ");
        List<Card> results = manager.filterByGame(game);

        if (results.isEmpty()) {
            System.out.println("No cards found for that game.");
            return;
        }

        for (Card card : results) {
            System.out.println(card);
        }
    }

    public static void filterByRarity(Scanner scanner, CardManager manager) {
        System.out.println("Filter by rarity");
        String rarity = getStringInput(scanner, "Enter the rarity: ");
        List<Card> results = manager.filterByRarity(rarity);

        if (results.isEmpty()) {
            System.out.println("No cards found for that rarity.");
            return;
        }

        for (Card card : results) {
            System.out.println(card);
        }
    }

    public static void filterByCondition(Scanner scanner, CardManager manager) {
        System.out.println("Filter by condition");
        String condition = getStringInput(scanner, "Enter condition (Bad, Good, Excellent): ");

        List<Card> results = manager.filterByCondition(condition);

        if (results.isEmpty()) {
            System.out.println("No cards found with that condition.");
            return;
        }

        for (Card card : results) {
            System.out.println(card);
        }
    }

    public static void showCollectionValue(CardManager manager) {
        System.out.println("Total Collection Value");
        System.out.printf("Total Collection Value: $%.2f%n", manager.calculateCollectionValue());
    }

    public static int getIntInput(Scanner scanner, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.nextLine();
            }
        }
    }

    public static double getDoubleInput(Scanner scanner, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid decimal number.");
                scanner.nextLine();
            }
        }
    }

    public static String getStringInput(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public static void importFile(Scanner scanner, CardManager manager) {
        System.out.println("Import Card Data");
        String filename = getStringInput(scanner, "Enter the .txt file name: ");

        if (!filename.endsWith(".txt")) {
            filename += ".txt";
        }

        java.io.File file = new java.io.File(filename);
        System.out.println("Looking for file at: " + file.getAbsolutePath());

        if (manager.importFromFile(filename)) {
            System.out.println("File imported successfully.");
        } else {
            System.out.println("Error importing file.");
        }
    }
}