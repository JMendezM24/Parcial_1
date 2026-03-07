package ejerciciosparcial;
import java.util.Scanner;

public class Main {
	
	public static void main(String[]args) {
    Scanner sc = new Scanner(System.in);
    int opcion;
    
    do {
        // Menú principal
        System.out.println("\n----- MENU -----");
        System.out.println("1. Tabla de multiplicar");
        System.out.println("2. Promedio de 5 calificaciones");
        System.out.println("3. Generar correo institucional");
        System.out.println("4. Generar usuario");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opcion: ");

        opcion = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        switch (opcion) {
            case 1:
                tablaMultiplicar(sc);
                break;
            case 2:
                promedioCalificaciones(sc);
                break;
            case 3:
                generarCorreo(sc);
                break;
            case 4:
                generarUsuario(sc);
                break;
            case 5:
                System.out.println("Saliendo del programa...");
                break;
            default:
                System.out.println("Opcion invalida.");
        }

    } while (opcion != 5);

}
    
    // -----------------------------------------
    // 1. Tabla de multiplicar con validacion
    // -----------------------------------------
    public static void tablaMultiplicar(Scanner sc) {

        int numero;

        // Validar que el numero esté entre 1 y 12
        do {
            System.out.print("Ingrese un numero entre 1 y 12: ");
            numero = sc.nextInt();
        } while (numero < 1 || numero > 12);

        System.out.println("\nTabla del " + numero);

        for (int i = 1; i <= 12; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }
   }

    // -----------------------------------------
    // 2. Promedio de 5 calificaciones
    // -----------------------------------------
    public static void promedioCalificaciones(Scanner sc) {

        double suma = 0;
        double calificacion;
   
    
        double promedio = suma / 5;

        // Mostrar con 2 decimales
        System.out.printf("El promedio es: %.2f\n", promedio);{
        for (int i = 1; i <= 5; i++) {
        
            // Validar que la calificacion sea entre 0 y 100
            do {
                System.out.print("Ingrese calificacion " + i + ": ");
                calificacion = sc.nextDouble();
            } while (calificacion < 0 || calificacion > 100);

            suma += calificacion;
        } 	  
     }
   }
        // -----------------------------------------
        // 3. Generar correo institucional
        // -----------------------------------------
        public static void generarCorreo(Scanner sc) {

            System.out.print("Ingrese el nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Ingrese el apellido: ");
            String apellido = sc.nextLine();

            // Convertir a minusculas y eliminar espacios
            nombre = nombre.toLowerCase().replace(" ", "");
            apellido = apellido.toLowerCase().replace(" ", "");

            String correo = nombre + apellido + "@umg.edu.gt";

            System.out.println("Correo generado: " + correo);
        }

        // -----------------------------------------
        // 4. Generar usuario
        // -----------------------------------------
        public static void generarUsuario(Scanner sc) {

            System.out.print("Ingrese el nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Ingrese el apellido: ");
            String apellido = sc.nextLine();

            // Convertir a minusculas y eliminar espacios
            nombre = nombre.toLowerCase().replace(" ", "");
            apellido = apellido.toLowerCase().replace(" ", "");

            // Tomar la inicial del nombre
            char inicial = nombre.charAt(0);

            String usuario = inicial + apellido;

            System.out.println("Usuario generado: " + usuario);
        }

}   
