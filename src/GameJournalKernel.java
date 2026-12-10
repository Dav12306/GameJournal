import components.standard.Standard;

/**
 * This kernal interface will provide basic methods needed to manage entries within our game journal
 * basic mathods include add, remove, trieve, and replace journal entries while keeping track of the total amount of entries.
 * @mathmodel GameJournalKernel is modeled by a sequence of JournalEntry objects
 * @initially the journal contains no entries
 */
public interface GameJournalKernel extends Standard<GameJournal> {

    /**
     * Adds a new entry to our game journal.
     *
     * @param entry
     *            the journal entry being added
     * @updates this
     * @requires entry is non-null
     * @ensures entry is added to the end of the journal and
     *      all entries in the journal will not be changed.
     */
    void addEntry(JournalEntry entry);

    /**
     * Removes an entry from our game journal
     *
     * @param index
     *            position of the entry being removed
     * @return the removed journal entry
     * @updates this
     * @requires 0 <= index and index < size of this
     * @ensures the entry at index is removed and returned,
     *          and then the remaining entires in our game journal stay the same.
     */
    JournalEntry removeEntry(int index);

    /**
     * Retrieves an entry from the journal using a index.
     *
     * @param index
     *            position of the entry being retrieved
     * @return the journal entry at the given index
     * @requires 0 <= index and index < size of this
     * @ensures getEntry is the entry at index and the game journal
     *          remains the same
     */
    JournalEntry getEntry(int index);

    /**
     * Replaces an existing journal entry with an new entry using a specific index.
     *
     * @param index
     *            position of the entry being replaced
     * @param entry
     *            the new journal entry
     * @return the previous journal entry
     * @updates this
     * @requires 0 <= index and index < size of this
     *           and entry is not null
     * @ensures the entry at index is replaced with entry,
     *          the previous entry is returned, and all other
     *          entries remain unchanged
     */
    JournalEntry replaceEntry(int index, JournalEntry entry);

    /**
     * Returns the total number of entries in the game journal at that point in time.
     *
     * @return number of journal entries
     * @ensures size is the total number of entries in this
     */
    int size();
}