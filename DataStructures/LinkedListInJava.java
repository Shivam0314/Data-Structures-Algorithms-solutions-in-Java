package DataStructures;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class LinkedListInJava {

    public static void main(String[] args) {

        Node n1 = new Node(10);
        Node n2 = new Node(20);
        Node n3 = new Node(30);
        Node n4 = new Node(40);
        Node n5 = new Node(50);

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;

        Node head = n1;
        System.out.println("=== Traverse LinkedList === ");
        printLinkedList(head);

        head = insertNodeAtStart(head, 5);
        System.out.println("\n\n=== Added node at the start of the LinkedList === ");
        printLinkedList(head);

        head = inserNodeAtEnd(head, 60);
        System.out.println("\n\n=== Added node at the end of the LinkedList === ");
        printLinkedList(head);


        head = insertNodeInMiddle(head, 55, 5);
        System.out.println("\n\n=== Added node in the middle of the LinkedList === ");
        printLinkedList(head);

    }

    // Traverse LinkedList
    public static void printLinkedList(Node head) {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }
        System.out.print("null");
    }

    // Insert at the Start of the LinkedList
    public static Node insertNodeAtStart(Node head, int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        return newNode;

    }

    // Insert at the End of the LinkedList
    public static Node inserNodeAtEnd(Node head, int data) {
        Node newNode = new Node(data);

        if (head == null) {
            return newNode;
        }

        Node currNode = head;
        while (currNode.next != null) {
            currNode = currNode.next;
        }

        currNode.next = newNode;
        return head;
    }

    // Insert in the Middle of the LinkedList
    public static Node insertNodeInMiddle(Node head, int data, int pos) {

        if (pos == 0) {
            insertNodeAtStart(head, data);
        }

        Node newNode = new Node(data);

        Node currNode = head;

        for (int i = 0; i < pos - 1; i++) {
            currNode = currNode.next;
        }

        if (currNode == null) {
            System.out.println("Position out of bounds!");
            return head;
        }

        newNode.next = currNode.next;

        currNode.next = newNode;

        return head;
    }

}
