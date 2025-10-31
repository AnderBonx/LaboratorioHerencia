package hospital;
import java.util.Scanner;

public class Empleado extends Persona {
    protected String codigoEmpleado;
    protected int horasExtras;
    protected String fechaIngreso;
    protected String area;
    protected String cargo;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        Scanner sc = new Scanner(System.in);
        System.out.print("Código Empleado: ");
        codigoEmpleado = sc.nextLine();
        System.out.print("Horas Extras: ");
        horasExtras = sc.nextInt(); sc.nextLine();
        System.out.print("Fecha de Ingreso: ");
        fechaIngreso = sc.nextLine();
        System.out.print("Área: ");
        area = sc.nextLine();
        System.out.print("Cargo: ");
        cargo = sc.nextLine();
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Código: " + codigoEmpleado);
        System.out.println("Horas Extras: " + horasExtras);
        System.out.println("Fecha Ingreso: " + fechaIngreso);
        System.out.println("Área: " + area);
        System.out.println("Cargo: " + cargo);
    }
}