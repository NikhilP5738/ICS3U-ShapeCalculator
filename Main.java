import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void showMenu() {
        Scanner input = new Scanner(System.in);
        System.out.println("-----MENU-----");
        System.out.println("1. Rectangle");
        System.out.println("2. Triangle");
        System.out.println("3. Circle");
        System.out.println("4. Exit");
    }

    public static int getPositiveInt(Scanner input) {
        int number = -1;
        boolean isValid = false;
        while (!isValid) {
            if (input.hasNextInt()) {
                number = input.nextInt();
                if (number > 0) {
                    isValid = true;
                } else {
                    System.out.println("Please enter a positive integer");
                    System.out.println("Enter your choice");
                }
            } else {
                System.out.println("Error! Please enter an integer");
                input.nextLine();
                System.out.print("Enter your choice");
            }
        }
        return number;
    }
    public static void handleRectangle(Scanner input, int choice) {
        System.out.println("Enter length");
        double length = input.nextDouble();
        System.out.println("Enter width");
        double width = input.nextDouble();
        if (choice == 1) {
            double area = length * width;
            System.out.println("The area of the rectangle is " + area);
        } else if (choice == 2) {
            double area = length * width;
            System.out.println("The area of the rectangle is " + area);
        } else {
            System.out.println("Error! Please enter a valid choice");
        }
    }
    public static void handleTriangle(Scanner input, int choice) {
        if (choice == 1) {
            System.out.println("Enter base");
            double base = input.nextInt();
            System.out.println("Enter height");
            double height = input.nextDouble();
            double area = base * height;
            System.out.println("Triangle Area = " + area);
        } else if (choice == 2) {
            System.out.println("Enter side a");
            double a = input.nextDouble();
            System.out.println("Enter side b");
            double b = input.nextDouble();
            System.out.println("Enter side c");
            double c = input.nextDouble();
            double perimeter = trianglePerimeter(a, b, c);
            System.out.println("Triangle Perimeter: " + perimeter);
        } else {
            System.out.println("Error! Please enter a valid choice");
        }
    }
    private static void handleCircle(Scanner input, int choice) {
        System.out.println("Enter radius");
        double radius = input.nextDouble();
        if(choice == 1) {
            double area = circleArea(radius);
            System.out.println("The area of the circle is " + area);
        } else if (choice == 2) {
            double circumference = circleCircumference(radius);
            System.out.println("The circumference of the circle is " + circumference);
        } else {
            System.out.println("Error! Please enter a valid choice");
        }
}

    public static double rectangleArea(double length, double width) {
        return length * width;
    }
    public static double triangleArea(double base, double height) {
        return 0.5 * base * height;
    }
    public static double circleArea(double radius) {
        return Math.PI * radius * radius;
    }
    public static double circleCircumference(double radius) {
        return  2 * Math.PI  * radius;
    }
    public static double rectanglePerimeter(double length, double width) {
        return 2 * (length + width);
    }
    public static double trianglePerimeter(double a, double b, double c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int shapeChoice;
        int CalculationChoice;
        do {
            showMenu();
            shapeChoice = getPositiveInt(input);
            if (shapeChoice == 4) {
                System.out.println("Goodbye!");
                break;
            }
            System.out.println("Do you Want to Calculate the Area or Perimeter");
            CalculationChoice = getPositiveInt(input);
            switch (shapeChoice) {
                case 1:
                    handleRectangle(input, CalculationChoice);
                    break;
                case 2:
                    handleTriangle(input, CalculationChoice);
                    break;
                case 3:
                    handleCircle(input, CalculationChoice);
                    break;

            }
        } while (shapeChoice != 4);
        input.close();

    }
}