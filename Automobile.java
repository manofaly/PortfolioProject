/* This is a car inventory program. The program takes inputs of car information 
to be added to inventory (like vin, make model, ..). It also enables displaying
this information, updating information, or removing a car from inventory. */

import java.util.ArrayList;
import java.util.Arrays; 
import java.util.List;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

// Default constructor
public class Automobile {
    private String vin;
    private String make;
    private String model;
    private String color;
    private int year;
    private int mileage;
    
    // Creating an inventory list to store vehicles
    private static ArrayList<Automobile> inventory = new ArrayList<>();

    private static Scanner scanner = new Scanner(System.in);
    
    
    // Parameterized Constructor
    public Automobile(String vin, String make, String model, String color, int year, int mileage) {
        this.vin = vin;
        this.make = make;
        this.model = model;
        this.color = color;
        this.year = year;
        this.mileage = mileage;
    }
    
    public String getVinNumber() {
        // A getter method to return vin number
        return vin;
    }

    public String getMake() {
        // A getter method to return vehicle make
        return make;
    }

    public String getModel() {
        // A getter method to return vehicle model
        return model;
    }

    public String getColor() {
        // A getter method to return vehicle color
        return color;
    }

    public int getYear() {
        // A getter method to return vehicle year
        return year;
    }

    public int getMileage() {
        // A getter method to return vehicle mileage
        return mileage;
    }

    // Setters
    public void setVinNumber(String new_vin) {
        // A setter method to set vin number
        if (!new_vin.isEmpty()) {                            
            this.vin = new_vin;
            System.out.println("Vin updated successfully.");
        } else {                                                 // If empty input received
            System.out.println("Error. New vin can not be empty.");
        }
    }


    public void setMake(String new_make) {
        // A setter method to set make
        if (!new_make.isEmpty()) {                            
            this.make = new_make;
            System.out.println("Make updated successfully.");
        } else {                                          // If empty input received
            System.out.println("New make can not be empty.");
        }
    }

    public void setModel(String new_model) {
        // A setter method to set model
        if (!new_model.isEmpty()) {
            this.model = new_model;
            System.out.println("Model updated successfully.");
        } else {                                          // If empty input received
            System.out.println("New model can not be empty.");
        }                                        // If empty input received
    }

    public void setColor(String new_color) {
        // A setter method to set color
        if (!new_color.isEmpty()) {
            this.color = new_color;
            System.out.println("Color updated successfully.");
        }
        else {                                      // If empty input received
            System.out.println("New color can not be empty.");
        }
    } 

    public void setYear(int new_year) {
        // A setter method to set year
        if (new_year <= 0) {
            System.out.println("New year can not be less than 0.");
        }
        else {
            this.year = new_year;
            System.out.println("Year updated successfully.");
        }
    }

    public void setMileage(int new_mileage) {
        // A setter method to set mileage
        if (new_mileage <= 0) {
            System.out.println("New mileage can not be less than 0.");
        }
        else {
            this.mileage = new_mileage;
             System.out.println("Mileage updated successfully.");
        }
    }

    public static void addNewVehicle() {
        // A method to add a new vehicle. The method takes vehicle attibutes as user-inputs
        boolean input = true;
        System.out.println("This method helps you add a new vehicle to inventory. Please provide details below.");
        while (input) {
            try {
                String vin = "";
                while (vin.isEmpty()) {         
                    System.out.print("Vin number: ");
                    vin = scanner.nextLine();
                    if (vin.isEmpty()) {                     // If received input is empty
                        System.out.println("Vin number cannot be empty. Please try again.");
                    }
                }

                String make = "";
                while (make.isEmpty()) {
                    System.out.print("Make: ");
                    make = scanner.nextLine();
                    if (make.isEmpty()) {                   // If received input is empty
                        System.out.println("Make cannot be empty. Please try again.");
                    }
                }

                
                String model = "";
                while (model.isEmpty()) {
                    System.out.print("Model: ");
                    model = scanner.nextLine();
                    if (model.isEmpty()) {                  // If received input is empty
                        System.out.println("Model cannot be empty. Please try again.");
                    }
                }
                
                String color = "";
                while (color.isEmpty()) {
                    System.out.print("Color: ");
                    color = scanner.nextLine();
                    if (color.isEmpty()) {                         // If received input is empty
                        System.out.println("Color cannot be empty. Please try again.");
                    }
                }
                
                int year = 0;
                while (true) {
                    try {
                        System.out.print("Vehicle year: ");
                        String yearInput = scanner.nextLine();
                        if (yearInput.isEmpty()) {                 // If received input is empty
                            System.out.println("Year cannot be empty. Please try again.");
                            continue;
                        }
                        year = Integer.parseInt(yearInput);
                        break;
                    } catch (NumberFormatException e) {              // If received input is not a valid number     
                        System.out.println("Year must be a number. Please try again.");
                    }
                }
                
                int mileage = 0;
                while (true) {
                    try {
                        System.out.print("Mileage: ");
                        String mileageInput = scanner.nextLine();
                        if (mileageInput.isEmpty()) {                     // If received input is empty
                            System.out.println("Mileage cannot be empty. Please try again.");
                            continue;
                        }
                        mileage = Integer.parseInt(mileageInput);
                        break;
                    } catch (NumberFormatException e) {                 // If received input is not a valid number
                        System.out.println("Mileage must be a number. Please try again");
                    }
                }
                
                // Calling the class with parameterized constructor
                Automobile car = new Automobile(vin, make, model, color, year, mileage);
                inventory.add(car);               // Adding new object to inventory
                System.out.println("New vehicle added successfully!");
                listVehiclInfo();
                System.out.println("=======================================");
                break;
                
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage() + "Please try again.");
            }
        }
        
    }
    
    public static String[] listVehiclInfo() {
        // A method to list all inventory vehicles as a string array

        System.out.println("This method displays all vehicles in inventory.");
        
        if (inventory.isEmpty()) {
            System.out.println("No vehicles now in inventory. Please try again later.");
            return new String[0];
        }
        String[] vehicleStrings = new String[inventory.size()];
        for (int i = 0; i < inventory.size(); i++) {    // Looping through inventory list
            Automobile car = inventory.get(i);   
            String vehicleInfo = String.format("%d. %s %d %s %s - %d miles.", 
            (i + 1), car.getColor(), car.getYear(), car.getMake(), 
            car.getModel(), car.getMileage());    // formatting vehicle information to string
        
            vehicleStrings[i] = vehicleInfo;  // Store the string in array
            System.out.println(vehicleInfo);
        }
        printToFile(vehicleStrings);                // Ask user if he wants to write information to file
        return vehicleStrings;       // The method retruns the string array

    }
    
    
    public static void removeVehicle() {
        // A method to remove a vehicle from inventory given its number as a user-input
        try {
            listVehiclInfo();
            
            if (inventory.isEmpty()) {
                return;
            }
            
            System.out.print("\nEnter vehicle number to remove: ");
            int index = Integer.parseInt(scanner.nextLine()) - 1;
            
            if (index >= 0 && index < inventory.size()) {
                Automobile removed = inventory.remove(index);
                System.out.println("Vehicle Removed successfully.");
            } else {
                System.out.println("Error: Invalid vehicle number!");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    

    public static void updateVehicle() {
        // A method to update vehicle information. Takes the new information as user-inputs
        System.out.println("This method helps you update vehicle information.");
        try {
            
            if (inventory.isEmpty()) {
                System.out.println("Inventory empty. Please try again later.");
                return;
            }
            System.out.print("Enter vehicle number to update: ");
            int index = Integer.parseInt(scanner.nextLine()) - 1;

            if (index < 0 || index >= inventory.size()) {
                System.out.println("Vehicle number invalid. Please try again.");
                return;
            }
            
            Automobile car = inventory.get(index);
            String options = """ 
                Please select the number of the information you want to update:
                  1. Update Vin
                  2. Update Make
                  3. Update Model
                  4. Update Color
                  5. Update Year
                  6. Update Mileage 
                Your option:  """;
            System.out.print(options);
            
            String choice = scanner.nextLine(); 
            List<String> valid_choices = Arrays.asList("1", "2", "3", "4", "5", "6"); 
            
            if (!valid_choices.contains(choice)) {
                System.out.println("Invalid choice. Please select a number from 1 to 6");
                return;
            }

            else if (choice.equals("1")) {
                System.out.print("Please enter new vin number: ");
                String new_vin = scanner.nextLine(); 
                car.setVinNumber(new_vin);
                System.out.println("=======================================");
            }

            else if (choice.equals("2")) {
                System.out.print("Please enter new make: ");
                String new_make = scanner.nextLine(); 
                car.setMake(new_make);
                System.out.println("=======================================");
            }

            else if (choice.equals("3")) {
                System.out.print("Please enter new model: ");
                String new_model = scanner.nextLine(); 
                car.setModel(new_model);
                System.out.println("=======================================");
            }

            else if (choice.equals("4")) {
                System.out.print("Please enter new color: ");
                String new_color = scanner.nextLine(); 
                car.setColor(new_color);
                System.out.println("=======================================");
            }

            else if (choice.equals("5")) {
                System.out.print("Please enter new year: ");
                int new_year = Integer.parseInt(scanner.nextLine()); 
                car.setYear(new_year);
                System.out.println("=======================================");
            }
            
            else if (choice.equals("6")) {
                System.out.print("Please enter new mileage: ");
                int new_mileage = Integer.parseInt(scanner.nextLine());
                car.setMileage(new_mileage);
                System.out.println("=======================================");
            }
            listVehiclInfo();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + " .Please try again.");
            System.out.println("=======================================");
        }
    }

    public static void printToFile(String[] vehicleArray) {
        // A method to print invenory information to a file if user confirms

        System.out.print("Do you want to print the information to a file? (select Y or N): ");
        String response = scanner.nextLine().trim().toUpperCase();        // Trim input and convert to Uppercase
        
        if (response.equals("Y")) {
            String filePath = "C:\\Users\\new user\\Desktop\\coding\\java\\info.txt";
            try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
                writer.println("VEHICLE INVENTORY INFORMATION ");
                writer.println("================================");
                writer.println("Total vehicles: " + vehicleArray.length);
                writer.println();

                for (String vehicle : vehicleArray) {
                    writer.println(vehicle);
                }
                System.out.println("Information stored at: " + filePath);
                
            } catch (IOException e) {
                System.out.println("Error writing to file: " + e.getMessage());
                System.out.println("Please confirm that the selected path exists.");
            }
        } else {
            System.out.println("You selected No. File will not be printed.");
        }
    }
    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\nWelcome to our vehicle inventory.");
            System.out.println("\nPlease select one of the following options:");

            System.out.println(" 1. Add New Vehicle");
            System.out.println(" 2. List All Vehicles");
            System.out.println(" 3. Update a Vehicle");
            System.out.println(" 4. Remove a Vehicle");
            System.out.println(" 5. Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addNewVehicle();
                    break;
                case "2":
                    listVehiclInfo();
                    break;
                case "3":
                    updateVehicle();
                    break;
                case "4":
                    removeVehicle();
                    break;
                case "5":
                    running = false;
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
    }
}

}
