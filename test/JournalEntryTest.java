import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class JournalEntryTest {
    // basic ones because we just need to test if they evaluate to true.
    private static final JournalEntry WARFRAME = new JournalEntry("Warframe",
            "2026-12-09", "Farmed relics", "Open relics");

    private static final JournalEntry MINECRAFT = new JournalEntry("Minecraft",
            "2026-12-05", "Found diamonds", "Build a base");

    private static final JournalEntry DESTINY = new JournalEntry("Destiny 2",
            "2026-12-08", "Completed strikes", "Get better gear");

    // Testing the constructor and getter methods.

    // Checks if all the information for Warframe was stored correctly.
    @Test
    public void testWarframeEntry() {
        assertEquals("Warframe", WARFRAME.getGameName());
        assertEquals("2026-12-09", WARFRAME.getDate());
        assertEquals("Farmed relics", WARFRAME.getProgress());
        assertEquals("Open relics", WARFRAME.getNextSteps());
    }

    // Checks if the getters work with a different game.
    @Test
    public void testMinecraftEntry() {
        assertEquals("Minecraft", MINECRAFT.getGameName());
        assertEquals("2026-12-05", MINECRAFT.getDate());
        assertEquals("Found diamonds", MINECRAFT.getProgress());
        assertEquals("Build a base", MINECRAFT.getNextSteps());
    }

    // Checks if the user can leave progress and next steps empty.
    @Test
    public void testEmptyDescriptions() {
        JournalEntry entry = new JournalEntry("Marvel Rivals", "2026-12-09", "",
                "");

        assertEquals("Marvel Rivals", entry.getGameName());
        assertEquals("2026-12-09", entry.getDate());
        assertEquals("", entry.getProgress());
        assertEquals("", entry.getNextSteps());
    }

    // Testing equals.

    // Checks if two entries with the same information are equal.
    @Test
    public void testEqualsSameInformation() {
        JournalEntry other = new JournalEntry("Warframe", "2026-12-09",
                "Farmed relics", "Open relics");

        assertTrue(WARFRAME.equals(other));
        assertTrue(other.equals(WARFRAME));
    }

    // Checks if entries for different games are not equal.
    @Test
    public void testEqualsDifferentGames() {
        assertFalse(WARFRAME.equals(MINECRAFT));
    }

    // Checks if entries for the same game with different
    // progress are considered different entries.
    @Test
    public void testEqualsDifferentProgress() {
        JournalEntry other = new JournalEntry("Warframe", "2026-12-09",
                "Completed missions", "Open relics");

        assertFalse(WARFRAME.equals(other));
    }

    // Testing hashCode.

    // Checks if entries with the same information have
    // the same hash code.
    @Test
    public void testHashCodeEqualEntries() {
        JournalEntry other = new JournalEntry("Warframe", "2026-12-09",
                "Farmed relics", "Open relics");

        assertEquals(WARFRAME.hashCode(), other.hashCode());
    }

    // Checks if calling hashCode again gives the same result.
    @Test
    public void testHashCodeConsistency() {
        int firstHash = MINECRAFT.hashCode();
        int secondHash = MINECRAFT.hashCode();

        assertEquals(firstHash, secondHash);
    }

    // Checks if entries containing empty descriptions
    // still generate consistent hash codes.
    @Test
    public void testHashCodeEmptyDescriptions() {
        JournalEntry first = new JournalEntry("Cyberpunk 2077", "2026-12-09",
                "", "");

        JournalEntry second = new JournalEntry("Cyberpunk 2077", "2026-12-09",
                "", "");

        assertEquals(first.hashCode(), second.hashCode());
    }

    // Testing toString.

    // Checks if all the Warframe information is displayed correctly.
    @Test
    public void testToStringWarframe() {
        String expected = "Game: Warframe" + "\nDate: 2026-12-09"
                + "\nProgress: Farmed relics" + "\nNext Steps: Open relics";

        assertEquals(expected, WARFRAME.toString());
    }

    // Checks if the correct information is displayed for Destiny 2.
    @Test
    public void testToStringDestiny() {
        String expected = "Game: Destiny 2" + "\nDate: 2026-12-08"
                + "\nProgress: Completed strikes"
                + "\nNext Steps: Get better gear";

        assertEquals(expected, DESTINY.toString());
    }

    // Checks how an entry is displayed when the user
    // leaves the descriptions empty.
    @Test
    public void testToStringEmptyDescriptions() {
        JournalEntry entry = new JournalEntry("Minecraft Dungeons",
                "2026-12-09", "", "");

        String expected = "Game: Minecraft Dungeons" + "\nDate: 2026-12-09"
                + "\nProgress: " + "\nNext Steps: ";

        assertEquals(expected, entry.toString());
    }
}