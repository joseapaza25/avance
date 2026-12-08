package estructuras;
import sistemahospitalario.Medico;

public class ArregloMedicos {
    private Medico[] datos; private int cantidad;
    public ArregloMedicos(int capacidad) { datos = new Medico[capacidad]; }
    public boolean insertar(Medico m) {
        if (cantidad == datos.length) return false;
        datos[cantidad++] = m; return true;
    }
    public Medico buscar(String codigo) {
        for (int i=0;i<cantidad;i++)
            if (datos[i].getCodigoMedico().equalsIgnoreCase(codigo)) return datos[i];
        return null;
    }
    public void listar() {
        if (cantidad==0) System.out.println("No hay médicos.");
        for (int i=0;i<cantidad;i++) System.out.println(datos[i]);
    }
}