import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args){
        int num, hrs;
        double vh;

        Scanner sc = new Scanner (System.in);

        num = sc.nextInt();
        hrs = sc.nextInt();
        vh = sc.nextDouble();

        System.out.println("NUMBER = " + num);
        System.out.printf("SALARY = U$ %.2f%n", hrs * vh);

        sc.close();
    }
}
