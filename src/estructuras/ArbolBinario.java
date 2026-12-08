package estructuras;
public class ArbolBinario<T> {
    public static class NodoArbol<E> {
        public E dato; public NodoArbol<E> izquierdo, derecho;
        public NodoArbol(E dato) { this.dato=dato; }
    }
    private NodoArbol<T> raiz;
    public void establecerRaiz(T dato) { raiz=new NodoArbol<T>(dato); }
    public NodoArbol<T> getRaiz() { return raiz; }
    public void preorden() { preorden(raiz); }
    private void preorden(NodoArbol<T> n) {
        if(n!=null) { System.out.println(n.dato); preorden(n.izquierdo); preorden(n.derecho); }
    }
    public void inorden() { inorden(raiz); }
    private void inorden(NodoArbol<T> n) {
        if(n!=null) { inorden(n.izquierdo); System.out.println(n.dato); inorden(n.derecho); }
    }
    public void postorden() { postorden(raiz); }
    private void postorden(NodoArbol<T> n) {
        if(n!=null) { postorden(n.izquierdo); postorden(n.derecho); System.out.println(n.dato); }
    }
}