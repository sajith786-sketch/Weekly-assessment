import java.util.Scanner;

class SimpleInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double principal, rate, time;

        System.out.print("Enter principal: ");
        principal = input.nextDouble();

        System.out.print("Enter rate: ");
        rate = input.nextDouble();

        System.out.print("Enter time: ");
        time = input.nextDouble();

        double si = (principal * rate * time) / 100;

        System.out.println("The Simple Interest is " + si +
                " for Principal " + principal +
                ", Rate of Interest " + rate +
                " and Time " + time);
    }
}