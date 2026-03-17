import java.util.Scanner;

class TravelComputationInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String name, fromCity, viaCity, toCity;

        System.out.print("Enter name: ");
        name = input.next();

        System.out.print("Enter from city: ");
        fromCity = input.next();

        System.out.print("Enter via city: ");
        viaCity = input.next();

        System.out.print("Enter to city: ");
        toCity = input.next();

        double distance1, distance2;
        int time1, time2;

        System.out.print("Enter distance from to via: ");
        distance1 = input.nextDouble();

        System.out.print("Enter distance via to final: ");
        distance2 = input.nextDouble();

        System.out.print("Enter time from to via (in minutes): ");
        time1 = input.nextInt();

        System.out.print("Enter time via to final (in minutes): ");
        time2 = input.nextInt();

        double totalDistance = distance1 + distance2;
        int totalTime = time1 + time2;

        System.out.println("The Total Distance travelled by " + name +
                " from " + fromCity + " to " + toCity +
                " via " + viaCity + " is " + totalDistance +
                " km and the Total Time taken is " + totalTime + " minutes");
    }
}