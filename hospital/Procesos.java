package hospital;
import java.util.Scanner;

public class Procesos {
    private ModeloDatos modeloDatos = new ModeloDatos();
    private Scanner sc = new Scanner(System.in);

    public Procesos() { menu(); }

    private void menu() {
        int opcion;
        do {
            System.out.println("\n===== MENÚ PRINCIPAL =====");
            System.out.println("1. Registrar Paciente");
            System.out.println("2. Registrar Médico");
            System.out.println("3. Registrar Cita Médica");
            System.out.println("4. Imprimir Pacientes");
            System.out.println("5. Imprimir Médicos");
            System.out.println("6. Imprimir Citas");
            System.out.println("0. Salir");
            System.out.print("Seleccione opción: ");
            opcion = sc.nextInt(); sc.nextLine();

            switch (opcion) {
                case 1 -> registrarPaciente();
                case 2 -> registrarMedico();
                case 3 -> registrarCitaMedica();
                case 4 -> modeloDatos.imprimirPacientes();
                case 5 -> modeloDatos.imprimirMedicos();
                case 6 -> modeloDatos.imprimirCitas();
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción inválida");
            }
        } while (opcion != 0);
    }

    private void registrarPaciente() {
        Paciente p = new Paciente();
        p.registrarDatos();
        modeloDatos.registrarPersona(p);
    }

    private void registrarMedico() {
        Medico m = new Medico();
        m.registrarDatos();
        modeloDatos.registrarPersona(m);
    }

    private void registrarCitaMedica() {
        System.out.print("DNI del paciente: ");
        String dni = sc.nextLine();
        Paciente paciente = modeloDatos.consultarPaciente(dni);
        if (paciente == null) {
            System.out.println("Paciente no encontrado.");
            return;
        }
        System.out.print("Nombre del médico: ");
        String nombreMedico = sc.nextLine();
        Medico medico = modeloDatos.consultarMedicoPorNombre(nombreMedico);
        if (medico == null) {
            System.out.println("Médico no encontrado.");
            return;
        }
        System.out.print("Servicio: ");
        String servicio = sc.nextLine();
        System.out.print("Fecha: ");
        String fecha = sc.nextLine();
        System.out.print("Hora: ");
        String hora = sc.nextLine();

        CitaMedica cita = new CitaMedica(paciente, medico, fecha, hora, servicio);
        modeloDatos.registrarCita(cita);
    }
}