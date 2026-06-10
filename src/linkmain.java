public class linkmain {
    static void main(String[] args) {
       Node1 obj1 = new Node1(1);
       obj1.next = new Node1(2);
       obj1.next.next = new Node1(3);
       obj1.next.next.next = new Node1(4);

       obj1.traverse(obj1);
       obj1.head = obj1.insertatfirst(obj1,10);
       obj1.traverse(obj1);
    }
}
