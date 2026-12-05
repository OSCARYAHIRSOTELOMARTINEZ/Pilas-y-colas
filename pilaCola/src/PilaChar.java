public class PilaChar {
    char[] datos = new char[5];
    int tope;

    public PilaChar() {
        this.tope = -1;
    }

    public void push(char dato) {
        if (tope == 4) {
            System.out.println("Llegaste al límite");
            return;
        }
        tope += 1;
        datos[tope] = dato;
    }

    public char pop() {
        char valor = datos[tope];
        tope -= 1;
        return valor;
    }

    public char peek() {
        return datos[tope];
    }
}
