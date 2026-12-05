public class SimpleList {
    public Node head;

    public SimpleList(){
        head=null;

    }
    public void insertAtStart(int data){
        Node newNode= new Node(data);
        newNode.next=head;//null
        this.head=newNode;
    }
    public void showList(){
        Node aux = head;
        while(aux!=null){
            System.out.print(aux.data+" ");
            aux=aux.next;
        }
        System.out.println("Este es un separador lol");
    }
    public void insertAtLast(int data){
        Node newNode= new Node(data);//se crea un nodo suelto
        if(head==null){//verifica si hay alguien formado
            head=newNode;
        }else{
            Node aux = head;
            while(aux.next !=null){
                aux=aux.next;
            }
            aux.next=newNode;
        }
    }

}
