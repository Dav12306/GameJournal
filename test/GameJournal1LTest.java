import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class GameJournal1LTest {

    // Journal entries that will be used throughout testing.

    private static final JournalEntry WARFRAME = new JournalEntry("Warframe",
            "2026-12-09", "Leveled up my Warframe (Protea)",
            "Farm materials for new weapons such as argon crystals in the void");

    private static final JournalEntry MINECRAFT = new JournalEntry("Minecraft",
            "2026-12-05", "Found diamonds and built a base with villagers",
            "Go to the Nether and find blaze rods");

    private static final JournalEntry CYBERPUNK = new JournalEntry(
            "Cyberpunk 2077", "2026-12-06",
            "Completed side quests and made profile",
            "Upgrade cyberware and save money");

    private static final JournalEntry ZELDA = new JournalEntry(
            "Zelda Tears of the Kingdom", "2026-12-07",
            "Completed shrines and found a dungeon",
            "Explore more of the map and then make a inventory layout");

    private static final JournalEntry DUNGEONS = new JournalEntry(
            "Minecraft Dungeons", "2026-12-08",
            "Got new armor with special effects",
            "Complete more dungeons and then get better unique weapons");

    private static final JournalEntry DESTINY = new JournalEntry("Destiny 2",
            "2026-12-04", "Completed weekly activities", "Get better gear");

    private static final JournalEntry PHANTOM = new JournalEntry(
            "Phantom Forces", "2026-12-03", "Unlocked a new weapon",
            "Unlock more attachments and farm more kills");

    private static final JournalEntry MARVEL = new JournalEntry("Marvel Rivals",
            "2026-12-02", "Played competitive matches",
            "Learn a new character");

    // Checks that a newly created journal starts off empty.
    @Test
    public void testConstructor() {
        GameJournal journal = new GameJournal1L();

        assertEquals(0, journal.size());
        assertTrue(journal.isEmpty());
    }

    // Testing addEntry.

    // Checks if an entry can be added to an empty journal.
    @Test
    public void testAddEntryEmpty() {
        GameJournal journal = new GameJournal1L();

        journal.addEntry(WARFRAME);

        assertEquals(1, journal.size());
        assertEquals(WARFRAME, journal.getEntry(0));
    }

    // Checks if another game can be added without removing or changing the pervious entry that was there

    @Test
    public void testAddEntryNonEmpty() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(MINECRAFT);

        journal.addEntry(CYBERPUNK);

        assertEquals(2, journal.size());
        assertEquals(MINECRAFT, journal.getEntry(0));
        assertEquals(CYBERPUNK, journal.getEntry(1));
    }

    // Checks if the journal allows two identical entries.
    @Test
    public void testAddEntryDuplicate() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(WARFRAME);

        journal.addEntry(WARFRAME);

        assertEquals(2, journal.size());
        assertEquals(WARFRAME, journal.getEntry(0));
        assertEquals(WARFRAME, journal.getEntry(1));
    }

    // Testing removeEntry.

    // Checks if removing the only entry leaves the journal empty
    // and returns the correct entry.
    @Test
    public void testRemoveOnlyEntry() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(ZELDA);

        JournalEntry removed = journal.removeEntry(0);

        assertEquals(ZELDA, removed);
        assertEquals(0, journal.size());
    }

    // Checks if removing the first entry moves the next entry
    // to the first position.
    @Test
    public void testRemoveFirstEntry() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(WARFRAME);
        journal.addEntry(MINECRAFT);

        JournalEntry removed = journal.removeEntry(0);

        assertEquals(WARFRAME, removed);
        assertEquals(1, journal.size());
        assertEquals(MINECRAFT, journal.getEntry(0));
    }

    // Checks if an entry in the middle can be removed
    // without changing the order of the remaining entries.
    @Test
    public void testRemoveMiddleEntry() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(WARFRAME);
        journal.addEntry(DESTINY);
        journal.addEntry(MARVEL);

        JournalEntry removed = journal.removeEntry(1);

        assertEquals(DESTINY, removed);
        assertEquals(2, journal.size());
        assertEquals(WARFRAME, journal.getEntry(0));
        assertEquals(MARVEL, journal.getEntry(1));
    }

    // Testing getEntry.

    // Checks if the only entry can be retrieved without removing it.
    @Test
    public void testGetOnlyEntry() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(PHANTOM);

        assertEquals(PHANTOM, journal.getEntry(0));
        assertEquals(1, journal.size());
    }

    // Checks if the correct first entry is returned when
    // there are multiple entries in the journal.
    @Test
    public void testGetFirstEntry() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(MINECRAFT);
        journal.addEntry(DUNGEONS);

        assertEquals(MINECRAFT, journal.getEntry(0));
        assertEquals(2, journal.size());
        assertEquals(DUNGEONS, journal.getEntry(1));
    }

    // Checks if the last entry can be retrieved without
    // affecting the other entries in the journal.
    @Test
    public void testGetLastEntry() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(DESTINY);
        journal.addEntry(WARFRAME);
        journal.addEntry(MARVEL);

        assertEquals(MARVEL, journal.getEntry(2));
        assertEquals(3, journal.size());
        assertEquals(DESTINY, journal.getEntry(0));
        assertEquals(WARFRAME, journal.getEntry(1));
    }

    // Testing replaceEntry.

    // Checks if the only entry can be replaced while
    // keeping the size of the journal the same.
    @Test
    public void testReplaceOnlyEntry() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(WARFRAME);

        JournalEntry previous = journal.replaceEntry(0, DESTINY);

        assertEquals(WARFRAME, previous);
        assertEquals(DESTINY, journal.getEntry(0));
        assertEquals(1, journal.size());
    }

    // Checks if the first entry can be replaced without
    // making any changes to the second entry.
    @Test
    public void testReplaceFirstEntry() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(MINECRAFT);
        journal.addEntry(ZELDA);

        JournalEntry previous = journal.replaceEntry(0, DUNGEONS);

        assertEquals(MINECRAFT, previous);
        assertEquals(DUNGEONS, journal.getEntry(0));
        assertEquals(ZELDA, journal.getEntry(1));
        assertEquals(2, journal.size());
    }

    // Checks if an entry in the middle can be replaced
    // while keeping the other entries in their positions.
    @Test
    public void testReplaceMiddleEntry() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(WARFRAME);
        journal.addEntry(CYBERPUNK);
        journal.addEntry(MARVEL);

        JournalEntry previous = journal.replaceEntry(1, PHANTOM);

        assertEquals(CYBERPUNK, previous);
        assertEquals(WARFRAME, journal.getEntry(0));
        assertEquals(PHANTOM, journal.getEntry(1));
        assertEquals(MARVEL, journal.getEntry(2));
        assertEquals(3, journal.size());
    }

    // Testing size with different amounts of entries.

    // Checks if the size of an empty journal is zero.
    @Test
    public void testSizeEmpty() {
        GameJournal journal = new GameJournal1L();

        assertEquals(0, journal.size());
    }

    // Checks if the size increases to one after adding an entry.
    @Test
    public void testSizeOneEntry() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(CYBERPUNK);

        assertEquals(1, journal.size());
    }

    // Checks if the journal keeps track of multiple entries.
    @Test
    public void testSizeMultipleEntries() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(WARFRAME);
        journal.addEntry(MINECRAFT);
        journal.addEntry(ZELDA);

        assertEquals(3, journal.size());
    }

    // Testing clear.

    // Checks if clearing an already empty journal works.
    @Test
    public void testClearEmpty() {
        GameJournal journal = new GameJournal1L();

        journal.clear();

        assertEquals(0, journal.size());
    }

    // Checks if clearing a journal removes its only entry.
    @Test
    public void testClearOneEntry() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(MARVEL);

        journal.clear();

        assertEquals(0, journal.size());
    }

    // Checks if all entries are removed when clearing
    // a journal containing multiple games.
    @Test
    public void testClearMultipleEntries() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(DESTINY);
        journal.addEntry(WARFRAME);
        journal.addEntry(PHANTOM);

        journal.clear();

        assertEquals(0, journal.size());
    }

    // Testing newInstance.

    // Checks if a new instance is empty, is a separate object,
    // and has the same implementation type.
    @Test
    public void testNewInstanceEmpty() {
        GameJournal journal = new GameJournal1L();

        GameJournal newJournal = journal.newInstance();

        assertEquals(0, newJournal.size());
        assertNotSame(journal, newJournal);
        assertEquals(journal.getClass(), newJournal.getClass());
    }

    // Checks if creating a new journal from a non-empty journal
    // leaves the original entries unchanged.
    @Test
    public void testNewInstanceNonEmpty() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(WARFRAME);

        GameJournal newJournal = journal.newInstance();

        assertEquals(0, newJournal.size());
        assertEquals(1, journal.size());
        assertEquals(WARFRAME, journal.getEntry(0));
    }

    // Checks if adding entries to a new instance has no
    // effect on the original journal.
    @Test
    public void testNewInstanceIndependent() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(MINECRAFT);

        GameJournal newJournal = journal.newInstance();
        newJournal.addEntry(ZELDA);

        assertEquals(1, journal.size());
        assertEquals(1, newJournal.size());
        assertEquals(MINECRAFT, journal.getEntry(0));
        assertEquals(ZELDA, newJournal.getEntry(0));
    }

    // Testing transferFrom.

    // Checks if entries can be transferred into an empty journal
    // and if the source journal becomes empty afterward.
    @Test
    public void testTransferIntoEmpty() {
        GameJournal journal = new GameJournal1L();
        GameJournal source = new GameJournal1L();
        source.addEntry(DESTINY);
        source.addEntry(WARFRAME);

        journal.transferFrom(source);

        assertEquals(2, journal.size());
        assertEquals(DESTINY, journal.getEntry(0));
        assertEquals(WARFRAME, journal.getEntry(1));
        assertEquals(0, source.size());
    }

    // Checks if transferring into a non-empty journal replaces
    // its previous contents instead of adding onto them.
    @Test
    public void testTransferIntoNonEmpty() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(CYBERPUNK);

        GameJournal source = new GameJournal1L();
        source.addEntry(MARVEL);
        source.addEntry(PHANTOM);

        journal.transferFrom(source);

        assertEquals(2, journal.size());
        assertEquals(MARVEL, journal.getEntry(0));
        assertEquals(PHANTOM, journal.getEntry(1));
        assertEquals(0, source.size());
    }

    // Checks if transferring an empty source journal
    // results in both journals being empty.
    @Test
    public void testTransferEmptySource() {
        GameJournal journal = new GameJournal1L();
        journal.addEntry(MINECRAFT);

        GameJournal source = new GameJournal1L();

        journal.transferFrom(source);

        assertEquals(0, journal.size());
        assertEquals(0, source.size());
    }
}