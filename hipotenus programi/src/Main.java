import java.util.Scanner;
public class Main {
    static void main() {
        Scanner input = new Scanner(System.in);
        int a;
        int b;
        double c;
        System.out.print("1. kenarı giriniz: ");
        a = input.nextInt();
        System.out.print("2. kenarı giriniz: ");
        b = input.nextInt();
        c = Math.sqrt((a*a) + (b*b));
        System.out.println("hipotenüs: "+ c);
    }
}