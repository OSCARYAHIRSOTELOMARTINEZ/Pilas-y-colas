public class app {
    public static void main(String[] args) throws Exception{
        Cola cola = new Cola();
        cola.enqueue(5);
        cola.enqueue(30);
        System.out.println(cola.peek());
        cola.enqueue(10);
        System.out.println(cola.peek());
        System.out.println(cola.getfirst());
        cola.enqueue(7);
        cola.enqueue(20);
        System.out.println(cola.isEmpty());
        cola.enqueue(100);
        cola.dequeue();
        System.out.println(cola.getfirst());

    }
}
