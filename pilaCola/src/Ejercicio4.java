public class Ejercicio4 {
    public static void main(String[] args) {
        Cola cola = new Cola();
        cola.enqueue(101);
        cola.enqueue(102);
        cola.enqueue(103);

        System.out.println("Se atendió a " + cola.dequeue());
        cola.enqueue(104);

        System.out.println("Siguiente " + cola.getfirst());
        System.out.println("El ultimo es " + cola.peek());
    }
}
