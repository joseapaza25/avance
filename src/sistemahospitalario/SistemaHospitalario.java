package sistemahospitalario;

import java.util.Scanner;

public class SistemaHospitalario {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Hospital hospital = new Hospital("Hospital UTP");
        int opcion;
        do {
            System.out.println("\\n===== " + hospital.getNombre() + " =====");
            System.out.println("1. Registrar paciente");
            System.out.println("2. Registrar médico");
            System.out.println("3. Listar pacientes");
            System.out.println("4. Listar médicos");
            System.out.println("5. Buscar paciente por código");
            System.out.println("6. Registrar cita (requiere paciente y médico)");
            System.out.println("7. Listar citas");
            System.out.println("8. Registrar medicamento");
            System.out.println("9. Listar medicamentos");
            System.out.println("10. Agregar paciente a cola de espera");
            System.out.println("11. Atender siguiente paciente");
            System.out.println("12. Mostrar cola de espera");
            System.out.println("13. Mostrar pacientes ordenados por código (ABB)");
            System.out.println("0. Salir");
            opcion = leerEntero("Opción: ");

            switch (opcion) {
                case 1: registrarPaciente(hospital); break;
                case 2: registrarMedico(hospital); break;
                case 3: hospital.listarPacientes(); break;
                case 4: hospital.listarMedicos(); break;
                case 5:
                    Paciente p = hospital.buscarPaciente(leerTexto("Código del paciente: "));
                    System.out.println(p == null ? "Paciente no encontrado." : p);
                    break;
                case 6: registrarCita(hospital); break;
                case 7: hospital.listarCitas(); break;
                case 8:
                    hospital.agregarMedicamento(new Medicamento(
                        leerTexto("Código: "), leerTexto("Nombre: "),
                        leerTexto("Descripción: "), leerEntero("Stock: ")));
                    System.out.println("Medicamento registrado.");
                    break;
                case 9: hospital.listarMedicamentos(); break;
                case 10:
                    Paciente pe = hospital.buscarPaciente(leerTexto("Código del paciente: "));
                    if (pe == null) System.out.println("Paciente no encontrado.");
                    else { hospital.ponerEnEspera(pe); System.out.println("Paciente agregado a espera."); }
                    break;
                case 11:
                    Paciente atendido = hospital.atenderSiguiente();
                    System.out.println(atendido == null ? "La cola está vacía." : "Atendiendo: " + atendido);
                    break;
                case 12: hospital.mostrarEspera(); break;
                case 13: hospital.mostrarIndice(); break;
                case 0: System.out.println("Saliendo del sistema."); break;
                default: System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private static void registrarPaciente(Hospital h) {
        Paciente p = new Paciente(leerTexto("DNI: "), leerTexto("Nombres: "),
            leerTexto("Apellidos: "), leerEntero("Edad: "), leerTexto("Teléfono: "),
            leerTexto("Código paciente: "), leerTexto("Enfermedad: "), leerTexto("Tipo de sangre: "));
        System.out.println(h.registrarPaciente(p) ? "Paciente registrado." : "No se pudo registrar: arreglo lleno.");
    }
    private static void registrarMedico(Hospital h) {
        Medico m = new Medico(leerTexto("DNI: "), leerTexto("Nombres: "),
            leerTexto("Apellidos: "), leerEntero("Edad: "), leerTexto("Teléfono: "),
            leerTexto("Código médico: "), leerTexto("Especialidad: "), leerTexto("Turno: "));
        System.out.println(h.registrarMedico(m) ? "Médico registrado." : "No se pudo registrar: arreglo lleno.");
    }
    private static void registrarCita(Hospital h) {
        Paciente p = h.buscarPaciente(leerTexto("Código del paciente: "));
        if (p == null) { System.out.println("Primero registre al paciente."); return; }
        // Para mantener el ejemplo simple, se solicita el código de un médico del listado.
        h.listarMedicos();
        System.out.println("Ingrese los datos de la cita y confirme el médico con el docente/versión ampliada.");
        System.out.println("Esta opción se completa cuando se incorpore la búsqueda de médicos por código.");
    }
    private static String leerTexto(String mensaje) {
        System.out.print(mensaje); return sc.nextLine().trim();
    }
    private static int leerEntero(String mensaje) {
        while (true) {
            try { return Integer.parseInt(leerTexto(mensaje)); }
            catch (NumberFormatException e) { System.out.println("Ingrese un número entero válido."); }
        }
    }
}