import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args){
        double pi = 3.14159;
        double raio;

        Scanner sc = new Scanner(System.in);

        raio = sc.nextDouble();
        System.out.printf("A = %.4f%n", (Math.pow(raio, 2) * pi));

        sc.close();
    }
}
