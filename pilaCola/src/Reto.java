public class Reto {
    public static void main(String[] args) {
        //(())
        PilaChar pila = new PilaChar();
        pila.push('(');
        pila.push('(');
        pila.pop();
        pila.pop();

        if (pila.tope == -1) {
            System.out.println("(()) esta balanceado");
        } else {
            System.out.println("(()) no esta balanceado");
        }

        //(()
        PilaChar pila2 = new PilaChar();
        pila2.push('(');
        pila2.push('(');
        pila2.pop();

        if (pila2.tope == -1) {
            System.out.println("(() esta balanceado");
        } else {
            System.out.println("(() no esta balanceado");
        }
    }
}