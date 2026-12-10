/**
 * This file will implement the additional methods of the GameJournal
 * component using the kernel methods.
 */
public abstract class GameJournalSecondary implements GameJournal {

    @Override
    public final boolean isEmpty() {
        // if the size is 0 then it is empty.
        return this.size() == 0;
    }

    @Override
    public final int countEntries(String gameName) {
        assert gameName != null : "Game name cannot be null";

        int count = 0;

        // Goes through every entry in the journal.
        // Compares the game name and increase count if it matches.
        for (int i = 0; i < this.size(); i++) {
            // Grabs entry
            JournalEntry entry = this.getEntry(i);


            if (entry.getGameName().equals(gameName)) {
                count++;
            }
        }
        // returns the count for all that entries with that game name.
        return count;
    }

    @Override
    public final boolean containsGame(String gameName) {
        assert gameName != null : "Game name cannot be null";

        // Check whether there is at least one matching entry in the game journal.

        return this.countEntries(gameName) > 0;
    }

    @Override
    public final JournalEntry getLatestEntry(String gameName) {
        assert gameName != null : "Game name cannot be null";
        assert this.containsGame(gameName) : "Game does not exist";

        JournalEntry latestEntry = null;

        // Go through each journal entry.
        // Only look at entries matching the requested game.

        for (int i = 0; i < this.size(); i++) {
            JournalEntry entry = this.getEntry(i);
        // Compare the dates and keep the most recent entry.
        // If the dates match, keep the entry with the higher index.
            if (entry.getGameName().equals(gameName)) {
                if (latestEntry == null || entry.getDate().compareTo(latestEntry.getDate()) >= 0) {
                    latestEntry = entry;
                }
            }
        }

        // returns the latest entry
        return latestEntry;
    }


    @Override
    public final GameJournal getEntriesByGame(String gameName) {
        assert gameName != null : "Game name cannot be null";

        GameJournal result = this.newInstance();

        // Find entries that match the requested game.

        for (int i = this.size() - 1; i >= 0; i--) {
            JournalEntry entry = this.getEntry(i);

        // Add those entries to result.

            if (entry.getGameName().equals(gameName)) {
                result.addEntry(entry);
            }
        }
        // Organize result from newest to oldest.
        for (int i = 1; i < result.size(); i++) {

            int j = i;

            while (j > 0 && result.getEntry(j).getDate().compareTo(result.getEntry(j - 1).getDate()) > 0) {

                // current and pervious entries to then replace them using index.
                JournalEntry current = result.getEntry(j);

                JournalEntry previous = result.getEntry(j - 1);


                result.replaceEntry(j - 1, current);

                result.replaceEntry(j, previous);


                j--;
            }
        }

        return result;
    }

    @Override
    public final boolean equals(Object obj) {
        boolean result = false;

        // Check if obj is a GameJournal.
       if (obj instanceof GameJournal) {
            GameJournal other = (GameJournal) obj;

            // Compare the sizes of both journals.
            result = this.size() == other.size();

            // Compare each entry at the same index.
            for (int i = 0; i < this.size() && result; i++) {
                result = this.getEntry(i).equals(other.getEntry(i));
            }
        }

        return result;
    }

    @Override
    public final int hashCode() {
        final int multiplier = 37;
        int result = 0;

        // Go through every entry and combine their hash codes.
        for (int i = 0; i < this.size(); i++) {
            // Result changes due to entry values.
            result = multiplier * result + this.getEntry(i).hashCode();
        }

        return result;
    }

    @Override
    public final String toString() {
        String result = "";

        // Go through every entry and add its string
        // representation to result.
        for (int i = 0; i < this.size(); i++) {
            if (i > 0) {
                result += "\n--------------------\n";
            }

            result += this.getEntry(i).toString();
        }

        // This would represent our string representation of every entry.
        return result;
    }

}
