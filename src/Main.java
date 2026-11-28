import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static ArrayList<Object> objectsBorrowed = new ArrayList<>();
    public static ArrayList<String> objects = new ArrayList<>();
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
                if (objects.get(i).equals(input)) {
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
    
    public static void main(String[]args) {
        int choice = 1;
        while (choice != 3) {  
            System.out.println("Hello, and welcome to the inventory management system!\nDo you want to 1. Add an item, 2. Search for, then take an item, 3. Exit");
            choice = input.nextInt();
            if (choice == 1) {
                addItem();
            }
            else if (choice == 2) {
                searchItem();
            }
            else if (choice == 3) {
                System.out.println("exitting");
            }
            else {
                System.out.println("Invalid input");
            }
        }
    }
}
