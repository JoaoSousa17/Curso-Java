import java.util.Scanner;

class Ex1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x1, x2;

        x1 = sc.nextInt();
        x2 = sc.nextInt();

        System.out.println("Soma = " + (x1 + x2));

        sc.close();
    }
}