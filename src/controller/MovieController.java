package controller;

/**
 *
 * @author LENOVO
 */


import model.Movie;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.HashSet;
import java.util.Set;


public class MovieController {
    
    //ArrayList 
    private ArrayList<Movie> movieList;           // Stores all movies
    
    // Queue to track recently added movies 
    private Queue<Movie> recentlyAddedQueue;      // Recently added movies
    
    // Constructor - initializes the data structures
    public MovieController() {
        movieList = new ArrayList<Movie>();
        recentlyAddedQueue = new LinkedList<Movie>(); // LinkedList works as Queue
        
        // Hardcoded dummy data for Milestone 1 MVP
        addMovie(new Movie("M001", "The Dark Knight", "Action", 2008, 152));
        addMovie(new Movie("M002", "Inception", "Sci-Fi", 2010, 148));
        addMovie(new Movie("M003", "The Lion King", "Animated", 1994, 88));
        addMovie(new Movie("M004", "Titanic", "Romance", 1997, 195));
        addMovie(new Movie("M005", "Avatar", "Sci-Fi", 2009, 162));
    }
    
    // CREATE - Add a new movie to the list
    // Returns true if added successfully, false if duplicate ID exists
    public boolean addMovie(Movie movie) {
        // Check for duplicate ID
        if (existsById(movie.getId())) {
            return false; // Duplicate found, cannot add
        }
        
        // Add to main list
        movieList.add(movie);
        
        // Add to recently added queue
        recentlyAddedQueue.add(movie);
        
        // Keep only last 5 in queue
        if (recentlyAddedQueue.size() > 5) {
            recentlyAddedQueue.poll(); // Remove oldest
        }
        
        return true; // Successfully added
    }
    
    // READ - Get all movies
    public ArrayList<Movie> getAllMovies() {
        return movieList;
    }
    
    // READ - Get a single movie by ID
    // Returns the movie if found, or null if not found
    public Movie getMovieById(String id) {
        for (Movie movie : movieList) {
            if (movie.getId().equals(id)) {
                return movie; // Found it
            }
        }
        return null; // Not found
    }
    
    // UPDATE - Update an existing movie
    // Returns true if updated, false if movie not found
    public boolean updateMovie(String id, Movie updatedMovie) {
        // Find the movie by ID
        for (int i = 0; i < movieList.size(); i++) {
            if (movieList.get(i).getId().equals(id)) {
                // Update the movie at this position
                movieList.set(i, updatedMovie);
                return true; // Successfully updated
            }
        }
        return false; // Movie not found
    }
    
    // DELETE - Remove a movie by ID
    // Returns true if deleted, false if not found
    public boolean deleteMovie(String id) {
        for (int i = 0; i < movieList.size(); i++) {
            if (movieList.get(i).getId().equals(id)) {
                movieList.remove(i);
                return true; // Successfully deleted
            }
        }
        return false; // Movie not found
    }
    
    // Check if a movie with this ID already exists
    public boolean existsById(String id) {
        for (Movie movie : movieList) {
            if (movie.getId().equals(id)) {
                return true; // Duplicate found
            }
        }
        return false; // No duplicate
    }
    
    // Check if a movie with this title already exists (excluding a specific ID)
    // Used to prevent duplicate titles when editing
    public boolean existsDuplicateTitle(String title, String excludeId) {
        for (Movie movie : movieList) {
            // Skip the movie we're editing
            if (excludeId != null && movie.getId().equals(excludeId)) {
                continue;
            }
            // Check if title matches 
            if (movie.getTitle().equalsIgnoreCase(title)) {
                return true; // Duplicate title found
            }
        }
        return false; // No duplicate title
    }
    
    // Get recently added movies for home 
    public ArrayList<Movie> getRecentlyAddedMovies() {
        return new ArrayList<Movie>(recentlyAddedQueue);
    }
    
    
    // Generate Next Incremental ID
    public String generateNextId() {
        int maxId = 0;
        
        for (Movie movie : movieList) {
            String id = movie.getId();
            // Assuming ID format is "M" followed by digits
            if (id.startsWith("M")) {
                try {
                    int idNum = Integer.parseInt(id.substring(1));
                    if (idNum > maxId) {
                        maxId = idNum;
                    }
                } catch (NumberFormatException e) {
                    // Ignore malformed IDs
                }
            }
        }
        
        // Return next ID formatted with leading zeros if desired, or simple concatenation
        // Using %03d for 3 digits padding (e.g. M006) matching current dummy data
        return String.format("M%03d", maxId + 1);
    }
    
    
    // ========== DASHBOARD STATISTICS METHODS ==========
    
    // Get total count of movies
    public int getTotalMovieCount() {
        return movieList.size();
    }
    
    // Get number of unique genres using HashSet
    public int getUniqueGenreCount() {
        Set<String> genres = new HashSet<String>();
        for (Movie movie : movieList) {
            genres.add(movie.getGenre());
        }
        return genres.size();
    }
    
    // Get average duration of all movies
    public double getAverageDuration() {
        if (movieList.isEmpty()) {
            return 0.0;
        }
        
        int totalDuration = 0;
        for (Movie movie : movieList) {
            totalDuration += movie.getDurationMinutes();
        }
        return (double) totalDuration / movieList.size();
    }
    
    // Get recently added movies as formatted string (for TextArea)
    public String getRecentlyAddedAsString() {
        ArrayList<Movie> recent = getRecentlyAddedMovies();
        
        if (recent.isEmpty()) {
            return "No movies added yet.";
        }
        
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < recent.size(); i++) {
            sb.append(recent.get(i).getTitle());
            if (i < recent.size() - 1) {
                sb.append("\n"); // New line between movies
            }
        }
        return sb.toString();
    }
}
