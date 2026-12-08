package estructuras;
public class ListaDoble<T> {
    private Nodo<T> cabeza, cola;
    public void insertar(T dato) {
        Nodo<T> n=new Nodo<T>(dato);
        if(cabeza==null) cabeza=cola=n;
        else { cola.siguiente=n; n.anterior=cola; cola=n; }
    }
    public void mostrarAdelante() {
        Nodo<T> a=cabeza; while(a!=null) { System.out.println(a.dato); a=a.siguiente; }
    }
    public void mostrarAtras() {
        Nodo<T> a=cola; while(a!=null) { System.out.println(a.dato); a=a.anterior; }
    }
}