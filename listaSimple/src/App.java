public class App {
    public static void main(String[] args) throws Exception{

        Node n1= new Node(10);
        Node n2= new Node(5);
        Node n3= new Node(40);

        n1.next=n2;
        n2.next=n3;
      //  System.out.println(n1.data);
        //System.out.println(n1.next.data);
        //System.out.println(n1.next.next.data);

        SimpleList list=new SimpleList();

        //list.insertAtStart(10);
        //list.insertAtStart(5);
        //list.insertAtStart(40);

        list.insertAtLast(10);
        list.insertAtLast(5);
        list.insertAtLast(40);

        list.showList();
    }
}

