package sistemahospitalario;

public abstract class Persona {
    protected String dni, nombres, apellidos, telefono;
    protected int edad;

    public Persona(String dni, String nombres, String apellidos, int edad, String telefono) {
        this.dni = dni; this.nombres = nombres; this.apellidos = apellidos;
        this.edad = edad; this.telefono = telefono;
    }
    public String getDni() { return dni; }
    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }
    public int getEdad() { return edad; }
    public String getTelefono() { return telefono; }
    @Override public String toString() {
        return dni + " | " + nombres + " " + apellidos + " | Edad: " + edad + " | Tel: " + telefono;
    }
}