import java.util.Scanner;

class ChocolatesDistribution {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int chocolates, children;

        System.out.print("Enter number of chocolates: ");
        chocolates = input.nextInt();

        System.out.print("Enter number of children: ");
        children = input.nextInt();

        int each = chocolates / children;
        int remaining = chocolates % children;

        System.out.println("The number of chocolates each child gets is " + each +
                " and the number of remaining chocolates are " + remaining);
    }
}