import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static ArrayList<String> objects = new ArrayList<>();
    public static String object = "";
    public static Scanner input = new Scanner(System.in);
    
    public static void addItem() {   
        System.out.println("What item would you like to add: ");
        String item = input.nextLine();
        objects.add(item);
    }
    public static void searchItem(String item) {
        for (int i = 0; i < objects.size(); i++) {
            if (objects.get(i).equals(item)) {
                System.out.println("Item did not match");
            }
            else {
                System.out.println(item+" is in database. Do you want to take it out? 1. Yes, 2. No");
                int tesNo = input.nextInt();
                if (tesNo == 1) {
                    getItem(i);
                } 
                else {
                    System.out.println("alr");
                }
            }
        }
    }
    public static String getItem(int index) {
        return objects.remove(index);
    }
    public static void main(String[]args) {
        
    }
}
