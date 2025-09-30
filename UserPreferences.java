class UserPreferences {
    // instance variables
    private String preferredGenre;
    private int maxRuntime;
    private String ratingPreference;

    // Constructor to initialize fields
    public UserPreferences(String preferredGenre, int maxRuntime, String ratingPreference) {
        this.preferredGenre = preferredGenre;
        this.maxRuntime = maxRuntime;
        this.ratingPreference = ratingPreference;
    }
    // class methods
    public String getPreferredGenre() { return preferredGenre; }
    public int getMaxRuntime() { return maxRuntime; }
    public String getRatingPreference() { return ratingPreference; }
}
