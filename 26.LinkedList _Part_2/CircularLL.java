
public class CircularLL {

    // Node class
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head = null;
    Node tail = null;
    int size = 0;

    // 1. Insert at beginning
    public void addFirst(int data) {

        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            tail.next = head;
            size++;
            return;
        }

        newNode.next = head;
        head = newNode;
        tail.next = head;

        size++;
    }

    // 2. Insert at a given index
    public void addMiddle(int index, int data) {

        if (index < 0 || index > size) {
            System.out.println("Invalid index");
            return;
        }

        if (index == 0) {
            addFirst(data);
            return;
        }

        if (index == size) {
            addLast(data);
            return;
        }

        Node newNode = new Node(data);
        Node temp = head;

        for (int i = 0; i < index - 1; i++) {
            temp = temp.next;
        }

        newNode.next = temp.next;
        temp.next = newNode;

        size++;
    }

    // 3. Insert at end
    public void addLast(int data) {

        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            tail.next = head;
            size++;
            return;
        }

        tail.next = newNode;
        tail = newNode;
        tail.next = head;

        size++;
    }

    // 4. Delete first node
    public void removeFirst() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head == tail) {
            head = tail = null;
            size--;
            return;
        }

        head = head.next;
        tail.next = head;

        size--;
    }

    // 5. Delete last node
    public void removeLast() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head == tail) {
            head = tail = null;
            size--;
            return;
        }

        Node temp = head;

        while (temp.next != tail) {
            temp = temp.next;
        }

        temp.next = head;
        tail = temp;

        size--;
    }

    // 6. Delete at a given index
    public void removeMiddle(int index) {

        if (index < 0 || index >= size) {
            System.out.println("Invalid index");
            return;
        }

        if (index == 0) {
            removeFirst();
            return;
        }

        if (index == size - 1) {
            removeLast();
            return;
        }

        Node temp = head;

        for (int i = 0; i < index - 1; i++) {
            temp = temp.next;
        }

        temp.next = temp.next.next;

        size--;
    }

    // 7. Print linked list
    public void print() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = head;

        do {
            System.out.print(temp.data + " -> ");
            temp = temp.next;

        } while (temp != head);

        System.out.println("(back to head)");
    }

    // 8. Get size
    public int getSize() {
        return size;
    }

    // Main method
    public static void main(String[] args) {

        CircularLL ll = new CircularLL();

        // Insertion
        ll.addFirst(20);
        ll.addFirst(10);
        ll.addLast(40);
        ll.addMiddle(2, 30);

        System.out.println("After insertion:");
        ll.print();

        System.out.println("Size: " + ll.getSize());

        // Delete first
        ll.removeFirst();

        System.out.println("\nAfter deleting first:");
        ll.print();

        // Delete last
        ll.removeLast();

        System.out.println("\nAfter deleting last:");
        ll.print();

        // Delete any node (index 1)
        ll.removeMiddle(1);

        System.out.println("\nAfter deleting index 1:");
        ll.print();

        System.out.println("Final size: " + ll.getSize());
    }
}
