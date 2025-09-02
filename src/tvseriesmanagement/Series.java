/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tvseriesmanagement;

import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    // ArrayList to store TV series
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    
    // Main method to run the application
    public static void main(String[] args) {
        Series app = new Series();
        app.runApplication();
    }
    
    // Method to run the main application
    public void runApplication() {
        if (displayWelcomeMessage()) {
            int choice;
            
            do {
                displayMenu();
                System.out.print("Enter your choice (1-6): ");
                
                // Validate input is a number
                while (!scanner.hasNextInt()) {
                    System.out.println("Invalid input! Please enter a number between 1-6.");
                    scanner.next();
                    System.out.print("Enter your choice (1-6): ");
                }
                
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                
                switch (choice) {
                    case 1:
                        CaptureSeries();
                        break;
                    case 2:
                        SearchSeries();
                        break;
                    case 3:
                        UpdateSeries();
                        break;
                    case 4:
                        DeleteSeries();
                        break;
                    case 5:
                        SeriesReport();
                        break;
                    case 6:
                        ExitSeriesApplication();
                        break;
                    default:
                        System.out.println("Invalid choice! Please enter a number between 1-6.");
                }
                
                System.out.println(); // Add empty line for readability
            } while (choice != 6);
        }
    }
    
    // Method to display welcome message (matches screenshot format)
    private boolean displayWelcomeMessage() {
        System.out.println("LATEST SERIES - 2025");
        System.out.println("************************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        
        String input = scanner.nextLine();
        if (input.equals("1")) {
            System.out.println();
            return true;
        } else {
            System.out.println("Exiting application. Goodbye!");
            return false;
        }
    }
    
    // Method to display the main menu (matches screenshot format)
    private void displayMenu() {
        System.out.println("Please select one of the following menu items:");
        System.out.println("(1) Capture a new series");
        System.out.println("(2) Search for a series");
        System.out.println("(3) Update series details");
        System.out.println("(4) Delete a series");
        System.out.println("(5) View series report");
        System.out.println("(6) Exit application");
        
    }
    
    // Method to capture a new series (matches screenshot format)
    public void CaptureSeries() {
        System.out.println("CAPTURE A NEW SERIES");
        System.out.println("*************************");
        
        // Get series ID
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();
        
        // Check if ID already exists
        if (findSeriesById(id) != null) {
            System.out.println("Error: Series with this ID already exists!");
            return;
        }
        
        // Get series name
        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();
        
        // Get age restriction with validation
        String age;
        while (true) {
            System.out.print("Enter the series age restriction: ");
            age = scanner.nextLine();
            
            if (isValidAge(age)) {
                break;
            } else {
                System.out.println("Invalid age restriction! Please enter a number between 2-18.");
            }
        }
        
        // Get number of episodes
        System.out.print("Enter the number of episodes: ");
        String episodes = scanner.nextLine();
        
        // Create new series object and add to list
        SeriesModel newSeries = new SeriesModel(id, name, age, episodes);
        seriesList.add(newSeries);
        
        System.out.println("Series processed successfully!!!");
    }
    
    // Method to search for a series (matches screenshot format)
    public void SearchSeries() {
        System.out.print("Enter the series id to search: ");
        String id = scanner.nextLine();
        
        SeriesModel foundSeries = findSeriesById(id);
        
        if (foundSeries != null) {
            System.out.println("----------------------------------------------");
            System.out.println("SERIES ID: " + foundSeries.Seriesid);
            System.out.println("SERIES NAME: " + foundSeries.SeriesName);
            System.out.println("SERIES AGE RESTRICTION: " + foundSeries.SeriesAge);
            System.out.println("SERIES NUMBER OF EPISODES: " + foundSeries.SeriesNumberOfEpisodes);
            System.out.println("----------------------------------------------");
            
        } else {
            System.out.println("No series found with id: " + id);
        }
    }
    
    // Method to update series details (matches screenshot format)
    public void UpdateSeries() {
        System.out.println("Update series details");
        System.out.println("********************");
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();
        
        SeriesModel seriesToUpdate = findSeriesById(id);
        
        if (seriesToUpdate == null) {
            System.out.println("No series found with id: " + id);
            return;
        }
        
        // Display current details
        System.out.println("Current series details:");
        System.out.println("SERIES ID: " + seriesToUpdate.Seriesid);
        System.out.println("SERIES NAME: " + seriesToUpdate.SeriesName);
        System.out.println("SERIES AGE RESTRICTION: " + seriesToUpdate.SeriesAge);
        System.out.println("SERIES NUMBER OF EPISODES: " + seriesToUpdate.SeriesNumberOfEpisodes);
        System.out.println("--------------------------------------------------");
        
        // Get updated information
        System.out.print("Enter the new series name: ");
        String newName = scanner.nextLine();
        if (!newName.isEmpty()) {
            seriesToUpdate.SeriesName = newName;
        }
        
        // Get updated age restriction with validation
        String newAge;
        while (true) {
            System.out.print("Enter the new series age restriction: ");
            newAge = scanner.nextLine();
            
            if (newAge.isEmpty()) {
                break; // Keep current age
            }
            
            if (isValidAge(newAge)) {
                seriesToUpdate.SeriesAge = newAge;
                break;
            } else {
                System.out.println("Invalid age restriction! Please enter a number between 2-18.");
            }
        }
        
        // Get updated number of episodes
        System.out.print("Enter the new number of episodes: ");
        String newEpisodes = scanner.nextLine();
        if (!newEpisodes.isEmpty()) {
            seriesToUpdate.SeriesNumberOfEpisodes = newEpisodes;
        }
        
        System.out.println("Series details successfully updated!");
    }
    
    // Method to delete a series (matches screenshot format)
    public void DeleteSeries() {
        System.out.println("Delete a series");
        System.out.println("********************");
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();
        
        SeriesModel seriesToDelete = findSeriesById(id);
        
        if (seriesToDelete == null) {
            System.out.println("No series found with id: " + id);
            return;
        }
        
        // Display series details
        System.out.println("SERIES DETAILS:");
        System.out.println("--------------------------------------------------");
        System.out.println("SERIES ID: " + seriesToDelete.Seriesid);
        System.out.println("SERIES NAME: " + seriesToDelete.SeriesName);
        System.out.println("SERIES AGE RESTRICTION: " + seriesToDelete.SeriesAge);
        System.out.println("SERIES NUMBER OF EPISODES: " + seriesToDelete.SeriesNumberOfEpisodes);
        
        // Confirm deletion
        System.out.print("Are you sure you want to delete this series? (yes/no): ");
        String confirmation = scanner.nextLine();
        
        if (confirmation.equalsIgnoreCase("yes")) {
            seriesList.remove(seriesToDelete);
            System.out.println("Series successfully deleted!");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
    
    // Method to display series report (matches screenshot format)
    public void SeriesReport() {
        
        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
            return;
        }
        
        for (SeriesModel series : seriesList) {
            // Format the output to match the screenshot
            String name = series.SeriesName;
            if (name.length() > 10) {
                name = name.substring(0, 7) + "...";
            }
            
            System.out.println("SERIES REPORT");
             System.out.println("--------------------------------------------------");
            System.out.println("SERIES ID: " + series.Seriesid );
            System.out.println("SERIES NAME: " + name);  
            System.out.println("SERIES AGE RESTRICTION: " + series.SeriesAge);  
            System.out.println("NUMBER OF EPISODES: " + series.SeriesNumberOfEpisodes);
            
        }
        
        System.out.println("--------------------------------------------------");
        System.out.println("Total series: " + seriesList.size());
    }
    
    // Method to exit application
    public void ExitSeriesApplication() {
        System.out.println("Thank you for using the TV Series Management System!");
        System.out.println("Goodbye!");
    }
    
    // Helper method to find series by ID
    private SeriesModel findSeriesById(String id) {
        for (SeriesModel series : seriesList) {
            if (series.Seriesid.equals(id)) {
                return series;
            }
        }
        return null;
    }
    
    // Helper method to validate age restriction
    private boolean isValidAge(String age) {
        try {
            int ageValue = Integer.parseInt(age);
            return ageValue >= 2 && ageValue <= 18;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}