import java.util.Scanner;
interface shape{
    double getarea();
}

class Rectangle implements shape{
    private double width;
    private double height;

    public Rectangle(double width, double height){
        this.width = width;
        this.height = height;
    }

    @Override
    public double getarea(){
        return width * height;
    }

}

class Circle implements shape{
    private double radius;

    public Circle(double radius){
        this.radius = radius;
    }

    @Override
    public double getarea(){
        return Math.PI * radius * radius;
    }
    
}

class Square implements shape{
    private double side;

    public Square(double side){
        this.side = side;
    }

    @Override
    public double getarea(){
        return side * side;
    }
    
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("Select an option for the area to calculate:");
            System.out.println("1.Rectangle");
            System.out.println("2.Circle");
            System.out.println("3.Square");
            System.out.println("4.Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: {
                    System.out.println("Enter the width of the rectangle: ");
                    double width = sc.nextDouble();
                    System.out.println("Enter the height of the rectangle: ");
                    double height = sc.nextDouble();
                    Rectangle rectangle = new Rectangle(width, height);
                    System.out.println("the area of the rectangle is : " + rectangle.getarea());
                    break;
                }
                case 2: {
                    System.out.println("Enter the radius of the circle : ");
                    double radius = sc.nextDouble();
                    Circle circle = new Circle(radius);
                    System.out.println("The area of the circle is : " + circle.getarea());
                    break;
                }
                case 3: {
                        System.out.println("Enter the side of the square: ");
                        double side = sc.nextDouble();
                        Square square = new Square(side);
                        System.out.println("The area of the Square is : " + square.getarea());
                        break;
                }
                case 4: {
                    System.out.println("Exiting the program....");
                    System.exit(0);
                }
                default: {
                    System.out.println("Invalid choice. Please try again.");
                }
                
            }
        }while (true);
    }
}