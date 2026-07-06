import java.util.Scanner;

public class Num4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa el primer numero: ");
        int num1 = scanner.nextInt();

        System.out.println("Ingresa el segundo numero: ");
        int num2 = scanner.nextInt();

        System.out.println("Ingresa el tercer numero: ");
        int num3 = scanner.nextInt();

        int mayor = Math.max(num1, Math.max(num2, num3));

        System.out.println("El numero mayor es: " + mayor);



        scanner.close();

    }
}
