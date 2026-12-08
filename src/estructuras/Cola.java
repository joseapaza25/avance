package estructuras;
public class Cola<T> {
    private Nodo<T> frente, fin;
    public void encolar(T dato) {
        Nodo<T> n=new Nodo<T>(dato);
        if(fin==null) frente=fin=n;
        else { fin.siguiente=n; fin=n; }
    }
    public T desencolar() {
        if(frente==null) return null;
        T dato=frente.dato; frente=frente.siguiente;
        if(frente==null) fin=null; return dato;
    }
    public boolean estaVacia() { return frente==null; }
    public void mostrar() {
        if(estaVacia()) System.out.println("Cola vacía.");
        for(Nodo<T> a=frente;a!=null;a=a.siguiente) System.out.println(a.dato);
    }
}
