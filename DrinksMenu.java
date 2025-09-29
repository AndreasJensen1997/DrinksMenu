import java.util.ArrayList;
import java.util.Scanner;

class DrinksMenu{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        ArrayList<String> options = new ArrayList<>();
        ArrayList<Integer> choices = new ArrayList<>();

        //System.out.println("Hvor gammel er du?");
        //String input = scan.nextLine();

        int age = TextUI.promptInt("Hvor gammel er du?");

        if (age >= 18) {
            options.add("Gin&Tonic");
            options.add("Beer");
            options.add("Red wine");
        } else {
            options.add("Apple juice");
            options.add("Soda");
            options.add("Kool aid");
        }

        System.out.println("Drink menu: ");
        int i = 0;
        //Display Menu
        for (String drink : options){
            System.out.println(i+1+": "+drink);
            i++;
        }

        System.out.println("Hvor mange drinks vil du bestille?");
        int numberOfDrinks = Integer.parseInt(scan.nextLine());

        while (choices.size() < numberOfDrinks){

            System.out.println("Vælg en drink fra listen");
            int choice = scan.nextInt();
            if (choice >=1 && choice<= options.size()){
                choices.add(choice-1);
            } else{
                System.out.println("This is not a valid choice");
            }

        }
        System.out.println("Bestilling: ");
        for (int c : choices) {
            System.out.println(options.get(c));
        }

    }
}