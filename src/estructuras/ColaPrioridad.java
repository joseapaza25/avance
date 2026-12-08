package estructuras;
import java.util.PriorityQueue;
import java.util.Comparator;

public class ColaPrioridad<T> {
    private static class Elemento<E> {
        E dato; int prioridad;
        Elemento(E dato,int prioridad) { this.dato=dato; this.prioridad=prioridad; }
    }
    private PriorityQueue<Elemento<T>> cola = new PriorityQueue<Elemento<T>>(
        Comparator.comparingInt(e -> e.prioridad));
    public void encolar(T dato,int prioridad) { cola.add(new Elemento<T>(dato,prioridad)); }
    public T desencolar() { Elemento<T> e=cola.poll(); return e==null?null:e.dato; }
    public boolean estaVacia() { return cola.isEmpty(); }
}