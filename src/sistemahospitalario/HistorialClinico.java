package sistemahospitalario;

import java.util.ArrayList;

public class HistorialClinico {
    private Paciente paciente;
    private ArrayList<Atencion> atenciones = new ArrayList<Atencion>();

    public HistorialClinico(Paciente paciente) { this.paciente = paciente; }
    public void agregarAtencion(Atencion atencion) { atenciones.add(atencion); }
    public void mostrar() {
        System.out.println("HISTORIAL DE: " + paciente);
        if (atenciones.isEmpty()) System.out.println("Sin atenciones registradas.");
        for (Atencion a : atenciones) System.out.println(a);
    }
}