/**
 * This interface will provide additiona methods for the game journal
 * methods will provide a user to look back at their progress
 * find their previous entries, and then see what they are going to accomplish next.
 */
public interface GameJournal extends GameJournalKernel {

    /**
     * Checks if the user has made any entries in the game journal yet.
     *
     * @return true if the game journal is empty, false otherwise
     * @ensures isEmpty is true if and only if the size of the journal is zero
     */
    boolean isEmpty();

    /**
     * Finds how many journal entries the user has made
     * for a certain game.
     *
     * @param gameName
     *            name of the game
     * @return number of entries for the game
     * @requires gameName is not null
     * @ensures countEntries equals the number of entries
     *          with that specific game name.
     */
    int countEntries(String gameName);

    /**
     * Checks if that user has ever made a game journal
     * entry for the game they are looking for.
     *
     * @param gameName
     *            name of the game being searched for
     * @return true if an entry for the game exists,
     *         false otherwise
     * @requires gameName is not null
     * @ensures containsGame is true if and only if at least
     *          one entry exists for the given game
     */
    boolean containsGame(String gameName);

    /**
     * Gives the user their most recent journal entry so they
     * can see where they left off the last time they played
     * the game and what they wanted to do next.
     *
     * @param gameName
     *            name of the game
     * @return the most recent journal entry for the game
     * @requires gameName is not null and the journal
     *           contains at least one entry for the game
     * @ensures getLatestEntry is the entry with the most
     *          recent date for the given game. If dates are
     *          equal, the entry with the higher index is returned.
     */
    JournalEntry getLatestEntry(String gameName);

    /**
     * Allows the user to look back at all the entries they
     * have made for a specific game. The entries are then organized
     * by date so the most recent progress is shown first.
     * that is a guess by us, to see if they want to
     * continue playing that most recent game.
     *
     * @param gameName
     *            name of the game
     * @return a new journal containing entries for the game
     * @requires gameName is not null
     * @ensures getEntriesByGame contains all entries matching
     *          the given game name, ordered from newest to
     *          oldest by date. Entries with equal dates are
     *          ordered by decreasing original index.
     *          The original journal remains unchanged.
     */
    GameJournal getEntriesByGame(String gameName);
}