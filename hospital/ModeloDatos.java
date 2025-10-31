package hospital;

import java.util.*;

/**
 * Clase encargada de centralizar el almacenamiento de la informacion del sistema.
 * Contiene validaciones, control de duplicados, manejo de excepciones
 * y metodos de consulta individual.
 */
public class ModeloDatos {

    private Map<String, Paciente> pacientes = new HashMap<>();
    private Map<String, EmpleadoEventual> empleadosEventuales = new HashMap<>();
    private Map<String, EmpleadoPlanilla> empleadosPlanilla = new HashMap<>();
    private Map<String, Medico> medicos = new HashMap<>();
    private List<CitaMedica> citas = new ArrayList<>();

    // ============================================================
    // 1, 3 y 4 - REGISTRO con VALIDACIONES, DUPLICADOS y EXCEPCIONES
    // ============================================================

    public void registrarPersona(Paciente p) {
        try {
            if (pacientes.containsKey(p.getDni())) {
                System.out.println("Ya existe un paciente con el DNI: " + p.getDni());
                return;
            }
            pacientes.put(p.getDni(), p);
            System.out.println("Paciente registrado con exito.");
        } catch (Exception e) {
            System.out.println("Error al registrar el paciente: " + e.getMessage());
        }
    }

    public void registrarPersona(EmpleadoEventual e) {
        try {
            if (empleadosEventuales.containsKey(e.dni)) {
                System.out.println("Ya existe un empleado eventual con el DNI: " + e.dni);
                return;
            }
            empleadosEventuales.put(e.dni, e);
            System.out.println("Empleado eventual registrado con exito.");
        } catch (Exception ex) {
            System.out.println("Error al registrar empleado eventual: " + ex.getMessage());
        }
    }

    public void registrarPersona(EmpleadoPlanilla e) {
        try {
            if (empleadosPlanilla.containsKey(e.dni)) {
                System.out.println("Ya existe un empleado por planilla con el DNI: " + e.dni);
                return;
            }
            empleadosPlanilla.put(e.dni, e);
            System.out.println("Empleado por planilla registrado con exito.");
        } catch (Exception ex) {
            System.out.println("Error al registrar empleado por planilla: " + ex.getMessage());
        }
    }

    public void registrarPersona(Medico m) {
        try {
            if (medicos.containsKey(m.dni)) {
                System.out.println("Ya existe un medico con el DNI: " + m.dni);
                return;
            }
            medicos.put(m.dni, m);
            System.out.println("Medico registrado con exito.");
        } catch (Exception ex) {
            System.out.println("Error al registrar medico: " + ex.getMessage());
        }
    }

    // ============================================================
    // 5 - CONSULTAS INDIVIDUALES
    // ============================================================

    public Paciente consultarPaciente(String dni) {
        return pacientes.get(dni);
    }

    public EmpleadoEventual consultarEmpleadoEventual(String dni) {
        return empleadosEventuales.get(dni);
    }

    public EmpleadoPlanilla consultarEmpleadoPlanilla(String dni) {
        return empleadosPlanilla.get(dni);
    }

    public Medico consultarMedico(String dni) {
        return medicos.get(dni);
    }

    public Medico consultarMedicoPorNombre(String nombre) {
        for (Medico m : medicos.values()) {
            if (m.getNombre().equalsIgnoreCase(nombre)) return m;
        }
        return null;
    }

    // ============================================================
    // Registro de citas medicas
    // ============================================================

    public void registrarCita(CitaMedica cita) {
        citas.add(cita);
        System.out.println("Cita medica registrada con exito.");
    }

    // ============================================================
    // 1 y 2 - IMPRESION DE INFORMACION con VALIDACIONES
    // ============================================================

    public void imprimirPacientes() {
        if (pacientes.isEmpty()) {
            System.out.println("No hay pacientes registrados.");
            return;
        }
        System.out.println("=== LISTA DE PACIENTES ===");
        pacientes.values().forEach(p -> p.imprimirDatosPersona(""));
    }

    public void imprimirEmpleadosEventuales() {
        if (empleadosEventuales.isEmpty()) {
            System.out.println("No hay empleados eventuales registrados.");
            return;
        }
        System.out.println("=== EMPLEADOS EVENTUALES ===");
        empleadosEventuales.values().forEach(e -> e.imprimirDatosPersona(""));
    }

    // Codigo 2 - Imprimir empleados de planilla + medicos
    public void imprimirEmpleadosPlanilla() {
        if (empleadosPlanilla.isEmpty() && medicos.isEmpty()) {
            System.out.println("No hay empleados por planilla ni medicos registrados.");
            return;
        }

        if (!empleadosPlanilla.isEmpty()) {
            System.out.println("=== EMPLEADOS POR PLANILLA ===");
            for (EmpleadoPlanilla e : empleadosPlanilla.values()) {
                e.imprimirDatosPersona("");
            }
        }

        if (!medicos.isEmpty()) {
            System.out.println("\n=== MEDICOS REGISTRADOS (PLANILLA) ===");
            for (Medico m : medicos.values()) {
                m.imprimirDatosPersona("");
            }
        }
    }

    public void imprimirMedicos() {
        if (medicos.isEmpty()) {
            System.out.println("No hay medicos registrados.");
            return;
        }
        System.out.println("=== LISTA DE MEDICOS ===");
        medicos.values().forEach(m -> m.imprimirDatosPersona(""));
    }

    public void imprimirCitas() {
        if (citas.isEmpty()) {
            System.out.println("No hay citas medicas registradas.");
            return;
        }
        System.out.println("=== LISTA DE CITAS MEDICAS ===");
        citas.forEach(CitaMedica::imprimirCita);
    }

    // ============================================================
    // 5 - CONSULTAS INDIVIDUALES (con impresion)
    // ============================================================

    public void imprimirPacientePorDni(String dni) {
        Paciente p = pacientes.get(dni);
        if (p == null) {
            System.out.println("No existe un paciente con ese DNI.");
        } else {
            p.imprimirDatosPersona("");
        }
    }

    public void imprimirEmpleadoEventualPorDni(String dni) {
        EmpleadoEventual e = empleadosEventuales.get(dni);
        if (e == null) {
            System.out.println("No existe un empleado eventual con ese DNI.");
        } else {
            e.imprimirDatosPersona("");
        }
    }

    public void imprimirEmpleadoPlanillaPorDni(String dni) {
        EmpleadoPlanilla e = empleadosPlanilla.get(dni);
        if (e == null) {
            System.out.println("No existe un empleado por planilla con ese DNI.");
        } else {
            e.imprimirDatosPersona("");
        }
    }

    public void imprimirMedicoPorDni(String dni) {
        Medico m = medicos.get(dni);
        if (m == null) {
            System.out.println("No existe un medico con ese DNI.");
        } else {
            m.imprimirDatosPersona("");
        }
    }
}