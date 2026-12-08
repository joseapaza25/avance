package estructuras;
import sistemahospitalario.Paciente;

public class ArregloPacientes {
    private Paciente[] datos; private int cantidad;
    public ArregloPacientes(int capacidad) { datos = new Paciente[capacidad]; }
    public boolean insertar(Paciente p) {
        if (cantidad == datos.length) return false;
        datos[cantidad++] = p; return true;
    }
    public Paciente buscar(String codigo) {
        for (int i=0;i<cantidad;i++)
            if (datos[i].getCodigoPaciente().equalsIgnoreCase(codigo)) return datos[i];
        return null;
    }
    public void listar() {
        if (cantidad==0) System.out.println("No hay pacientes.");
        for (int i=0;i<cantidad;i++) System.out.println(datos[i]);
    }
    public int getCantidad() { return cantidad; }
}