import java.util.Scanner;
class factorial{
public static void main(String[] args)
{
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter a number: ");
    int n = sc.nextInt();

    int fact = 1;
    int i = 1;

    if (n % 2 == 0 && n >= 0) {

        while (i <= n) {
            fact = fact * i;
            i++;
        }

        System.out.println("Factorial = " + fact);

    } else {
        System.out.println("Enter a positive even number.");
    }
}
}
