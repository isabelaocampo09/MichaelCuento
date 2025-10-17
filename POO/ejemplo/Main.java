import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la marca del carro: ");
        String marcaCarro = scanner.nextLine();

        System.out.print("Ingrese la matricula del carro: ");
        String matriculaCarro = scanner.nextLine();

        Vehiculo carro = new Carro(marcaCarro, matriculaCarro);

        carro.andar();

        scanner.close();
    }
}
