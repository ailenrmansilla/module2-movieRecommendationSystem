import java.util.*;

// program entry
public class Main {
    public static void main(String[] args) {
        // This allows reading an input
        Scanner scanner = new Scanner(System.in);

        // Get user preferences
        System.out.println("Welcome to the Movie Recommender!");
        System.out.print("Enter your preferred genre (or 'any'): ");
        String genre = scanner.nextLine(); // we store the input in a genre variable
        // the input can't be empty
        if (genre.isEmpty()){
            while (genre.isEmpty()){
                System.out.print("Enter your preferred genre (or 'any'): ");
                genre = scanner.nextLine();
            }
        }


        System.out.print("Enter maximum runtime in minutes (or 0 for any): ");
        int maxRuntime = scanner.nextInt();
        scanner.nextLine();
        if (maxRuntime > 300 || maxRuntime < 0){
            while (maxRuntime > 300 || maxRuntime < 0){
                System.out.print("Enter a valid maximum runtine in minutes (or 0 for any): ");
                maxRuntime = scanner.nextInt();
            }
        }

        System.out.print("Enter rating preference (G, PG, PG-13, R, or 'any'): ");
        String rating = scanner.nextLine();
        if (rating.isEmpty()){
            while (rating.isEmpty()){
                System.out.print("Enter a valid rating preference (G, PG, PG-13, R, or 'any'):");
                rating = scanner.nextLine();
            }
        }

        UserPreferences preferences = new UserPreferences(genre, maxRuntime, rating);

         // Load repository from JSON file
        MovieRepository repo = new MovieRepository("movies.json");
        List<Movie> recommended = repo.getMoviesByPreferences(preferences);

        System.out.println("\nRecommended Movies:");
        if (recommended.isEmpty()) {
            System.out.println("Sorry, we couldn't find movies that match your preferences.");
        } else {
            // Print a list of recommended movies based on preferences
            for (Movie movie : recommended) {
                System.out.println("-" + movie);
            }
        }

        scanner.close(); // when we are done reading inputs
}}
