import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

         System.out.print("Cantidad de seres vivos a registrar: ");
        int cantidad = scanner.nextInt();
        scanner.nextLine();

        SerVivo[] registro = new SerVivo[cantidad];

        for (int i = 0; i < cantidad; i++) {
            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();

            System.out.print("Edad: ");
            int edad = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Tipo (1 para Planta, 2 para Animal): ");
            int tipo = scanner.nextInt();
            scanner.nextLine();

            if (tipo == 1) {
                registro[i] = new Planta(nombre, edad);
            } else if (tipo == 2) {
                registro[i] = new Animal(nombre, edad);
            }
        }

        System.out.println("Seres vivos registrados:");
        for (SerVivo ser : registro) {
            System.out.println(ser);
        }

        System.out.println("Acciones:");
        for (SerVivo ser : registro) {
            ser.realizarAccion();
        }
        scanner.close();
    }
}