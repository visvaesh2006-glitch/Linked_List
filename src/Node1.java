import OPS.obj;

public class Node1 {

        int data;
        Node1 head;
        Node1 tail;
        Node1 next;

        public Node1(int data) {
            this.data = data;
            this.next = null;
        }

        public Node1(int data1, int data2) {
            this.data = data1;
            this.next.data = data2;
        }


        public void traverse(Node1 head) {

            Node1 temp = head;

            while (temp != null) {
                System.out.print(temp.data);


                if (temp.next != null) {
                    System.out.print(" -> ");
                }
                temp = temp.next;
            }
        }


        // insert first
        public Node1 insertatfirst(Node1 head,int data){

            Node1 obj = new Node1(data);

            if(head == null){
                return obj;
            }

            obj.next = head;
            return obj;
        }
}






