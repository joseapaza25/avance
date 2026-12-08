
package sistemahospitalario;

public class Paciente extends Persona {

    private String codigoPaciente;
    private String enfermedad;
    private String tipoSangre;

    public Paciente(String dni, String nombres,
                    String apellidos, int edad,
                    String telefono, String codigoPaciente,
                    String enfermedad, String tipoSangre) {

        super(dni, nombres, apellidos, edad, telefono);

        this.codigoPaciente = codigoPaciente;
        this.enfermedad = enfermedad;
        this.tipoSangre = tipoSangre;
    }

    public String getCodigoPaciente() {
        return codigoPaciente;
    }

    public String getEnfermedad() {
        return enfermedad;
    }

    public String getTipoSangre() {
        return tipoSangre;
    }

    @Override
    public String toString() {
        return "Paciente: " + codigoPaciente
                + " | " + super.toString()
                + " | Enfermedad: " + enfermedad
                + " | Sangre: " + tipoSangre;
    }
}
