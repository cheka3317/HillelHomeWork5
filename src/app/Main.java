package app;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        double tax;
        double percent;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your income ");
        double a = sc.nextDouble();

        if (a <= 10000) {
            percent = 2.5;}
        else if  (a > 10000 && a<=25000){
                percent = 4.3;
        }
        else { percent = 6.7;
        }
        System.out.printf("Your percent is %.2f %%, %n", percent);
        tax = a * percent / 100;
        System.out.printf("The tax amount based on your income %.2f", tax);
        sc.close();
    }
}