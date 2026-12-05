public class Ejercicio5 {
    public static void main(String[] args) {
        Cola cola = new Cola();
        cola.enqueue(11);
        cola.enqueue(12);
        cola.enqueue(13);

        System.out.println("Sale el " + cola.dequeue());
        System.out.println("Sale el " + cola.dequeue());
        System.out.println("Sigue el " + cola.peek());
    }
}
