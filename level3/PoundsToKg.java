import java.util.Scanner;

class PoundsToKg {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double pounds;
        System.out.print("Enter weight in pounds: ");
        pounds = input.nextDouble();

        double kg = pounds / 2.2;

        System.out.println("The weight of the person in pounds is " + pounds +
                " and in kg is " + kg);
    }
}