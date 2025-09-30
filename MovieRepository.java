import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// MovieRepository loads movies from a JSON file (movies.json)

public class MovieRepository {
    private List<Movie> movies;

    public MovieRepository(String filePath) {
        movies = new ArrayList<>();
        loadMoviesFromJson(filePath);
    }

    // method to read the movies.json file and create Movie objects.
    private void loadMoviesFromJson(String filePath) {
        StringBuilder json = new StringBuilder();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                json.append(line.trim());
            }
        } catch (IOException e) {
            System.out.println("Error reading JSON file: " + e.getMessage());
            return;
        }

        // Remove "[]" from around the JSON array
        String content = json.toString();
        content = content.substring(1, content.length() - 1);
        // Split into movie objects using "{}" as separator
        String[] movieObjects = content.split("\\},\\{");

        for (String obj : movieObjects) {
            // Clean up curly braces
            obj = obj.replace("{", "").replace("}", "");

            // Split into fields
            String[] fields = obj.split(",");
            String title = "";
            String genre = "";
            int runtime = 0;
            String rating = "";

            for (String field : fields) {
                String[] keyValue = field.split(":");

                String key = keyValue[0].replace("\"", "").trim();
                String value = keyValue[1].replace("\"", "").trim();

                switch (key) {
                    case "title":
                        title = value;
                        break;
                    case "genre":
                        genre = value;
                        break;
                    case "runtime":
                        runtime = Integer.parseInt(value);
                        break;
                    case "rating":
                        rating = value;
                        break;
                }
            }

            // Add new Movie (language fixed to "English" here)
            movies.add(new Movie(title, genre, runtime, rating));
        }
    }

    // Returns a list of movies that match the user's preferences.
    // Scoring system used here: +1 point for each matching preference.

    public List<Movie> getMoviesByPreferences(UserPreferences preferences) {
        List<Movie> bestMatches = new ArrayList<>();
        int bestScore = -1;

        for (Movie movie : movies) {
            int score = 0;

            if (preferences.getPreferredGenre().equalsIgnoreCase("any") ||
                movie.getGenre().equalsIgnoreCase(preferences.getPreferredGenre())) {
                score++;
            }
            if (preferences.getMaxRuntime() == 0 || movie.getRuntime() <= preferences.getMaxRuntime()) {
                score++;
            }
            if (preferences.getRatingPreference().equalsIgnoreCase("any") ||
                movie.getRating().equalsIgnoreCase(preferences.getRatingPreference())) {
                score++;
            }

            // we keep in the list only movies with the highest score
            if (score > bestScore) {
                bestMatches.clear();
                bestMatches.add(movie);
                bestScore = score;
            } else if (score == bestScore) {
                bestMatches.add(movie);
            }
        }

        return bestMatches;
    }
}
