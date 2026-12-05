public class Ejercicio2 {
    public static void main(String[] args) {
        PilaChar pila = new PilaChar();
        pila.push('J');
        pila.push('A');
        pila.push('V');
        pila.push('A');

        String palabra = "";
        palabra = palabra + pila.pop();
        palabra = palabra + pila.pop();
        palabra = palabra + pila.pop();
        palabra = palabra + pila.pop();

        System.out.println(palabra);
    }
}
