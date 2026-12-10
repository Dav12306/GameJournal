import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class GameJournalTest {

    // Entries used to test the different methods.

    private static final JournalEntry WARFRAME = new JournalEntry("Warframe",
            "2026-12-09", "Farmed relics for protea",
            "Open relics for gear to sell for ducats");

    private static final JournalEntry WARFRAME_OLD = new JournalEntry(
            "Warframe", "2026-12-03", "Completed star chart missions",
            "Farm relics for new frame");

    private static final JournalEntry WARFRAME_SAME_DATE = new JournalEntry(
            "Warframe", "2026-12-09", "Opened relics and finished nekros prime",
            "Trade prime parts for new weapon parts for the war");

    private static final JournalEntry MINECRAFT = new JournalEntry("Minecraft",
            "2026-12-05", "Found diamonds and then finished roof",
            "Build a base with nether quartz");

    private static final JournalEntry CYBERPUNK = new JournalEntry(
            "Cyberpunk 2077", "2026-12-06", "Completed side quests",
            "Upgrade cyberware");

    private static final JournalEntry DESTINY = new JournalEntry("Destiny 2",
            "2026-12-08", "Completed strikes", "Get better gear");

    private static final JournalEntry MARVEL = new JournalEntry("Marvel Rivals",
            "2026-12-07", "Played competitive matches",
            "Learn how to play hulk");

    // Testing isEmpty.

    // Checks if a journal with no entries returns true.
    @Test
    public void testIsEmptyTrue() {
        GameJournal journal = new GameJournal1L();

        assertTrue(journal.isEmpty());
    }

    // Checks if a journal with an entry returns false.
    @Test
    public void testIsEmptyFalse() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(WARFRAME);

        assertFalse(journal.isEmpty());
    }

    // Checks if the journal becomes empty after removing its entry.
    @Test
    public void testIsEmptyAfterRemove() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(MINECRAFT);

        journal.removeEntry(0);

        assertTrue(journal.isEmpty());
    }

    // Testing countEntries.

    // Checks how many entries are found in an empty journal.
    @Test
    public void testCountEntriesEmpty() {
        GameJournal journal = new GameJournal1L();

        assertEquals(0, journal.countEntries("Warframe"));
        assertEquals(0, journal.size());
    }

    // Checks if only the entries for the requested game are counted.
    @Test
    public void testCountEntriesMultiple() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(WARFRAME);
        journal.addEntry(MINECRAFT);
        journal.addEntry(WARFRAME_OLD);
        journal.addEntry(WARFRAME_SAME_DATE);

        assertEquals(3, journal.countEntries("Warframe"));
        assertEquals(4, journal.size());
    }

    // Checks if zero is returned when the game does not exist.
    @Test
    public void testCountEntriesMissing() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(CYBERPUNK);
        journal.addEntry(DESTINY);

        assertEquals(0, journal.countEntries("Minecraft"));
        assertEquals(2, journal.size());
    }

    // Testing containsGame.

    // Checks if a game can be found in the journal.
    @Test
    public void testContainsGameTrue() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(MINECRAFT);
        journal.addEntry(MARVEL);

        assertTrue(journal.containsGame("Marvel Rivals"));
        assertEquals(2, journal.size());
    }

    // Checks if false is returned for a game that was not entered.
    @Test
    public void testContainsGameFalse() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(WARFRAME);

        assertFalse(journal.containsGame("Destiny 2"));
        assertEquals(1, journal.size());
    }

    // Checks if searching for a game in an empty journal returns false.
    @Test
    public void testContainsGameEmpty() {
        GameJournal journal = new GameJournal1L();

        assertFalse(journal.containsGame("Cyberpunk 2077"));
    }

    // Testing getLatestEntry.

    // Checks if the only entry for a game is returned.
    @Test
    public void testLatestOnlyEntry() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(DESTINY);

        assertEquals(DESTINY, journal.getLatestEntry("Destiny 2"));
        assertEquals(1, journal.size());
    }

    // Checks if the latest entry is found based on the date
    // rather than the order the entries were added.
    @Test
    public void testLatestDifferentDates() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(WARFRAME);
        journal.addEntry(MINECRAFT);
        journal.addEntry(WARFRAME_OLD);

        assertEquals(WARFRAME, journal.getLatestEntry("Warframe"));
        assertEquals(3, journal.size());
        assertEquals(WARFRAME, journal.getEntry(0));
        assertEquals(MINECRAFT, journal.getEntry(1));
        assertEquals(WARFRAME_OLD, journal.getEntry(2));
    }

    // Checks if the entry added later is returned when
    // two entries for the same game have the same date.
    @Test
    public void testLatestSameDate() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(WARFRAME);
        journal.addEntry(WARFRAME_SAME_DATE);

        assertEquals(WARFRAME_SAME_DATE, journal.getLatestEntry("Warframe"));
        assertEquals(2, journal.size());
    }

    // Testing getEntriesByGame.

    // Checks if an empty journal is returned when there
    // are no entries for the requested game.
    @Test
    public void testEntriesByGameMissing() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(MARVEL);

        GameJournal result = journal.getEntriesByGame("Warframe");

        assertEquals(0, result.size());
        assertEquals(1, journal.size());
        assertEquals(MARVEL, journal.getEntry(0));
    }

    // Checks if entries are filtered by game and organized
    // with the most recent dates first.
    @Test
    public void testEntriesByGameSorted() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(WARFRAME_OLD);
        journal.addEntry(MINECRAFT);
        journal.addEntry(WARFRAME);
        journal.addEntry(CYBERPUNK);

        GameJournal result = journal.getEntriesByGame("Warframe");

        assertEquals(2, result.size());
        assertEquals(WARFRAME, result.getEntry(0));
        assertEquals(WARFRAME_OLD, result.getEntry(1));

        // Make sure the original journal was not changed.
        assertEquals(4, journal.size());
        assertEquals(WARFRAME_OLD, journal.getEntry(0));
        assertEquals(MINECRAFT, journal.getEntry(1));
        assertEquals(WARFRAME, journal.getEntry(2));
        assertEquals(CYBERPUNK, journal.getEntry(3));
    }

    // Checks the order of entries with the same date and
    // makes sure changing the result does not change the original.
    @Test
    public void testEntriesByGameSameDate() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(WARFRAME);
        journal.addEntry(WARFRAME_SAME_DATE);

        GameJournal result = journal.getEntriesByGame("Warframe");

        assertEquals(2, result.size());
        assertEquals(WARFRAME_SAME_DATE, result.getEntry(0));
        assertEquals(WARFRAME, result.getEntry(1));

        result.removeEntry(0);

        assertEquals(1, result.size());
        assertEquals(2, journal.size());
        assertEquals(WARFRAME, journal.getEntry(0));
        assertEquals(WARFRAME_SAME_DATE, journal.getEntry(1));
    }

    // Testing equals.

    // Checks if two empty journals are considered equal.
    @Test
    public void testEqualsEmpty() {
        GameJournal journal1 = new GameJournal1L();
        GameJournal journal2 = new GameJournal1L();

        assertTrue(journal1.equals(journal2));
    }

    // Checks if two journals containing the same entries
    // in the same order are considered equal.
    @Test
    public void testEqualsSameEntries() {
        GameJournal journal1 = new GameJournal1L();
        GameJournal journal2 = new GameJournal1L();

        journal1.addEntry(WARFRAME);
        journal1.addEntry(MINECRAFT);

        journal2.addEntry(WARFRAME);
        journal2.addEntry(MINECRAFT);

        assertTrue(journal1.equals(journal2));
        assertTrue(journal2.equals(journal1));
    }

    // Checks if journals are different when the entries
    // are stored in different orders.
    @Test
    public void testEqualsDifferentOrder() {
        GameJournal journal1 = new GameJournal1L();
        GameJournal journal2 = new GameJournal1L();

        journal1.addEntry(WARFRAME);
        journal1.addEntry(DESTINY);

        journal2.addEntry(DESTINY);
        journal2.addEntry(WARFRAME);

        assertFalse(journal1.equals(journal2));
    }

    // Testing hashCode.

    // Checks if two empty journals have the same hash code.
    @Test
    public void testHashCodeEmpty() {
        GameJournal journal1 = new GameJournal1L();
        GameJournal journal2 = new GameJournal1L();

        assertEquals(journal1.hashCode(), journal2.hashCode());
    }

    // Checks if journals with the same information
    // generate the same hash code.
    @Test
    public void testHashCodeEqualJournals() {
        GameJournal journal1 = new GameJournal1L();
        GameJournal journal2 = new GameJournal1L();

        journal1.addEntry(CYBERPUNK);
        journal1.addEntry(MARVEL);

        journal2.addEntry(CYBERPUNK);
        journal2.addEntry(MARVEL);

        assertEquals(journal1.hashCode(), journal2.hashCode());
    }

    // Checks if calling hashCode more than once gives
    // the same result when the journal has not changed.
    @Test
    public void testHashCodeConsistency() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(WARFRAME);
        journal.addEntry(DESTINY);

        int firstHash = journal.hashCode();
        int secondHash = journal.hashCode();

        assertEquals(firstHash, secondHash);
        assertEquals(2, journal.size());
    }

    // Testing toString.

    // Checks what is returned when the journal has no entries.
    @Test
    public void testToStringEmpty() {
        GameJournal journal = new GameJournal1L();

        assertEquals("", journal.toString());
    }

    // Checks if all information from a single entry
    // is displayed correctly.
    @Test
    public void testToStringOneEntry() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(WARFRAME);

        String expected = "Game: Warframe" + "\nDate: 2026-12-09"
                + "\nProgress: Farmed relics for protea" + "\nNext Steps: Open relics for gear to sell for ducats";

        assertEquals(expected, journal.toString());
        assertEquals(1, journal.size());
    }

    // Checks if multiple entries are displayed in order
    // with a line separating the different entries.
    @Test
    public void testToStringMultipleEntries() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(WARFRAME);
        journal.addEntry(MINECRAFT);

        String expected = WARFRAME.toString() + "\n--------------------\n"
                + MINECRAFT.toString();

        assertEquals(expected, journal.toString());
        assertEquals(2, journal.size());
    }
}