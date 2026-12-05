public class Ejercicio3 {
    public static void main(String[] args) {
        PilaString pila = new PilaString();
        pila.push("Inicio");
        pila.push("Google");
        pila.push("YouTube");

        //primero
        System.out.println("Sales de " + pila.pop());
        System.out.println("Ahora " + pila.peek());

        //segundo
        System.out.println("Sales de " + pila.pop());
        System.out.println("Ahora " + pila.peek());
    }
}
