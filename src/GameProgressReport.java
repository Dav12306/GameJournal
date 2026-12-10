import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * Demonstrates how the journal can be used to create a report of the user's
 * gaming progress.
 */
public final class GameProgressReport {

    private GameProgressReport() {
    }

    public static void main(String[] args) {
        SimpleWriter out = new SimpleWriter1L();

        GameJournal journal = new GameJournal1L();

        // Adding progress made across different games.
        journal.addEntry(new JournalEntry("Warframe", "2026-12-09",
                "Farmed prime parts", "Build a new Warframe"));

        journal.addEntry(new JournalEntry("Minecraft", "2026-12-05",
                "Found diamonds", "Build a new base"));

        journal.addEntry(new JournalEntry("Warframe", "2026-12-03",
                "Completed missions", "Farm relics"));

        journal.addEntry(new JournalEntry("Destiny 2", "2026-12-08",
                "Completed strikes", "Get better gear"));

        journal.addEntry(new JournalEntry("Minecraft", "2026-12-07",
                "Built a new base", "Explore the Nether"));

        out.println("===== Gaming Progress Report =====");

        // Display how many entries the user has made.
        out.println("Total journal entries: " + journal.size());

        // Display the number of entries made for each game.
        out.println("Warframe: " + journal.countEntries("Warframe"));

        out.println("Minecraft: " + journal.countEntries("Minecraft"));

        out.println("Destiny 2: " + journal.countEntries("Destiny 2"));

        // Get all the Warframe entries organized by date.
        GameJournal warframeHistory = journal.getEntriesByGame("Warframe");

        out.println();
        out.println("----- Warframe Progress History -----");
        out.println(warframeHistory.toString());

        // Get all the Minecraft entries organized by date.
        GameJournal minecraftHistory = journal.getEntriesByGame("Minecraft");

        out.println();
        out.println("----- Minecraft Progress History -----");
        out.println(minecraftHistory.toString());

        out.close();
    }
}