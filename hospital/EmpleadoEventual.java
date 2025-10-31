package hospital;
import java.util.Scanner;

public class EmpleadoEventual extends Empleado {
    protected double honorariosHora;
    protected String fechaTerminoContrato;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        Scanner sc = new Scanner(System.in);
        System.out.print("Honorarios por hora: ");
        honorariosHora = sc.nextDouble(); sc.nextLine();
        System.out.print("Fecha de término del contrato: ");
        fechaTerminoContrato = sc.nextLine();
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Honorarios por hora: " + honorariosHora);
        System.out.println("Fin del contrato: " + fechaTerminoContrato);
    }
}