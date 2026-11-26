import java.util.Scanner;

public class user_input {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String user_name, email, feedback, contact;
        int age;

        System.out.print("Enter your name : ");
        user_name = input.nextLine();

        System.out.print("Enter your email : ");
        email = input.nextLine();

        System.out.print("Give your feedback : ");
        feedback = input.nextLine();

        System.out.print("Enter your age : ");
        age = input.nextInt();
        input.nextLine();

        System.out.print("Enter your contact number : ");
        contact = input.nextLine();

        System.out.println("\n--- Summary ---");
        System.out.println("Name: " + user_name);
        System.out.println("Email: " + email);
        System.out.println("Age: " + age);
        System.out.println("Contact: " + contact);
        System.out.println("Feedback: " + feedback);

        int numb1, numb2;
        char symbol;

        System.out.print("\nEnter number 1 : ");
        numb1 = input.nextInt();

        System.out.print("Enter number 2 : ");
        numb2 = input.nextInt();

        System.out.print("Choose an operation (+, -, *, /) : ");
        symbol = input.next().charAt(0);

        if (symbol == '+') {
            System.out.println("Result: " + (numb1 + numb2));
        } else if (symbol == '-') {
            System.out.println("Result: " + (numb1 - numb2));
        } else if (symbol == '*') {
            System.out.println("Result: " + (numb1 * numb2));
        } else if (symbol == '/') {
            if (numb2 != 0) {
                System.out.println("Result: " + ((double) numb1 / numb2));
            } else {
                System.out.println("Error: Cannot divide by zero.");
            }
        } else {
            System.out.println("Invalid operator!");
        }

        input.close();
    }
}