package sistemahospitalario;

public class Medico extends Persona {
    private String codigoMedico, especialidad, turno;

    public Medico(String dni, String nombres, String apellidos, int edad, String telefono,
                  String codigoMedico, String especialidad, String turno) {
        super(dni, nombres, apellidos, edad, telefono);
        this.codigoMedico = codigoMedico; this.especialidad = especialidad; this.turno = turno;
    }
    public String getCodigoMedico() { return codigoMedico; }
    public String getEspecialidad() { return especialidad; }
    public String getTurno() { return turno; }
    @Override public String toString() {
        return "Médico " + codigoMedico + " | " + super.toString()
                + " | Especialidad: " + especialidad + " | Turno: " + turno;
    }
}