package sistemahospitalario;

import java.util.ArrayList;
import estructuras.ArregloPacientes;
import estructuras.ArregloMedicos;
import estructuras.Cola;
import estructuras.Pila;
import estructuras.ArbolABB;

public class Hospital {
    private String nombre;
    private ArregloPacientes pacientes = new ArregloPacientes(100);
    private ArregloMedicos medicos = new ArregloMedicos(50);
    private ArrayList<Enfermera> enfermeras = new ArrayList<Enfermera>();
    private ArrayList<CitaMedica> citas = new ArrayList<CitaMedica>();
    private ArrayList<Medicamento> medicamentos = new ArrayList<Medicamento>();
    private Cola<Paciente> espera = new Cola<Paciente>();
    private Pila<String> operaciones = new Pila<String>();
    private ArbolABB<Paciente> indicePacientes = new ArbolABB<Paciente>();

    public Hospital(String nombre) { this.nombre = nombre; }
    public boolean registrarPaciente(Paciente p) {
        if (!pacientes.insertar(p)) return false;
        indicePacientes.insertar(p.getCodigoPaciente(), p);
        operaciones.push("Registró paciente " + p.getCodigoPaciente());
        return true;
    }
    public boolean registrarMedico(Medico m) {
        boolean ok = medicos.insertar(m);
        if (ok) operaciones.push("Registró médico " + m.getCodigoMedico());
        return ok;
    }
    public void registrarEnfermera(Enfermera e) { enfermeras.add(e); }
    public void registrarCita(CitaMedica c) { citas.add(c); }
    public void agregarMedicamento(Medicamento m) { medicamentos.add(m); }
    public Paciente buscarPaciente(String codigo) {
        Paciente p = pacientes.buscar(codigo);
        return p;
    }
    public void listarPacientes() { pacientes.listar(); }
    public void listarMedicos() { medicos.listar(); }
    public void listarCitas() {
        if (citas.isEmpty()) System.out.println("No hay citas registradas.");
        for (CitaMedica c : citas) System.out.println(c);
    }
    public void listarMedicamentos() {
        if (medicamentos.isEmpty()) System.out.println("No hay medicamentos.");
        for (Medicamento m : medicamentos) System.out.println(m);
    }
    public void ponerEnEspera(Paciente p) { espera.encolar(p); }
    public Paciente atenderSiguiente() { return espera.desencolar(); }
    public void mostrarEspera() { espera.mostrar(); }
    public void mostrarUltimaOperacion() {
        if (operaciones.estaVacia()) System.out.println("No hay operaciones.");
        else System.out.println("Última operación: " + operaciones.pop());
    }
    public void mostrarIndice() { indicePacientes.inorden(); }
    public String getNombre() { return nombre; }
}