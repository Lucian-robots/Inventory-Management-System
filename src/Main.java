import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static ArrayList<Object> objectsBorrowed = new ArrayList<>();
    public static ArrayList<String> objects = new ArrayList<>();
    public static ArrayList<Object> products = new ArrayList<>();
    public static String object = "";
    public static Scanner input = new Scanner(System.in);
    
    public static void addItem() {
        Scanner scanner = new Scanner(System.in);   
        /*
        System.out.println("What item will you add: ");
        String object = input.nextLine();
        System.out.println("What is your name: ");
        String name = input.nextLine();
        Object object = new Object(name, object);
        */
        System.out.println("what pbject are you adding: ");
        //objects.add(scanner.nextLine());
        String object = scanner.nextLine();
        objects.add(object);
    }

    public static void searchItem() {
        if (objects.size() > 0) {
            Scanner scanner = new Scanner(System.in);
            System.out.println("What item do you want to search for: ");
            String input = scanner.nextLine();
            for (int i = 0; i < objects.size(); i++) {
                if (!((objects.get(i).toLowerCase())/*makes both lowercase */.equals(input.toLowerCase()))) {
                    System.out.println("Item did not match");
                    
                }
                else {
                    System.out.println(input+" is in database. Do you want to take it out? 1. Yes, 2. No");
                    int tesNo = scanner.nextInt();
                    if (tesNo == 1) {
                        takeItemSearch(i);
                    } 
                    else { 
                        System.out.println("alr");
                    }
                }
                
            }
        }
        else {
            System.out.println("There are no objects to search for");
        }
       
    }
    public static void takeItemSearch(int index) {
        System.out.println("What is your name: ");
        String name = input.nextLine();
        String object = objects.get(index);
        Object takenObject = new Object(name, object);
        objectsBorrowed.add(takenObject);
        objects.remove(index);
    } 



    // add the business items here:
    public static void addItemBus() {

    }
    public static void changePriceBus() {
        if (products.size() > 0) {
            System.out.println("The current products are: " +products+ "\nWhat object are you changing the price of: ");
            String objectToChange = input.nextLine();
            for (int i = 0; i < products.size(); i++) {
                if (objectToChange.toLowerCase().equals(products.get(i).getObject())) {
                    System.out.println("Object was found: " + products.get(i) + ". What will the new price be: ");
                    products.get(i).changePrice(input.nextInt());
                }
                else {
                    System.out.println(".");
                }
            }
            System.out.println("Price was changed succesfully");
        }
        else {
            System.out.println("There are no products in the system.");

        }
    }


    // main code here
    public static void main(String[]args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Do you want to 1. Track objects for robotics, 2. Track pricing and inventory of products for business, 3. Expense tracking");
        int input = scanner.nextInt();
        if (input == 1) {
            int choice = 1;
            while (choice != 3) {  
                System.out.println("Hello, and welcome to the inventory management system!\nDo you want to 1. Add an item, 2. Search for, then take an item, 3. See inventory or borrowed items inventory,  4. Exit");
                choice = scanner.nextInt();
                if (choice == 1) {
                    addItem();
                }
                else if (choice == 2) {
                    searchItem();
                }
                else if (choice == 3) {
                    System.out.println("Search in the items list or the borrowed items list? 1. Items, 2. Borrowed Items");
                    int items = scanner.nextInt();
                    if (items == 1) {
                        System.out.println("Items in list are: " + objects);
                    }
                    else {
                        System.out.println("Borrowed items are: " + objectsBorrowed);
                    }
                }
                else if (choice == 4) {
                    System.out.println("exitting");
                }
                else {
                    System.out.println("Invalid input");
                }
            }
        }
        else if (input == 2) {

        }   
    }
}
