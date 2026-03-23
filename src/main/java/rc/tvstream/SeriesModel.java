/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rc.tvstream;

/**
 *
 * @author Student
 */
import java.util.ArrayList;
import java.util.Scanner;

public class SeriesModel {
    private String seriesId;
    private String seriesName;
    private int seriesAge;
    private int numberOfEpisodes;
    
    private static Scanner user = new Scanner(System.in);
    private static ArrayList<SeriesModel> seriesList = new ArrayList<>();
    
    public SeriesModel() {}
    
    public SeriesModel(String id, String name, int age, int episodes) {
        this.seriesId = id;
        this.seriesName = name;
        this.seriesAge = age;
        this.numberOfEpisodes = episodes;
    }
    
    public String getSeriesId() { return seriesId; }
    public String getSeriesName() { return seriesName; }
    public int getSeriesAge() { return seriesAge; }
    public int getNumberOfEpisodes() { return numberOfEpisodes; }
    public void setSeriesAge(int age) { this.seriesAge = age; }
    
    //this is for printing the details
    public void printDetails() {
        System.out.println("ID: " + seriesId);
        System.out.println("Name: " + seriesName);
        System.out.println("Age Restriction: " + seriesAge + "+");
        System.out.println("Episodes: " + numberOfEpisodes);
    }
    
    public void captureNewSeries() {
        
        String id = promptForId();
        if (id.isEmpty()) return;
        
        String name = promptForName();
        if (name.isEmpty()) return;
        
        Integer age = promptForAge();
        if (age == null) return;
        
        Integer episodes = promptForEpisodes();
        if (episodes == null) return;
        
        SeriesModel newSeries = new SeriesModel(id, name, age, episodes);
        seriesList.add(newSeries);
        System.out.println("Series '" + name + "' added successfully!");
    }
    
    
    private String promptForId() {
        System.out.print("Enter the series ID: ");
        String id = user.nextLine().trim();
        if (id.isEmpty()) {
            System.out.println("Error: ID cannot be empty.");
            return null;
        }
        
        for (int i = 0; i < seriesList.size(); i++) {
            if (seriesList.get(i).getSeriesId().equals(id)) {
                System.out.println("Error: Series ID already exists.");
                return null;
            }
        }
        return id;
    }
    
    private String promptForName() {
        System.out.print("Enter the series name: ");
        String name = user.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Error: Name cannot be empty.");
            return null;
        }
        return name;
    }
    
    private Integer promptForAge() {
        System.out.print("Enter the series age restriction (2-18): ");
        String input = user.nextLine().trim();
        
        if (!input.matches("\\d+")) {
            System.out.println("Error: Please enter a valid number.");
            return null;
        }
        
        int age = Integer.parseInt(input);
        if (age >= 2 && age <= 18) {
            return age;
        } else {
            System.out.println("Error: Age must be between 2 and 18.");
            return null;
        }
    }
    
    private Integer promptForEpisodes() {
        System.out.print("Enter the number of episodes: ");
        String input = user.nextLine().trim();
        
        if (!input.matches("\\d+")) {
            System.out.println("Error: Please enter a valid number.");
            return null;
        }
        
        int episodes = Integer.parseInt(input);
        if (episodes > 0) {
            return episodes;
        } else {
            System.out.println("Error: Episodes must be greater than 0.");
            return null;
        }
    }
    
    //this method is for searching a series id
    public SeriesModel searchBySeriesId(String searchId) {
        for (int i = 0; i < seriesList.size(); i++) {
            SeriesModel series = seriesList.get(i);
            if (series.getSeriesId().equalsIgnoreCase(searchId)) {
                return series;
            }
        }
        return null;
    }
    
    //this method is for updating the age restriction
    public void updateAgeRestriction(String id) {
        SeriesModel series = searchBySeriesId(id);
        if (series == null) {
            System.out.println("Series not found.");
            return;
        }
        
        System.out.print("Enter new age restriction (2-18): ");
        String input = user.nextLine().trim();
        
        if (!input.matches("\\d+")) {
            System.out.println("Invalid input.");
            return;
        }
        
        int newAge = Integer.parseInt(input);
        if (newAge >= 2 && newAge <= 18) {
            series.setSeriesAge(newAge);
            System.out.println("Age restriction updated successfully!");
        } else {
            System.out.println("Age must be between 2 and 18.");
        }
    }
    
    public void deleteSeries(String id) {
        SeriesModel toDelete = searchBySeriesId(id);
        if (toDelete == null) {
            System.out.println("Series not found.");
            return;
        }
        
        seriesList.remove(toDelete);
        System.out.println("Series '" + toDelete.getSeriesName() + "' deleted successfully.");
    }
    
    public void printReport() {
        
        if (seriesList.isEmpty()) {
            System.out.println("No series in the database.");
        } else {
            System.out.println("Total series: " + seriesList.size());
            
            for (int i = 0; i < seriesList.size(); i++) {
                System.out.println("Series " + (i + 1));
                seriesList.get(i).printDetails();
            }
        }
    }
}