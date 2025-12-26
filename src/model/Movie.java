package model;

/**
 *
 * @author LENOVO
 */

public class Movie {
    
    // Attribues
    private String id;                // Unique ID for each movie.
    private String title;             // Movie name.
    private String genre;             // Movie category.
    private int year;                 // Release year.
    private int durationMinutes;      // The total duration of the movie.

    
    // Constructor
    public Movie(String id, String title, String genre, int year, 
                 int durationMinutes) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.year = year;
        this.durationMinutes = durationMinutes;

    }
    
    // Getter
    
    public String getId() {
        return id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getGenre() {
        return genre;
    }
    
    public int getYear() {
        return year;
    }
    
    public int getDurationMinutes() {
        return durationMinutes;
    }
    
    
    // Setter
    
    public void setId(String id) {
        this.id = id;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public void setGenre(String genre) {
        this.genre = genre;
    }
    
    public void setYear(int year) {
        this.year = year;
    }
    
    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }
    
}
