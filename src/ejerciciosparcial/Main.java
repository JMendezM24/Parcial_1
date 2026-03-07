package ejerciciosparcial;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion = 0;

        //Menu para elegir una opciones
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    tablaMultiplicar();
                    break;
                case 2:
                    leerCalificaciones();
                    break;
                case 3:
                    generarCorreo();
                    break;
                case 4:
                    generarUsuario();
                    break;
                case 5:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println(" Opción inválida.");
            }

        } while (opcion != 5);

        scanner.close();
    }

    public static void mostrarMenu() {
        System.out.println("\n=========== MENU PRINCIPAL ===========");
        System.out.println("1. Generar tabla de multiplicar de un número (1-12)");
        System.out.println("2. Promedio de calificaciones (max 5)");
        System.out.println("3. Generar correo");
        System.out.println("4. Generar usuario");
        System.out.println("5. Salir");
        System.out.println("======================================");
    }

   
    //Validar entrada de numero entero
    public static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Error: Debe ingresar un número entero.");
                scanner.nextLine();
            }
        }
    }
    
    
       //Ejercicio 1
		public static void tablaMultiplicar() {
	         int n = leerEntero ("Ingrese un número: ");
	         System.out.println("Tabla del número ingresado");
		 generarTabla(n);
	    }

	    public static void generarTabla(int n) {
	        for (int i = 1; i <= 12; i++) {	
	            System.out.println(n + " x " + i + " = " + (n * i));
	        }
	}

}
