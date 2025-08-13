import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number A : ");
        int a = sc.nextInt();
        System.out.println("The number A is : " + a);
        System.out.println("Enter number B : ");
        int b = sc.nextInt();
        System.out.println("The number B is : " + b);

        if (a % 2 == 0)
            System.out.println("The number A is even");
        else System.out.println("The number A is odd");

        if (a > 0) {
            System.out.println("The number A is greater than 0");
        } else if (a < 0) {
            System.out.println("The number A is less than 0");
        } else
            System.out.println("The number A is zero");

        System.out.println("Enter number A : ");
        a = sc.nextInt();
        System.out.println("The number A is : " + a);
        System.out.println("Enter number B : ");
        b = sc.nextInt();
        System.out.println("The number B is : " + b);
        sc.nextLine();
        System.out.println("Enter +,-,* or /");
        String op = sc.nextLine();

        if (op.equals("+")) {
            System.out.println(a + " + " + b + " = " + (a + b));
        } else if (op.equals("-")) {
            System.out.println(a + " - " + b + " = " + (a - b));
        } else if (op.equals("*")) {
            System.out.println(a + " * " + b + " = " + (a * b));
        } else if (op.equals("/")) {
            if ( b == 0) {
                System.out.println("You cannot divide by zero");
            } else System.out.println(a + " / " + b + " = " + ((double)a / b));
        } else System.out.println("Something went wrong");


        System.out.print("Enter month number (1-12): ");
        int month = sc.nextInt();

        if (month < 1 || month > 12) {
            System.out.println("Invalid month");
        } else {
            String monthName = switch (month) {
                case 1  -> "January";
                case 2  -> "February";
                case 3  -> "March";
                case 4  -> "April";
                case 5  -> "May";
                case 6  -> "June";
                case 7  -> "July";
                case 8  -> "August";
                case 9  -> "September";
                case 10 -> "October";
                case 11 -> "November";
                case 12 -> "December";

                default -> throw new IllegalStateException("Unexpected value: " + month);
            };

            String season = switch (month) {
                case 12, 1, 2 -> "Winter";
                case 3, 4, 5  -> "Spring";
                case 6, 7, 8  -> "Summer";
                default       -> "Autumn"; // 
            };

            System.out.println(monthName + " (" + season + ")");
        }

        System.out.println("Enter  your age  : ");
        int age = sc.nextInt();
         String enter =  ( age >= 18) ? "You may enter" : " You are too young";
        System.out.println(enter);
        sc.close();

    }
}
