import java.util.Scanner;

public class Num5 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa un numero: ");
        int num = scanner.nextInt();

        for (int i = 1; i <= num; i++) {
            System.out.println(i);
        }
        scanner.close();
    }
}
