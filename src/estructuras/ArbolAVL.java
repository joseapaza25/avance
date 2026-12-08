package estructuras;
public class ArbolAVL<T> {
    private static class Nodo<E> {
        String clave; E dato; Nodo<E> izq,der; int altura=1;
        Nodo(String c,E d) { clave=c; dato=d; }
    }
    private Nodo<T> raiz;
    private int altura(Nodo<T> n) { return n==null?0:n.altura; }
    private int balance(Nodo<T> n) { return n==null?0:altura(n.izq)-altura(n.der); }
    private void actualizar(Nodo<T> n) { n.altura=1+Math.max(altura(n.izq),altura(n.der)); }
    private Nodo<T> rotarDerecha(Nodo<T> y) {
        Nodo<T> x=y.izq, t=x.der; x.der=y; y.izq=t; actualizar(y); actualizar(x); return x;
    }
    private Nodo<T> rotarIzquierda(Nodo<T> x) {
        Nodo<T> y=x.der, t=y.izq; y.izq=x; x.der=t; actualizar(x); actualizar(y); return y;
    }
    public void insertar(String clave,T dato) { raiz=insertar(raiz,clave,dato); }
    private Nodo<T> insertar(Nodo<T> n,String c,T d) {
        if(n==null) return new Nodo<T>(c,d);
        int cmp=c.compareToIgnoreCase(n.clave);
        if(cmp<0) n.izq=insertar(n.izq,c,d);
        else if(cmp>0) n.der=insertar(n.der,c,d);
        else { n.dato=d; return n; }
        actualizar(n); int b=balance(n);
        if(b>1 && c.compareToIgnoreCase(n.izq.clave)<0) return rotarDerecha(n);
        if(b<-1 && c.compareToIgnoreCase(n.der.clave)>0) return rotarIzquierda(n);
        if(b>1 && c.compareToIgnoreCase(n.izq.clave)>0) { n.izq=rotarIzquierda(n.izq); return rotarDerecha(n); }
        if(b<-1 && c.compareToIgnoreCase(n.der.clave)<0) { n.der=rotarDerecha(n.der); return rotarIzquierda(n); }
        return n;
    }
    public T buscar(String c) {
        Nodo<T> n=raiz;
        while(n!=null) {
            int cmp=c.compareToIgnoreCase(n.clave);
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