package hospital;
import java.util.ArrayList;
import java.util.Scanner;

public class Paciente extends Persona {
    private String numeroHistoriaClinica;
    private String sexo;
    private String grupoSanguineo;
    private ArrayList<String> medicamentosAlergicos = new ArrayList<>();

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        Scanner sc = new Scanner(System.in);
        System.out.print("Número de historia clínica: ");
        numeroHistoriaClinica = sc.nextLine();
        System.out.print("Sexo: ");
        sexo = sc.nextLine();
        System.out.print("Grupo sanguíneo: ");
        grupoSanguineo = sc.nextLine();
        System.out.print("¿Es alérgico a algún medicamento? (s/n): ");
        String resp = sc.nextLine();
        while (resp.equalsIgnoreCase("s")) {
            System.out.print("Nombre del medicamento: ");
            medicamentosAlergicos.add(sc.nextLine());
            System.out.print("¿Agregar otro? (s/n): ");
            resp = sc.nextLine();
        }
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        System.out.println("N° Historia Clínica: " + numeroHistoriaClinica);
        System.out.println("Sexo: " + sexo);
        System.out.println("Grupo Sanguíneo: " + grupoSanguineo);
        if (!medicamentosAlergicos.isEmpty()) {
            System.out.println("Alergias: " + medicamentosAlergicos);
        }
        System.out.println("-----------------------------");
    }

    public String getDni() { return dni; }
}