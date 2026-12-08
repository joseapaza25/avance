package estructuras;
public class ListaCircular<T> {
    private Nodo<T> ultimo;
    public void insertar(T dato) {
        Nodo<T> n=new Nodo<T>(dato);
        if(ultimo==null) { ultimo=n; n.siguiente=n; }
        else { n.siguiente=ultimo.siguiente; ultimo.siguiente=n; ultimo=n; }
    }
    public void mostrar() {
        if(ultimo==null) { System.out.println("Lista vacía."); return; }
        Nodo<T> a=ultimo.siguiente;
        do { System.out.println(a.dato); a=a.siguiente; } while(a!=ultimo.siguiente);
    }
}