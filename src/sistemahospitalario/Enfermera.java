package sistemahospitalario;

public class Enfermera extends Persona {
    private String codigoEnfermera, area;

    public Enfermera(String dni, String nombres, String apellidos, int edad, String telefono,
                     String codigoEnfermera, String area) {
        super(dni, nombres, apellidos, edad, telefono);
        this.codigoEnfermera = codigoEnfermera; this.area = area;
    }
    public String getCodigoEnfermera() { return codigoEnfermera; }
    public String getArea() { return area; }
    @Override public String toString() {
        return "Enfermera " + codigoEnfermera + " | " + super.toString() + " | Área: " + area;
    }
}