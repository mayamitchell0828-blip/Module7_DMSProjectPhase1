import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
/*
Card Manager.java

Handles data management components.

Stores collection in ArrayList<Card>
Methods - Add, Remove, Search, Update, Sort, Filter
Attributes - Name, Price, Condition, Quantity, Release Date
Cards have unique ID


 */

public class CardManager {
    private ArrayList<Card> cards;
    private int nextCardID = 1;

    public CardManager() {
        cards = new ArrayList<>();
    }

    private int generateCardID() {
        return nextCardID++;
    }

    public boolean addCard(Card card) {
        if (card == null) {
            return false;
        }

        card.setCardID(generateCardID());
        return cards.add(card);
    }

    public List<Card> viewAllCards() {
        return new ArrayList<>(cards);
    }

    public List<Card> searchSimilarName(String searchName) {
        ArrayList<Card> results = new ArrayList<>();

        if (searchName == null || searchName.trim().isEmpty()) {
            return results;
        }

        String search = searchName.toLowerCase().trim();

        for (Card card : cards) {
            if (card.getCardName().toLowerCase().contains(search)) {
                results.add(card);
            }
        }

        return results;
    }

    public Card findCardById(int cardID) {
        for (Card card : cards) {
            if (card.getCardID() == cardID) {
                return card;
            }
        }
        return null;
    }

    public List<Card> searchByName(String keyword) {
        ArrayList<Card> results = new ArrayList<>();

        if (keyword == null || keyword.trim().isEmpty()) {
            return results;
        }

        String search = keyword.toLowerCase().trim();

        for (Card card : cards) {
            if (card.getCardName().toLowerCase().contains(search)) {
                results.add(card);
            }
        }

        return results;
    }

    public List<Card> filterByGame(String game) {
        ArrayList<Card> results = new ArrayList<>();

        if (game == null || game.trim().isEmpty()) {
            return results;
        }

        String search = game.toLowerCase().trim();

        for (Card card : cards) {
            if (card.getCardGame().toLowerCase().equals(search)) {
                results.add(card);
            }
        }

        return results;
    }

    public List<Card> filterByRarity(String rarity) {
        ArrayList<Card> results = new ArrayList<>();

        if (rarity == null || rarity.trim().isEmpty()) {
            return results;
        }

        String search = rarity.toLowerCase().trim();

        for (Card card : cards) {
            if (card.getCardRarity().toLowerCase().equals(search)) {
                results.add(card);
            }
        }

        return results;
    }

    public List<Card> filterByCondition(String condition) {
        ArrayList<Card> results = new ArrayList<>();

        if (condition == null || condition.trim().isEmpty()) {
            return results;
        }

        String search = condition.trim().toUpperCase();

        for (Card card : cards) {
            if (card.getCardCondition().equalsIgnoreCase(search)) {
                results.add(card);
            }
        }

        return results;
    }

    public boolean updateCard(int id, String newName, String newGame, String newRarity,
                              String newCondition, double newPrice, int releaseDate, int newQuantity) {
        Card card = findCardById(id);
        if (card == null) {
            return false;
        }

        if (!card.setCardName(newName)) return false;
        if (!card.setCardGame(newGame)) return false;
        if (!card.setCardRarity(newRarity)) return false;
        if (!card.setCardCondition(newCondition)) return false;
        if (!card.setMarketPrice(newPrice)) return false;
        if (!card.setReleaseDate(releaseDate)) return false;
        if (!card.setQuantity(newQuantity)) return false;

        return true;
    }

    public boolean updatePrice(int id, double newPrice) {
        Card card = findCardById(id);
        if (card == null) {
            return false;
        }
        return card.setMarketPrice(newPrice);
    }

    public boolean updateCondition(int id, String newCondition) {
        Card card = findCardById(id);
        if (card == null) {
            return false;
        }

        if (newCondition == null) {
            return false;
        }

        String condition = newCondition.trim().toLowerCase();

        if (!condition.equals("good") &&
                !condition.equals("bad") &&
                !condition.equals("excellent")) {
            return false;
        }

        return card.setCardCondition(condition.substring(0,1).toUpperCase() + condition.substring(1));
    }

    public boolean updatePriceAndCondition(int id, Double newPrice, String newCondition) {
        Card card = findCardById(id);

        if (card == null) {
            return false;
        }

        if (newPrice != null) {
            if (!card.setMarketPrice(newPrice)) {
                return false;
            }
        }

        if (newCondition != null && !newCondition.trim().isEmpty()) {
            if (!card.setCardCondition(newCondition.trim())) {
                return false;
            }
        }

        return true;
    }

    public boolean deleteCard(int id) {
        Card card = findCardById(id);
        if (card == null) {
            return false;
        }
        return cards.remove(card);
    }

    public List<Card> sortByName() {
        ArrayList<Card> sorted = new ArrayList<>(cards);
        sorted.sort(Comparator.comparing(Card::getCardName, String.CASE_INSENSITIVE_ORDER));
        return sorted;
    }

    public List<Card> sortByPrice() {
        ArrayList<Card> sorted = new ArrayList<>(cards);
        sorted.sort(Comparator.comparingDouble(Card::getMarketPrice));
        return sorted;
    }
public List<Card> sortByReleaseDate() {
        ArrayList<Card> sorted = new ArrayList<>(cards);
        sorted.sort(Comparator.comparingDouble(Card::getReleaseDate));
        return sorted;
}

    /*public List<Card> sortByCondition(){
        ArrayList<Card> sorted = new ArrayList<>(cards);
        sorted.sort(Comparator.comparing(Card::getCardCondition));
        return sorted;
    }*/


    private int getConditionRank(String condition) {

        if (condition == null) {
            return 999;
        }

        switch (condition.toLowerCase()) {
            case "bad":
                return 1;

            case "good":
                return 2;

            case "excellent":
                return 3;

            default:
                return 999;
        }
    }

    public  List<Card> sortByCondition() {
        ArrayList<Card> sorted = new ArrayList<>(cards);

        sorted.sort((c1, c2) -> {
            return getConditionRank(c1.getCardCondition()) -
                    getConditionRank(c2.getCardCondition());
        });

        return sorted;
    }

    public List<Card> sortByQuantity() {
        ArrayList<Card> sorted = new ArrayList<>(cards);

        sorted.sort(Comparator.comparingInt(Card::getQuantity));

        return sorted;
    }

    public double calculateCollectionValue() {
        double total = 0;
        for (Card card : cards) {
            total += card.getTotalValue();
        }
        return total;
    }

    public boolean saveToFile(String fileName) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (Card card : cards) {
                writer.println(card.toFileString());
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public boolean loadFromFile(String filename) {
        File file = new File(filename);

        if (!file.exists()) {
            return true;
        }

        cards.clear();
        nextCardID = 1;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split("\\|");

                if (parts.length == 8) {
                    try {
                        int id = Integer.parseInt(parts[0].trim());
                        String name = parts[1].trim();
                        String game = parts[2].trim();
                        String rarity = parts[3].trim();
                        String condition = parts[4].trim();
                        double price = Double.parseDouble(parts[5].trim());
                        int releaseDate = Integer.parseInt(parts[6].trim());
                        int quantity = Integer.parseInt(parts[7].trim());

                        Card card = new Card();

                        if (!card.setCardID(id)) continue;
                        if (!card.setCardName(name)) continue;
                        if (!card.setCardGame(game)) continue;
                        if (!card.setCardRarity(rarity)) continue;
                        if (!card.setCardCondition(condition)) continue;
                        if (!card.setMarketPrice(price)) continue;
                        if (!card.setReleaseDate(releaseDate)) continue;
                        if (!card.setQuantity(quantity)) continue;

                        cards.add(card);

                        if (id >= nextCardID) {
                            nextCardID = id + 1;
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Skipped invalid line: " + line);
                    }
                } else {
                    System.out.println("Skipped invalid line (wrong number of fields): " + line);
                }
            }

            return true;
        } catch (IOException e) {
            System.out.println("Error reading file.");
            return false;
        }
    }


    public boolean importFromFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split("\\|");

                if (parts.length == 8) {

                    String name = parts[1];
                    String game = parts[2];
                    String rarity = parts[3];
                    String condition = parts[4];
                    double price = Double.parseDouble(parts[5]);
                    int releaseDate = Integer.parseInt(parts[6]);
                    int quantity = Integer.parseInt(parts[7]);

                    Card card = new Card();

                    card.setCardName(name);
                    card.setCardGame(game);
                    card.setCardRarity(rarity);
                    card.setCardCondition(condition);
                    card.setMarketPrice(price);
                    card.setReleaseDate(releaseDate);
                    card.setQuantity(quantity);

                    addCard(card);   // this assigns the ID automatically
                }
            }

            return true;

        } catch (IOException e) {
            System.out.println("Error reading file.");
            return false;
        }
    }


}