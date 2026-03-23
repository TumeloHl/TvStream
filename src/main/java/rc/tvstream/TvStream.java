/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package rc.tvstream;

/**
 *
 * @author Student
 */
//This is to import scanner
import java.util.Scanner;

public class TvStream {
    static Scanner user = new Scanner(System.in);
    static SeriesModel seriesManager = new SeriesModel();
    
    //this is the main method
    public static void main(String[] args) {
        showLaunchMenu();
    }
    
    //this method is for launching the menu
    public static void showLaunchMenu() {
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String input = user.nextLine().trim();
        
        if (input.equals("1")) {
            showMainMenu();
        } else {
            System.out.println("Exiting application...");
        }
    }
    
    //this method is for showing the menu
    public static void showMainMenu() {
        System.out.println("(1) Capture a new series");
        System.out.println("(2) Search for a series");
        System.out.println("(3) Update series age restriction");
        System.out.println("(4) Delete a series");
        System.out.println("(5) Print series report - 2025");
        System.out.println("(6) Exit Application");
        System.out.print("Enter your choice: ");
        
        handleMenuChoice();
    }
    //this method is for handling the menu user choice
    public static void handleMenuChoice() {
        String choice = user.nextLine().trim();
        
        if (choice.equals("1")) {
            seriesManager.captureNewSeries();
        } else if (choice.equals("2")) {
            System.out.print("Enter Series ID to search: ");
            String searchId = user.nextLine();
            SeriesModel found = seriesManager.searchBySeriesId(searchId);
            if (found != null) {
                System.out.println("Series Found:");
                found.printDetails();
            } else {
                System.out.println("Series not found with ID: " + searchId);
            }
        } else if (choice.equals("3")) {
            System.out.print("Enter Series ID to update: ");
            String updateId = user.nextLine();
            seriesManager.updateAgeRestriction(updateId);
        } else if (choice.equals("4")) {
            System.out.print("Enter Series ID to delete: ");
            String deleteId = user.nextLine();
            seriesManager.deleteSeries(deleteId);
        } else if (choice.equals("5")) {
            seriesManager.printReport();
        } else if (choice.equals("6")) {
            System.out.println("Thank you for using TV Stream. Goodbye!");
            return;
        } else {
            System.out.println("Invalid option. Please enter 1-6.");
        }
        
        askToLaunchAgain();
    }
    
    //this method is for launching the menu again to the user after his or her choice
    public static void askToLaunchAgain() {
        System.out.print("\nEnter (1) to launch menu again or any other key to exit: ");
        String input = user.nextLine().trim();
        
        if (input.equals("1")) {
            showMainMenu();
        } else {
            System.out.println("Exiting application...");
        }
    }
}