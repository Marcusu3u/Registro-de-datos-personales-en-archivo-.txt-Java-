import java.time.LocalDateTime;
import java.util.Scanner;

public class Metodos {

	private Scanner scanner = new Scanner(System.in);

    public String leerNombre() {
        String nombre;
        do {
            System.out.print("Ingrese el nombre completo: ");
            nombre = scanner.nextLine().trim();
            if (nombre.isEmpty()) {
                System.out.println("El csmpo no puede estar vacio");
            }
        } while (nombre.isEmpty());
        return nombre;
    }

    public String leerIdentificacion() {
        String id;
        do {
            System.out.print("Inserte la cedulaa: ");
            id = scanner.nextLine().trim();
            if (id.isEmpty()) {
                System.out.println("El csmpo no puede estar vacio");
            }
        } while (id.isEmpty());
        return id;
    }

    public int leerEdad() {
        int edad = -1;
        do {
            System.out.print("Ingrese la edad: ");
            if (scanner.hasNextInt()) {
                edad = scanner.nextInt();
                if (edad <= 0) {
                    System.out.println("¿Usted cumple en negativo?");
                }
            } else {
                System.out.println("Solo se permiten numeros");
                scanner.next();
            }
        } while (edad <= 0);
        scanner.nextLine();
        return edad;
    }
    
    public String leerCorreo() {
        String correo;
        do {
            System.out.print("Ingrese el correo:");
            correo = scanner.nextLine().trim();
            if (!correo.contains("@")) {
                System.out.println("El correo debe contener: @");
            }
        } while (!correo.contains("@"));
        return correo;
    }
    
    public String leerTelefono() {
        String telefono;
        do {
            System.out.print("Ingrese el numero de telefono: ");
            telefono = scanner.nextLine().trim();
            if (!telefono.matches("\\d{8,}")) {
                System.out.println("Solo s permiten caracteres y minimo 8 numeros.");
            }
        } while (!telefono.matches("\\d{8,}"));
        return telefono;
    }
    
    public Atributos registrarPersona() {
        System.out.println("Registro de Persona");
        
        String nombre = leerNombre();
        String id = leerIdentificacion();
        int edad = leerEdad();
        String correo = leerCorreo();
        String telefono = leerTelefono();

        return new Atributos(nombre, id, edad, correo, telefono, LocalDateTime.now());
    }
    
    

}
