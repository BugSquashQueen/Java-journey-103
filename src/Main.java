
import java.util.Scanner;

class Main {

    public static void main(String[] args) {
        System.out.println(" ---- Welcome to the Bistro ----");

        String[] menu = {"Doner", "Kebap", "Lahmajoun", "Keskuk"};

        String result = restaurantMenuChoices();
        System.out.println("You ordered: " + result);

    }


    static String restaurantMenuChoices() {
        Scanner input = new Scanner(System.in);

        System.out.println("1. Doner\n2. Kebap\n3. Lahmajoun\n4. Keskuk\n5. Exit");

        System.out.println("Please enter your choice: ");
        boolean choice = true;

        String dinner1 = "Doner";
        String dinner2 = "Kebap";
        String dinner3 = "Lahmajoun";
        String dinner4 = "Keskuk";

        while (choice) {

            int show = input.nextInt();
            switch (show){
                case 1: return dinner1;
                case 2: return dinner2;
                case 3: return dinner3;
                case 4: return dinner4;
                case 5: return "Nothing (Exit) ";
                default:
                    //return "Invalid choice. Please try again (1-5): ";
                    //We do not return. We just print a message and the loop starts over!
                    System.out.println("Invalid choice. Please try again (1-5): ");
                    break;


            }


        }

return "";
    }
}