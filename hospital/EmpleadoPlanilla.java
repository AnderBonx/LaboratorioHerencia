package hospital;
import java.util.Scanner;

public class EmpleadoPlanilla extends Empleado {
    protected double salarioMensual;
    protected double porcentajeHoraExtra;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        Scanner sc = new Scanner(System.in);
        System.out.print("Salario mensual: ");
        salarioMensual = sc.nextDouble();
        System.out.print("Porcentaje adicional por hora extra: ");
        porcentajeHoraExtra = sc.nextDouble();
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("Salario: " + salarioMensual);
        System.out.println("Porcentaje hora extra: " + porcentajeHoraExtra);
    }
}