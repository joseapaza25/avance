package estructuras;
public class ListaSimple<T> {
    private Nodo<T> cabeza;
    public void insertar(T dato) {
        Nodo<T> n=new Nodo<T>(dato);
        if(cabeza==null) cabeza=n;
        else { Nodo<T> a=cabeza; while(a.siguiente!=null) a=a.siguiente; a.siguiente=n; }
    }
    public boolean eliminar(T dato) {
        if(cabeza==null) return false;
        if(cabeza.dato.equals(dato)) { cabeza=cabeza.siguiente; return true; }
        Nodo<T> a=cabeza;
        while(a.siguiente!=null && !a.siguiente.dato.equals(dato)) a=a.siguiente;
        if(a.siguiente==null) return false;
        a.siguiente=a.siguiente.siguiente; return true;
    }
    public void mostrar() {
        Nodo<T> a=cabeza; while(a!=null) { System.out.println(a.dato); a=a.siguiente; }
    }
}