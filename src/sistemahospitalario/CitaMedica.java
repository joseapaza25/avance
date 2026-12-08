package sistemahospitalario;

public class CitaMedica {
    private String codigo, fecha, hora, motivo;
    private Paciente paciente;
    private Medico medico;

    public CitaMedica(String codigo, String fecha, String hora, String motivo, Paciente paciente, Medico medico) {
        this.codigo=codigo; this.fecha=fecha; this.hora=hora; this.motivo=motivo;
        this.paciente=paciente; this.medico=medico;
    }
    public String getCodigo() { return codigo; }
    public Paciente getPaciente() { return paciente; }
    public Medico getMedico() { return medico; }
    @Override public String toString() {
        return codigo + " | " + fecha + " " + hora + " | " + paciente.getNombres()
                + " con Dr. " + medico.getNombres() + " | Motivo: " + motivo;
    }
}