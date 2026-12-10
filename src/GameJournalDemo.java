import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * Demonstrates how a player can look back at their previous game
 * progress before playing a game again, and then using the journal.
 */
public final class GameJournalDemo {

    private GameJournalDemo() {
    }

    public static void main(String[] args) {
        SimpleReader in = new SimpleReader1L();
        SimpleWriter out = new SimpleWriter1L();

        GameJournal journal = new GameJournal1L();

        // Adding previous gaming sessions to the journal.
        journal.addEntry(new JournalEntry(
                "Warframe", "2026-12-03",
                "Completed star chart missions on eris",
                "Farm relics to complete protea prime"));

        journal.addEntry(new JournalEntry(
                "Minecraft", "2026-12-05",
                "Found diamonds and built a base",
                "Go to the Nether and then find blaze rods"));

        journal.addEntry(new JournalEntry(
                "Warframe", "2026-12-09",
                "Farmed relics and unlocked prime parts",
                "Build a new Warframe, go for a farm one like nekros"));

        journal.addEntry(new JournalEntry(
                "Cyberpunk 2077", "2026-12-08",
                "Completed side quests",
                "Continue the main story and then explore the map"));

        out.println("Welcome to your Game Journal!");
        out.println("Games: Warframe, Minecraft, Cyberpunk 2077");

        // Ask the user what game they want to play, and this will allow us to search for it.
        out.print("What game are you playing today? ");
        String game = in.nextLine();

        // Check if the user has previously made an entry.
        if (journal.containsGame(game)) {

            // Display the most recent progress for that specific game that the user chooses.
            out.println();
            out.println("Here is where you left off:");
            out.println(journal.getLatestEntry(game).toString());

        } else {

            // Let the user know there are no previous entires that are found.
            // This means that the game has not been added yet to the journal.
            out.println("No previous entries found for " + game);
        }

        in.close();
        out.close();
    }
}