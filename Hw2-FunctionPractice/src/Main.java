import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter exercise number (1-9): ");
        int n = sc.nextInt();
        sc.nextLine();

        if (n == 1) {
            f1(sc);
        }
        else if (n == 2) {
            f2(sc);
        }
        else if (n == 3) {
            f3(sc);
        }
        else if (n == 4) {
            f4(sc);
        }
        else if (n == 5) {
            f5(sc);
        }
        else if (n == 6) {
            f6(sc);
        }
        else if (n == 7) {
            f7(sc);
        }
        else if (n == 8) {
            f8(sc);
        }
        else if (n == 9) {
            f9(sc);
        } // did not do number 10
        else {
            System.out.println("That's not a valid exercise number.");
        }
    }

    public static void f1(Scanner sc) {
        System.out.println("Enter name: ");
        String name = sc.nextLine();

        System.out.println("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter height: ");
        double h = sc.nextDouble();
        sc.nextLine();

        System.out.println("Enter last name initial: ");
        String init = sc.nextLine();

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + h);
        System.out.println("Last name initial: " + init);
        System.out.println("Age in 10 years: " + (age + 10));
    }

    public static void f2(Scanner sc) {
        System.out.println("Enter total seconds: ");
        int total = sc.nextInt();

        int h = total / 3600;
        int m = (total % 3600) / 60;
        int s = total % 60;

        System.out.println("Hours: " + h);
        System.out.println("Minutes: " + m);
        System.out.println("Seconds: " + s);
    }

    public static void f3(Scanner sc) {
        System.out.println("Enter bill amount: ");
        double bill = sc.nextDouble();

        System.out.println("Enter tip percentage: ");
        double pct = sc.nextDouble() / 100.0;

        System.out.println("Enter number of people: ");
        int people = sc.nextInt();

        double tipAmt = bill * pct;
        double total = bill + tipAmt;
        double each = total / people;

        System.out.println("Tip: " + tipAmt);
        System.out.println("Total: " + total);
        System.out.println("Per person: " + each);
    }

    public static void f4(Scanner sc) {
        double sum = 0;

        for (int i = 0; i < 3; i++) {
            System.out.println("Enter price: ");
            double price = sc.nextDouble();

            System.out.println("Enter quantity: ");
            int qty = sc.nextInt();

            sum += price * qty;
        }

        System.out.println("Enter sale percentage: ");
        double sale = sc.nextDouble();

        double disc = sum * (sale / 100.0);
        double finalP = sum - disc;

        System.out.println("Initial price: " + sum);
        System.out.println("Discount: " + disc);
        System.out.println("Final price: " + finalP);
    }

    public static void f5(Scanner sc) {
        System.out.println("Enter distance (km): ");
        double dist = sc.nextDouble();

        System.out.println("Enter time (minutes): ");
        double min = sc.nextDouble();

        double hrs = min / 60.0;
        double avg = dist / hrs;

        System.out.println("Time in hours: " + hrs);
        System.out.println("Average speed: " + avg + " km/h");
        System.out.println("Distance in one hour: " + avg + " km");
    }

    public static void f6(Scanner sc) {
        System.out.println("Enter assignments grade: ");
        double a = sc.nextDouble();

        System.out.println("Enter quiz grade: ");
        double q = sc.nextDouble();

        System.out.println("Enter final exam grade: ");
        double e = sc.nextDouble();

        double g = a * 0.2 + q * 0.3 + e * 0.5;

        System.out.println("Final grade: " + g);

        if (g > 60) {
            System.out.println("Result: Pass");
        } else {
            System.out.println("Result: Fail");
        }
    }

    public static void f7(Scanner sc) {
        System.out.println("Enter first number: ");
        int n1 = sc.nextInt();

        System.out.println("Enter second number: ");
        int n2 = sc.nextInt();

        if (n1 == n2) {
            System.out.println("The numbers are equal");
        } else if (n1 > n2) {
            System.out.println("First number is bigger: " + n1);
        } else {
            System.out.println("Second number is bigger: " + n2);
        }

        if (n1 % 2 == 0) {
            System.out.println("First number is even");
        } else {
            System.out.println("First number is odd");
        }

        if (n2 % 5 == 0) {
            System.out.println("Second number is divisible by 5");
        } else {
            System.out.println("Second number isn't divisible by 5");
        }

        int sum = n1 + n2;
        if (sum > 0) {
            System.out.println("Sum is positive");
        } else if (sum < 0) {
            System.out.println("Sum is negative");
        } else {
            System.out.println("Sum is equal to 0");
        }
    }

    public static void f8(Scanner sc) {
        System.out.println("Enter age: ");
        int age = sc.nextInt();

        if (age < 0) {
            System.out.println("Error: invalid age");
            return;
        }

        if (age < 6) {
            System.out.println("Price: Free");
        } else if (age < 17) {
            System.out.println("Price: 30");
        } else if (age < 64) {
            System.out.println("Price: 45");
        } else {
            System.out.println("Price: 25");
        }
    }

    public static void f9(Scanner sc) {
        System.out.println("Enter word: ");
        String w = sc.nextLine();

        System.out.println("Length: " + w.length());
        System.out.println("Uppercase: " + w.toUpperCase());
        System.out.println("Lowercase: " + w.toLowerCase());
        System.out.println("First character: " + w.charAt(0));
        System.out.println("Last character: " + w.charAt(w.length() - 1));
    }
}