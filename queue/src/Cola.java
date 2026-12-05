public class Cola {
    int[] datos = new int[5];
    int inicio;
    int fin;

    public Cola() {
        this.inicio = 0;
        this.fin = -1;
    }

    public void enqueue(int dato) {
        if (fin == 4) {
            System.out.println("No puedes agregar mas elementos a la cola");
            return;
        }
        fin += 1;
        datos[fin] = dato;
    }

    public int peek() {
        return datos[fin];
    }

    public int getfirst() {
        return datos[inicio];
    }
    public int dequeue(){
        int valor = datos[inicio];
        inicio+=1;
        return valor;
    }
    public boolean isEmpty(){
        return fin<inicio;
    }
    public boolean isFull(){
        return  fin==4;
    }
}
