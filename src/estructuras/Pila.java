package estructuras;
public class Pila<T> {
    private Nodo<T> cima;
    public void push(T dato) { Nodo<T> n=new Nodo<T>(dato); n.siguiente=cima; cima=n; }
    public T pop() {
        if(cima==null) return null;
        T dato=cima.dato; cima=cima.siguiente; return dato;
    }
    public T peek() { return cima==null ? null : cima.dato; }
    public boolean estaVacia() { return cima==null; }
}