package hospital;
import java.util.Scanner;

public class Persona {
    protected String dni;
    protected String nombre;
    protected String apellido;
    protected String fechaNacimiento;
    protected String direccion;
    protected String ciudadProcedencia;

    public void registrarDatos() {
        Scanner sc = new Scanner(System.in);
        System.out.print("DNI: ");
        dni = sc.nextLine();
        System.out.print("Nombre: ");
        nombre = sc.nextLine();
        System.out.print("Apellido: ");
        apellido = sc.nextLine();
        System.out.print("Fecha de nacimiento: ");
        fechaNacimiento = sc.nextLine();
        System.out.print("Dirección: ");
        direccion = sc.nextLine();
        System.out.print("Ciudad de procedencia: ");
        ciudadProcedencia = sc.nextLine();
    }

    public void imprimirDatosPersona(String datos) {
        System.out.println("=== DATOS PERSONA ===");
        System.out.println("DNI: " + dni);
        System.out.println("Nombre: " + nombre + " " + apellido);
        System.out.println("Fecha Nacimiento: " + fechaNacimiento);
        System.out.println("Dirección: " + direccion);
        System.out.println("Ciudad: " + ciudadProcedencia);
    }
}