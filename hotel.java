import java.util.Scanner;

public class hotel{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String choice = "";

        while (!choice.equals("exit") && !choice.equals("full")) {

            System.out.println("\nMenu:");
            System.out.println("1. Dosa");
            System.out.println("2. Idli");
            System.out.println("3. Biryani");
            System.out.println("Type 'exit' or 'full' to stop");

            System.out.print("Enter your choice: ");
            choice = sc.nextLine().toLowerCase();

            switch (choice) {
                case "1":
                    System.out.println("Here is your Dosa");
                    break;
                case "2":
                    System.out.println("Here is your Idli");
                    break;
                case "3":
                    System.out.println("Here is your Biryani");
                    break;
                case "exit":
                case "full":
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }

        sc.close();
    }
}