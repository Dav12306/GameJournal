import components.sequence.Sequence;
import components.sequence.Sequence1L;

/**
 * Implements the GameJournal kernel using Sequence as the base
 * to store the journal entries.
 *
 * @convention this.entries is not null and contains
 *             only non-null JournalEntry objects (all real values needed)
 * @correspondence this is the sequence of journal entries
 *                 stored in this.entries in the same order (after all is done)
 */
public final class GameJournal1L extends GameJournalSecondary {

    // Sequence used to store all the journal entries.
    private Sequence<JournalEntry> entries;

    /**
     * Creates a new empty representation, that will be used later on.
     */
    private void createNewRep() {
        this.entries = new Sequence1L<JournalEntry>();
    }

    /**
     * Here is the constructor for an empty game journal.
     */
    public GameJournal1L() {
        this.createNewRep();
    }

    // Standard methods that we will need.

    @Override
    public GameJournal newInstance() {
        // Creates another journal that starts out empty.
        // Initially empty but will be used for a specific game.
        return new GameJournal1L();
    }

    @Override
    public void clear() {
        // Resets the journal by creating a new representation.
        this.createNewRep();
    }

    @Override
    public void transferFrom(GameJournal source) {
        assert source != null : "Source cannot be null";
        assert source != this : "Source cannot be this";
        assert source instanceof GameJournal1L
                : "Source must be a GameJournal1L";

        // Used to transfer information. (casting)
        GameJournal1L localSource = (GameJournal1L) source;

        // Transfer the entries from source into this journal.
        this.entries = localSource.entries;

        // Reset the source journal so it is empty.
        localSource.createNewRep();
    }

    // Kernel methods that we need.

    @Override
    public void addEntry(JournalEntry entry) {
        assert entry != null : "Entry cannot be null";

        // Adds the new entry to the end of the sequence.
        this.entries.add(this.entries.length(), entry);
    }

    @Override
    public JournalEntry removeEntry(int index) {
        // index can't go negative and then has to make sure its in the bounds of the length.
        assert index >= 0 : "Index cannot be negative";
        assert index < this.entries.length()
                : "Index is out of bounds";

        // Removes and returns the entry at the given index.
        return this.entries.remove(index);
    }

    @Override
    public JournalEntry getEntry(int index) {
        assert index >= 0 : "Index cannot be negative";
        assert index < this.entries.length()
                : "Index is out of bounds";

        // Gets the entry without removing it from the journal.
        return this.entries.entry(index);
    }

    @Override
    public JournalEntry replaceEntry(int index,
            JournalEntry entry) {
        assert index >= 0 : "Index cannot be negative";
        assert index < this.entries.length()
                : "Index is out of bounds";
        assert entry != null : "Entry cannot be null";

        // Replaces the entire journal entry with the new entry.
        // Returns the old entry that was previously stored.
        return this.entries.replaceEntry(index, entry);
    }

    @Override
    public int size() {
        // Returns how many journal entries are currently stored.
        return this.entries.length();
    }
}
