import java.util.*;

class MovieRecommender {
    public List<Movie> recommendMovies(UserPreferences preferences, List<Movie> movies) {
        List<Movie> recommendations = new ArrayList<>();

        for (Movie movie : movies) {
            boolean matches = true;

            if (!preferences.getPreferredGenre().equalsIgnoreCase("any") &&
                !movie.getGenre().equalsIgnoreCase(preferences.getPreferredGenre())) {
                matches = false;
            }

            if (preferences.getMaxRuntime() > 0 && movie.getRuntime() > preferences.getMaxRuntime()) {
                matches = false;
            }

            if (!preferences.getRatingPreference().equalsIgnoreCase("any") &&
                !movie.getRating().equalsIgnoreCase(preferences.getRatingPreference())) {
                matches = false;
            }

            if (matches) {
                recommendations.add(movie);
            }
        }

        return recommendations;
    }
}
