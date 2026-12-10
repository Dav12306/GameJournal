/*
Here we store journal entries, it stores a plyer's progress in a particular game, when they last played, and then what they want to accomplish next.
 */
public final class JournalEntry {
    // name of the game
    private final String gameName;

    // date of the game was last played.
    private final String date;

    // progress made during that gaming session for that game.
    private final String progress;

    //plans for the next gaming session for that game.
    private final String nextSteps;

    /**
     * Main goal for this is to create a journal entry for this game.
     *
     * @param gameName
     *            var for name of the game
     * @param date
     *            var date last played in YYYY-MM-DD format (using String here)
     * @param progress
     *            what was accomplished in the game (this serves as a entry the
     *            user can put)
     * @param nextSteps
     *            what to accomplish next time (this is so they can look bakck
     *            to what they said they would do)
     * @requires all parameters are non-null values, and that date is a valid
     *           date in YYYY-MM-DD correct format
     */
    public JournalEntry(String gameName, String date, String progress,
            String nextSteps) {

        assert gameName != null : "Game name cannot be null";
        assert date != null : "Date cannot be null";
        assert progress != null : "Progress cannot be null";
        assert nextSteps != null : "Next steps cannot be null";

        this.gameName = gameName;
        this.date = date;
        this.progress = progress;
        this.nextSteps = nextSteps;
    }

    /**
     * Returns the name of the game that the user entered.
     *
     * @return name of the game
     */
    public String getGameName() {
        return this.gameName;
    }

    /**
     * Returns the date the game was played, given by the user.
     *
     * @return date last played
     */
    public String getDate() {
        return this.date;
    }

    /**
     * Returns the progress made in the game, entry given by user.
     *
     * @return description of progress
     */
    public String getProgress() {
        return this.progress;
    }

    /**
     * Returns what the player wants to accomplish next, user can look upon this
     * for next time they play that game.
     *
     * @return description of future plans
     */
    public String getNextSteps() {
        return this.nextSteps;
    }

    /*
     * purpose for this is to determine whehter two journals have the same
     * information
     */
    @Override
    public boolean equals(Object obj) {
        boolean result = false;

        if (obj instanceof JournalEntry) {
            JournalEntry other = (JournalEntry) obj;

            result = this.gameName.equals(other.gameName)
                    && this.date.equals(other.date)
                    && this.progress.equals(other.progress)
                    && this.nextSteps.equals(other.nextSteps);
        }

        return result;
    }

    /*
     * generate an integer based on information that is going to be stored in
     * the journal entry
     */
    @Override
    public int hashCode() {
        // using 37 as the prime number here (i like 37 ;-;)
        final int multiplier = 37;

        int result = this.gameName.hashCode();
        result = multiplier * result + this.date.hashCode();
        result = multiplier * result + this.progress.hashCode();
        result = multiplier * result + this.nextSteps.hashCode();

        return result;
    }

    /*
     * Converts the journal entry into a readable string value
     */
    @Override
    public String toString() {
        return "Game: " + this.gameName + "\nDate: " + this.date
                + "\nProgress: " + this.progress + "\nNext Steps: "
                + this.nextSteps;
    }
}