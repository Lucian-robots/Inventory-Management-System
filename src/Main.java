import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static ArrayList<Object> objectsBorrowed = new ArrayList<>();
    public static ArrayList<String> objects = new ArrayList<>();
    public static ArrayList<Object> products = new ArrayList<>();
    public static ArrayList<expenses> expenses = new ArrayList<>();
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
        input.nextLine(); // use this to fix null

        System.out.println("Enter the name of the product: ");
        String product = input.nextLine();

        System.out.println("Enter price of the product: ");
        int price = input.nextInt();

        Object item = new Object(product, price);
        products.add(item);
    }

    public static void changePriceBus() {
        //System.out.println("Producstsasd are: " + products);
       
        if (!(products.isEmpty())) {  
            input.nextLine();
            System.out.println("The current products are: " +products+ "\nWhat object are you changing the price of: ");
            String objectToChange = input.nextLine();
            
            for (int i = 0; i < products.size(); i++) {
                System.out.println("Item to look for: " + objectToChange);
                System.out.println("item found: " + products.get(i).getObject());
                if (objectToChange.trim().equalsIgnoreCase(products.get(i).getObject().trim())) {
                    System.out.println("Object was found: " + products.get(i) + ". What will the new price be: ");
                    int newPrice = input.nextInt();
                    products.get(i).changePrice(newPrice);
                }
                else {
                    System.out.println("item not found 0/"+i);
                }
            } 
            System.out.println("Price was changed succesfully");
        }
        else {
            System.out.println("There are no products in the system.");
        }
    }

    public static void expensesDriver() {
        Scanner scanner = new Scanner(System.in);
        int choice = 1;
        while (choice != 5) {
            System.out.println("1. Add expense, 2. View expenses, 3. View totals, 4. Edit/delete, 5. Save and exit.");
            choice = input.nextInt();
            // make a new expense
            if (choice == 1) {
                System.out.println("What was the expense: ");
                int price = scanner.nextInt();
                System.out.println("Add a desc or click enter to not add one");
                String desc = scanner.nextLine();
                expenses e1 = new expenses(price, desc);
                expenses.add(e1);
            }
            // look at expenses
            else if (choice == 2) {
                System.out.println("Expenses: " + expenses);
            }
            // calculate total
            else if (choice == 3) {
                int total = 0;
                System.out.println("calculating total:");
                for (int i = 0; i < expenses.size(); i++) {
                    total= total + expenses.get(i).getExpense();
                }
                System.out.println("Total expenses: " + total); // total of all the expenses
            }
            // change expense price
            else if (choice == 4) {
                System.out.println("Do you want to edit or delete an expense 1. Edit, 2. Delete");
                int editDelete = scanner.nextInt();
                if (editDelete == 1) {
                    System.out.println("The expenses are " + expenses);
                    System.out.println("Which one do you want to change? 1-"+expenses.size());
                    int numExpense = scanner.nextInt();
                    numExpense -=1;
                    System.out.println("Do you want to change the desc. or amount of money? 1. Description, 2. Amount of money ");
                    int choice1 = scanner.nextInt();
                    if (choice1 == 1) {
                        System.out.println("Enter the new description: ");
                        String newDesc = scanner.nextLine();
                    }
                    else {
                        System.out.println("Enter the new amount of money, old amount was "+ expenses.get(numExpense));
                        int newAmount = scanner.nextInt();
                        expenses.get(numExpense).changeExpense(newAmount);
                    }
                }
                else {
                    System.out.println("Which expense do you want to get rid of: " + expenses);
                    System.out.println("Which one do you want to change? 1-"+expenses.size());
                    int index = scanner.nextInt();
                    // index starts at 0, so remove 1
                    index -=1;
                    expenses.remove(index);
                    // remove the thing
                }
            }
            // save and write to a .txt file
            else if (choice == 5) {
                // read and write to a file 
                System.out.println("Do you want to ");
            }
        }
    }




    // main code here 
    public static void main(String[]args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Do you want to 1. Track objects for robotics, 2. Track pricing and inventory of products for business, 3. Expense tracking");
        int input = scanner.nextInt();
        if (input == 1) {
            int choice = 1;
            while (choice != 4) {  
                System.out.println("Hello, and welcome to the inventory management system!\nDo you want to 1. Add an item, 2. Search for, then take an item, 3. See inventory or borrowed items inventory,  4. Exit");
                choice = scanner.nextInt();
                if (choice == 1) {
                    addItem();
                }
                else if (choice == 2) {
                    searchItem();
                } // show output for borrowed list and the item list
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
            int choice = 1;
            while (choice != 4) {
                System.out.println("Do you want to 1. Add products to catalog, 2. Search and change price of product(s), 3. Look at the product catalog, 4. Exit");
                choice = scanner.nextInt();
                if (choice == 1 ) {
                    addItemBus(); 
                }
                else if (choice == 2) { 
                    changePriceBus();
                }
                else if (choice == 3) {
                    System.out.println("Product catalog is: " + products);
                }
                else if (choice == 4) {
                    System.out.println("Exitting..");
                }
                else { 
                    System.out.println("input was invalid");
                }
            }
        }   


    }
}
