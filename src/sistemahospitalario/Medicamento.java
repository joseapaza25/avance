package sistemahospitalario;

public class Medicamento {
    private String codigo, nombre, descripcion;
    private int stock;
    public Medicamento(String codigo, String nombre, String descripcion, int stock) {
        this.codigo=codigo; this.nombre=nombre; this.descripcion=descripcion; this.stock=stock;
    }
    public String getCodigo() { return codigo; }
    public int getStock() { return stock; }
    public void agregarStock(int cantidad) { if (cantidad > 0) stock += cantidad; }
    public boolean retirarStock(int cantidad) {
        if (cantidad <= 0 || cantidad > stock) return false;
        stock -= cantidad; return true;
    }
    @Override public String toString() {
        return codigo + " | " + nombre + " | " + descripcion + " | Stock: " + stock;
    }
}