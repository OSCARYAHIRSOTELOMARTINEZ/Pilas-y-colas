public class Pila {
    int[] datos = new int[5];
    int tope;

    public Pila() {
        this.tope = -1;
    }

    public void push(int dato) {
        if (tope == 4) {
            System.out.println("Llegaste al límite");
            return;
        }
        tope += 1;
        datos[tope] = dato;
    }

    public int pop() {
        int valor = datos[tope];
        tope -= 1;
        return valor;
    }

    public int peek() {
        return datos[tope];
    }
}
