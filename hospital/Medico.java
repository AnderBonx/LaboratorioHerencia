package hospital;
import java.util.Scanner;

public class Medico extends EmpleadoPlanilla {
    private String especialidad;
    private String numeroConsultorio;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        Scanner sc = new Scanner(System.in);
        System.out.print("Especialidad: ");
        especialidad = sc.nextLine();
        System.out.print("Número de consultorio: ");
        numeroConsultorio = sc.nextLine();
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Consultorio: " + numeroConsultorio);
    }

    public String getNombre() { return nombre; }
}