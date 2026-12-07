package FastAndSlowPointers;

class Node{

    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }

}

public class LinkedListCycle {


    public static void main(String[] args) {


        Node n1 = new Node(10);
        Node n2 = new Node(20);
        Node n3 = new Node(30);
        Node n4 = new Node(40);

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n2;

        System.out.println("Output : " + hasCycle(n1));
        

    }


    public static boolean hasCycle(Node head){

        if(head == null || head.next == null){
            return false;
        }

        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast){
                return true;
            }
        }


        return false;

    }
    
}
