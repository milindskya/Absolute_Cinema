package controller;

/**
 *
 * @author LENOVO
 */

import model.Movie;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class MovieController {

    private ArrayList<Movie> movieList;
    

    // Custom Queue (MovieQueue.java)
    private MovieQueue recentlyAddedQueue;

    // Custom Stack (MovieStack.java)
    private MovieStack deletedStack;
    
    //Stores no of ticket sold
    private int ticketsSold;


    public MovieController() {
        movieList = new ArrayList<Movie>();
        recentlyAddedQueue = new MovieQueue(5);
        deletedStack = new MovieStack(100);
        ticketsSold = 0;


        addMovie(new Movie("M001", "The Dark Knight", "Action", 2008, 152));
        addMovie(new Movie("M002", "Inception", "Sci-Fi", 2010, 148));
        addMovie(new Movie("M003", "The Lion King", "Animated", 1994, 88));
        addMovie(new Movie("M004", "Titanic", "Romance", 1997, 195));
        addMovie(new Movie("M005", "Avatar", "Sci-Fi", 2009, 162));
    }

    // Create
    public boolean addMovie(Movie movie) {
        if (movie == null) {
            return false;
        }

        if (existsById(movie.getId())) {
            return false;
        }

        movieList.add(movie);

        if (recentlyAddedQueue.isFull()) {
            recentlyAddedQueue.dequeue();
        }
        recentlyAddedQueue.enqueue(movie);

        return true;
    }

    // Read
    public ArrayList<Movie> getAllMovies() {
        return movieList;
    }

    public Movie getMovieById(String id) {
        if (id == null) return null;

        for (int i = 0; i < movieList.size(); i++) {
            Movie movie = movieList.get(i);
            if (movie.getId().equals(id)) {
                return movie;
            }
        }
        return null;
    }

    // UPDATE
    public boolean updateMovie(String id, String title, String genre, int year, int duration) {
        Movie movie = getMovieById(id);
        if (movie == null) {
            return false;
        }

        movie.setTitle(title);
        movie.setGenre(genre);
        movie.setYear(year);
        movie.setDurationMinutes(duration);

        return true;
    }

    // EditPopUp (updateMovie(id, Movie))
    public boolean updateMovie(String id, Movie updatedMovie) {
        if (updatedMovie == null) {
            return false;
        }

        return updateMovie(
                id,
                updatedMovie.getTitle(),
                updatedMovie.getGenre(),
                updatedMovie.getYear(),
                updatedMovie.getDurationMinutes()
        );
    }

    // Delete (Stroes the deleted data in a stack for undo delete feature)
    public boolean deleteMovie(String id) {
        Movie movie = getMovieById(id);
        if (movie == null) {
            return false;
        }

        deletedStack.push(movie);
        movieList.remove(movie);

        return true;
    }

    // Undo Delete
    public boolean undoLastDelete() {
        Movie movie = deletedStack.pop();

        if (movie == null) {
            return false;
        }

        movieList.add(movie);

        if (recentlyAddedQueue.isFull()) {
            recentlyAddedQueue.dequeue();
        }
        recentlyAddedQueue.enqueue(movie);

        return true;
    }

    // Duplicate checks
    public boolean existsById(String id) {
        if (id == null) return false;

        for (int i = 0; i < movieList.size(); i++) {
            Movie movie = movieList.get(i);
            if (movie.getId().equalsIgnoreCase(id)) {
                return true;
            }
        }
        return false;
    }

    public boolean existsDuplicateTitle(String title, String excludeId) {
        if (title == null) return false;

        for (int i = 0; i < movieList.size(); i++) {
            Movie movie = movieList.get(i);

            if (excludeId != null && movie.getId().equals(excludeId)) {
                continue;
            }

            if (movie.getTitle().equalsIgnoreCase(title)) {
                return true;
            }
        }
        return false;
    }

    // Recently Added
    public ArrayList<Movie> getRecentlyAddedMovies() {
        return recentlyAddedQueue.toList();
    }

    // Generate next ID
    public String generateNextId() {
        int max = 0;

        for (int i = 0; i < movieList.size(); i++) {
            Movie movie = movieList.get(i);
            String id = movie.getId();

            if (id != null && id.startsWith("M")) {
                try {
                    int num = Integer.parseInt(id.substring(1));
                    if (num > max) {
                        max = num;
                    }
                } catch (NumberFormatException e) {
                }
            }
        }

        int next = max + 1;
        return String.format("M%03d", next);
    }

    // Dashboard stats
    public int getTotalMovies() {
        return movieList.size();
    }

    public int getUniqueGenresCount() {
        Set<String> genres = new HashSet<String>();

        for (int i = 0; i < movieList.size(); i++) {
            Movie movie = movieList.get(i);
            genres.add(movie.getGenre());
        }

        return genres.size();
    }

    public double getAverageDuration() {
        if (movieList.isEmpty()) {
            return 0;
        }

        int total = 0;
        for (int i = 0; i < movieList.size(); i++) {
            total += movieList.get(i).getDurationMinutes();
        }

        return (double) total / movieList.size();
    }

    public String getRecentlyAddedMoviesAsString() {
        ArrayList<Movie> recent = getRecentlyAddedMovies();

        if (recent.isEmpty()) {
            return "No movies added yet.";
        }

        String output = "";
        for (int i = 0; i < recent.size(); i++) {
            output = output + recent.get(i).getTitle();
            if (i < recent.size() - 1) {
                output = output + "\n";
            }
        }

        return output;
    }

    // Sorting Release Date(Latest Release)
    public void sortByLatestRelease() {
        int n = movieList.size();

        for (int i = 0; i < n - 1; i++) {
            int maxIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (movieList.get(j).getYear() > movieList.get(maxIndex).getYear()) {
                    maxIndex = j;
                }
            }

            if (maxIndex != i) {
                Movie temp = movieList.get(i);
                movieList.set(i, movieList.get(maxIndex));
                movieList.set(maxIndex, temp);
            }
        }
    }

    // Sorting Duration(Desc)
    public void sortByDuration() {
        int n = movieList.size();

        for (int i = 1; i < n; i++) {
            Movie key = movieList.get(i);
            int j = i - 1;

            while (j >= 0 && movieList.get(j).getDurationMinutes() < key.getDurationMinutes()) {
                movieList.set(j + 1, movieList.get(j));
                j = j - 1;
            }

            movieList.set(j + 1, key);
        }
    }

    // Search
    public Movie binarySearchByTitle(String title) {
        if (title == null) {
            return null;
        }

        ArrayList<Movie> sorted = new ArrayList<Movie>();
        for (int i = 0; i < movieList.size(); i++) {
            sorted.add(movieList.get(i));
        }

        // Insertion sort by title A-Z
        for (int i = 1; i < sorted.size(); i++) {
            Movie key = sorted.get(i);
            int j = i - 1;

            while (j >= 0 && sorted.get(j).getTitle().compareToIgnoreCase(key.getTitle()) > 0) {
                sorted.set(j + 1, sorted.get(j));
                j--;
            }
            sorted.set(j + 1, key);
        }

        int low = 0;
        int high = sorted.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            Movie midMovie = sorted.get(mid);

            int comp = midMovie.getTitle().compareToIgnoreCase(title);

            if (comp == 0) {
                return midMovie;
            } else if (comp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return null;
    }

    
    public int getTotalMovieCount() {
        return getTotalMovies();
    }

    public int getUniqueGenreCount() {
        return getUniqueGenresCount();
    }

    public String getRecentlyAddedAsString() {
        return getRecentlyAddedMoviesAsString();
    }
    
    //Tickets sold
    public void sellTicket() {
        ticketsSold++;
    }

    public int getTicketsSold() {
        return ticketsSold;
    }


    //Stack (for Undo Delete)
    class MovieStack {
        private model.Movie[] stack;
        private int top;

        public MovieStack(int size) {
            stack = new model.Movie[size];
            top = -1;
        }

        public boolean push(model.Movie movie) {
            if (top == stack.length - 1) {
                return false;
            }
            top++;
            stack[top] = movie;
            return true;
        }

        public model.Movie pop() {
            if (top == -1) {
                return null;
            }
            model.Movie movie = stack[top];
            stack[top] = null;
            top--;
            return movie;
        }

        public boolean isEmpty() {
            return top == -1;
        }
    }


    // Queue (Recently Added)
    class MovieQueue {
        private model.Movie[] queue;
        private int front;
        private int rear;
        private int count;

        public MovieQueue(int size) {
            queue = new model.Movie[size];
            front = 0;
            rear = -1;
            count = 0;
        }

        public boolean enqueue(model.Movie movie) {
            if (isFull()) {
                return false;
            }
            rear = (rear + 1) % queue.length;
            queue[rear] = movie;
            count++;
            return true;
        }

        public model.Movie dequeue() {
            if (isEmpty()) {
                return null;
            }
            model.Movie movie = queue[front];
            queue[front] = null;
            front = (front + 1) % queue.length;
            count--;
            return movie;
        }

        public boolean isEmpty() {
            return count == 0;
        }

        public boolean isFull() {
            return count == queue.length;
        }

        public java.util.ArrayList<model.Movie> toList() {
            java.util.ArrayList<model.Movie> list = new java.util.ArrayList<model.Movie>();

            int index = front;
            for (int i = 0; i < count; i++) {
                list.add(queue[index]);
                index = (index + 1) % queue.length;
            }

            return list;
        }
    }


}

