import org.w3c.dom.Node;

public class LinkedL_intro {

    // should not be accessed outside the class.. so declared as private

    private Node head;
    private Node tail;
    // size of Linked List
    private int size;

    // creates a linked list of size 0
    public LinkedL_intro() {

        this.size = 0;
    }

    public void knowlen(){
        System.out.println(size);
    }



    // this method inserts the nodes to first in a Linked-List
    public void firstinsert(int val){
        Node node1 = new Node(val);
        node1.next = head;
        // wrong one -> node1 = head -> this makes the node1 and head  as null
        // correct one -> new head will be node1
        head = node1;

        if(tail == null){
           //  head = tail; -> this is also wrong, this is a condition where, when tail is null we should assign the,
            // tail element to the head ... but here we made head=tail , which makes the head = null ... we are assigning
            // tail not the head (bcoz head is already assigned) .
              tail = head;
        }

        // when a new node is added to the linked list the size is increemented to 1
        size++;
    }

    public void insertlast(int val){

        if(tail==null){
            firstinsert(val);
            return;
        }

        Node node2 = new Node(val);
        tail.next = node2;
        tail = node2;
        size+=1;

    }

    public void insertbyindex(int val,int index){

        if(index==0){
            firstinsert(val);
            return;
        }

        if(index==size){
            insertlast(val);
            return;
        }

       Node temp = head;
        for (int i = 1; i < index ; i++) {
            temp = temp.next;
        }

        //alternate
        Node node2 = new Node(val);
        node2.next = temp.next;
        temp.next = node2;

        /*
        Node node2 = new Node(val,temp.next);
        */
       // temp.next = node2;
        size+=1;
    }

    public int delete_first(){

        int val = head.value;
        head = head.next;

        if(head == null){
            tail = null;
        }
        size-=1;
        return val;
    }

    public int delete_last(){

        if(size<=1){
            return delete_first();
        }

        Node temp = head;
        for(int i = 1; i <= size-2 ; i++) {
            temp = temp.next;
        }
        int val = tail.value;
        tail = temp;
        tail.next = null;

       size-=1;
       return val;
    }

    public int Delete(int index){

        if(index == 0){
            return delete_first();
        }

        if(index == size-1){
            return delete_last();
        }

        Node temp = head;
        for (int i = 1; i < index ; i++) {
            temp = temp.next;
        }
        int val = temp.next.value;
        temp.next = temp.next.next;
        size-=1;

        return val;
    }

    public int Find(int value){
        Node temp = head;
        while(temp!=null){
            if(temp.value == value){
                return temp.value;
            }
            temp = temp.next;
        }
        return -1;
    }

    public Node rev(){


        if(head == null || head.next==null){
            return head;
        }

        Node first = head;
        Node temp = head.next;

        while(temp!=null){

            Node n1 = new Node(temp.value);
            n1.next = head;
            head = n1;
            temp = temp.next;
        }
       first.next = null;
       return head;
    }

 public Node remove(int val){

        if(head == null){
            return head;
        }

        Node temp1 = head;
        Node temp2 = head.next;

        while(temp2!=null){

            if(head.value == val){
                head = head.next;
                temp1 = temp1.next;
                temp2 = temp2.next;
            }

            else if(temp2.value == val){
                temp1.next = temp2.next;
                temp2 = temp2.next;
            }

            else{
                temp1 = temp1.next;
                temp2 = temp2.next;
            }
        }

        if(head.value == val){
            head = head.next;
        }

       return head;


 }




    // this method displays the elements in a linked List
    public void display(){

        // head node is taken as a copy to temp node , as head should not move across the linked list ,
        // there must be only one head (first element in a LL) ..head should not get modified if the structure
        // of the linked list is not modified
        Node temp = head;
        while (temp != null){
            System.out.print(temp.value + "->");
            temp = temp.next;
        }
        System.out.println("END OF LINKED LIST");
    }


    private class Node{
         private int value;
         // this next variable (of type node) refers to the immediate next node
         private Node next;

         // this constructor creates a node and set's it's value,
         // when an object is created to the Node class
         public Node(int value) {
            this.value = value;
        }

        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }



}
