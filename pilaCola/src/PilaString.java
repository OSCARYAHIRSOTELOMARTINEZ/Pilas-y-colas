public class PilaString {
    String[] datos = new String[5];
    int tope;

    public PilaString() {
        this.tope = -1;
    }

    public void push(String dato) {
        if (tope == 4) {
            System.out.println("Llegaste al límite");
            return;
        }
        tope += 1;
        datos[tope] = dato;
    }

    public String pop() {
        String valor = datos[tope];
        tope -= 1;
        return valor;
    }

    public String peek() {
        return datos[tope];
    }
}
