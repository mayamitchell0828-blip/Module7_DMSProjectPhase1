import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Card {
    private int cardID;
    private String cardName;
    private String cardGame;
    private String cardRarity;
    private String cardCondition;
    private double marketPrice;
    private int releaseDate;
    private int quantity;

    private static final Set<String> ALLOWED_CONDITIONS =
            new HashSet<>(Arrays.asList("Good", "Bad", "Excellent")); //Only accepted conditions for the card

    public Card() {
    }

    public Card(int cardID, String cardName, String cardGame, String cardRarity,
                String cardCondition, double marketPrice, int releaseDate, int quantity) {
        setCardID(cardID);
        setCardName(cardName);
        setCardGame(cardGame);
        setCardRarity(cardRarity);
        setCardCondition(cardCondition);
        setMarketPrice(marketPrice);
        setReleaseDate(releaseDate);
        setQuantity(quantity);
    }

    public int getCardID() {
        return cardID;
    }

    public boolean setCardID(int cardID) {
        if (cardID > 0) {
            this.cardID = cardID;
            return true;
        }
        return false;
    }

    public String getCardName() {
        return cardName;
    }

    public boolean setCardName(String cardName) {
        if (cardName != null && !cardName.trim().isEmpty()) {
            this.cardName = cardName.trim();
            return true;
        }
        return false;
    }

    public String getCardGame() {
        return cardGame;
    }

    public boolean setCardGame(String cardGame) {
        if (cardGame != null && !cardGame.trim().isEmpty()) {
            this.cardGame = cardGame.trim();
            return true;
        }
        return false;
    }

    public String getCardRarity() {
        return cardRarity;
    }

    public boolean setCardRarity(String cardRarity) {
        if (cardRarity != null && !cardRarity.trim().isEmpty()) {
            this.cardRarity = cardRarity.trim();
            return true;
        }
        return false;
    }

    public String getCardCondition() {
        return cardCondition;
    }

    public boolean setCardCondition(String cardCondition) {
        if (cardCondition != null) {
            String cleaned = capitalize(cardCondition.trim());
            if (ALLOWED_CONDITIONS.contains(cleaned)) {
                this.cardCondition = cleaned;
                return true;
            }
        }
        return false;
    }

    public double getMarketPrice() {
        return marketPrice;
    }

    public boolean setMarketPrice(double marketPrice) {
        if (marketPrice >= 0) {
            this.marketPrice = marketPrice;
            return true;
        }
        return false;
    }

    public int getReleaseDate() {
        return releaseDate;
    }

    public boolean setReleaseDate(int releaseDate) {
        if (releaseDate > 0) {
            this.releaseDate = releaseDate;
            return true;
        }
        return false;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean setQuantity(int quantity) {
        if (quantity > 0) {
            this.quantity = quantity;
            return true;
        }
        return false;
    }

    public double getTotalValue() {
        return marketPrice * quantity;
    }

    public String toFileString() {
        return cardID + "|" + escape(cardName) + "|" + escape(cardGame) + "|" + escape(cardRarity) + "|"
                + escape(cardCondition) + "|" + marketPrice + "|" + releaseDate + "|" + quantity;
    }

    public static Card fromFileString(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length != 8) {
            return null;
        }

        try {  //Exceptions
            int id = Integer.parseInt(parts[0]);
            String name = unescape(parts[1]);
            String game = unescape(parts[2]);
            String rarity = unescape(parts[3]);
            String condition = unescape(parts[4]);
            double price = Double.parseDouble(parts[5]);
            int date = Integer.parseInt(parts[6]);
            int quantity = Integer.parseInt(parts[7]);

            Card card = new Card();
            if (!card.setCardID(id)) return null;
            if (!card.setCardName(name)) return null;
            if (!card.setCardGame(game)) return null;
            if (!card.setCardRarity(rarity)) return null;
            if (!card.setCardCondition(condition)) return null;
            if (!card.setMarketPrice(price)) return null;
            if (!card.setReleaseDate(date)) return null;
            if (!card.setQuantity(quantity)) return null;

            return card;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %d | Name: %s | Game: %s | Rarity: %s | Condition: %s | Price: $%.2f | Release Date: %d | Quantity: %d | Total Value: $%.2f",
                cardID, cardName, cardGame, cardRarity, cardCondition, marketPrice, releaseDate, quantity, getTotalValue()
        );
    }

    private static String capitalize(String text) {
        if (text.isEmpty()) {
            return text;
        }
        String lower = text.toLowerCase();
        return Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
    }

    private static String escape(String text) {
        return text.replace("\\", "\\\\").replace("|", "\\p");
    }

    private static String unescape(String text) {
        return text.replace("\\p", "|").replace("\\\\", "\\");
    }
}