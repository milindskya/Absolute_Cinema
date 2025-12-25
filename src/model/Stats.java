package model;


public class Stats {
    
    // Statistics attributes for the dashboard
    private int totalMovies;          // Total number of movies in the system
    private int totalGenres;          // Number of unique genres
    private double averageDuration;   // Average duration of all movies
    private int latestYear;           // Most recent movie year
    private int oldestYear;           // Oldest movie year
    
    // Constructor
    public Stats(int totalMovies, int totalGenres, double averageDuration, 
                 int latestYear, int oldestYear) {
        this.totalMovies = totalMovies;
        this.totalGenres = totalGenres;
        this.averageDuration = averageDuration;
        this.latestYear = latestYear;
        this.oldestYear = oldestYear;
    }
    
    // Getter
    
    public int getTotalMovies() {
        return totalMovies;
    }
    
    public int getTotalGenres() {
        return totalGenres;
    }
    
    public double getAverageDuration() {
        return averageDuration;
    }
    
    public int getLatestYear() {
        return latestYear;
    }
    
    public int getOldestYear() {
        return oldestYear;
    }
    
    // Setter
    
    public void setTotalMovies(int totalMovies) {
        this.totalMovies = totalMovies;
    }
    
    public void setTotalGenres(int totalGenres) {
        this.totalGenres = totalGenres;
    }
    
    public void setAverageDuration(double averageDuration) {
        this.averageDuration = averageDuration;
    }
    
    public void setLatestYear(int latestYear) {
        this.latestYear = latestYear;
    }
    
    public void setOldestYear(int oldestYear) {
        this.oldestYear = oldestYear;
    }
}
