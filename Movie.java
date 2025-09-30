class Movie {
    // instance variables
    private String title;
    private String genre;
    private int runtime;
    private String rating;

    // Add constructor to initialize fields
    public Movie(String title, String genre, int runtime, String rating) {
        this.title = title;
        this.genre = genre;
        this.runtime = runtime;
        this.rating = rating;
    }
    // class methods
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public int getRuntime() { return runtime; }
    public String getRating() { return rating; }

    @Override
    public String toString() {
        return title + " (" + genre + ",  " + runtime + " minutes, " + rating + ")";
    }
}