package sistemahospitalario;

public class Atencion {
    private String codigo, fecha, diagnostico, tratamiento;
    private Paciente paciente;
    private Medico medico;

    public Atencion(String codigo, String fecha, String diagnostico, String tratamiento,
                    Paciente paciente, Medico medico) {
        this.codigo=codigo; this.fecha=fecha; this.diagnostico=diagnostico;
        this.tratamiento=tratamiento; this.paciente=paciente; this.medico=medico;
    }
    @Override public String toString() {
        return codigo + " | " + fecha + " | Paciente: " + paciente.getNombres()
                + " | Médico: " + medico.getNombres() + " | Diagnóstico: " + diagnostico
                + " | Tratamiento: " + tratamiento;
    }
}