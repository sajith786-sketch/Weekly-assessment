import java.util.Scanner;

class AthleteRounds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double side1, side2, side3;

        System.out.print("Enter side1: ");
        side1 = input.nextDouble();

        System.out.print("Enter side2: ");
        side2 = input.nextDouble();

        System.out.print("Enter side3: ");
        side3 = input.nextDouble();

        double perimeter = side1 + side2 + side3;
        double rounds = 5000 / perimeter;

        System.out.println("The total number of rounds the athlete will run is " + rounds);
    }
}