package estructuras;
public class ArbolABB<T> {
    private static class Nodo<E> {
        String clave; E dato; Nodo<E> izq,der;
        Nodo(String clave,E dato) { this.clave=clave; this.dato=dato; }
    }
    private Nodo<T> raiz;
    public void insertar(String clave,T dato) { raiz=insertar(raiz,clave,dato); }
    private Nodo<T> insertar(Nodo<T> n,String c,T d) {
        if(n==null) return new Nodo<T>(c,d);
        int cmp=c.compareToIgnoreCase(n.clave);
        if(cmp<0) n.izq=insertar(n.izq,c,d);
        else if(cmp>0) n.der=insertar(n.der,c,d);
        else n.dato=d;
        return n;
    }
    public T buscar(String clave) {
        Nodo<T> n=raiz;
        while(n!=null) {
            int cmp=clave.compareToIgnoreCase(n.clave);
            if(cmp==0) return n.dato;
            n=cmp<0?n.izq:n.der;
        }
        return null;
    }
    public void inorden() { inorden(raiz); }
    private void inorden(Nodo<T> n) {
        if(n!=null) { inorden(n.izq); System.out.println(n.clave+" -> "+n.dato); inorden(n.der); }
    }
}