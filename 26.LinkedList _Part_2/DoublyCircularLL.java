
public class DoublyCircularLL {

    // Node class
    class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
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

            head.next = head;
            head.prev = head;

            size++;
            return;
        }

        newNode.next = head;
        newNode.prev = tail;

        head.prev = newNode;
        tail.next = newNode;

        head = newNode;

        size++;
    }

    // 2. Insert at given index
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

        Node temp = head;

        for (int i = 0; i < index - 1; i++) {
            temp = temp.next;
        }

        Node newNode = new Node(data);

        newNode.next = temp.next;
        newNode.prev = temp;

        temp.next.prev = newNode;
        temp.next = newNode;

        size++;
    }

    // 3. Insert at end
    public void addLast(int data) {

        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;

            head.next = head;
            head.prev = head;

            size++;
            return;
        }

        newNode.prev = tail;
        newNode.next = head;

        tail.next = newNode;
        head.prev = newNode;

        tail = newNode;

        size++;
    }

    // 4. Delete first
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

        head.prev = tail;
        tail.next = head;

        size--;
    }

    // 5. Delete last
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

        tail = tail.prev;

        tail.next = head;
        head.prev = tail;

        size--;
    }

    // 6. Delete at given index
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

        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }

        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;

        size--;
    }

    // 7. Print forward
    public void printForward() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = head;

        do {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;

        } while (temp != head);

        System.out.println("(back to head)");
    }

    // Print backward
    public void printBackward() {

        if (tail == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = tail;

        do {
            System.out.print(temp.data + " <-> ");
            temp = temp.prev;

        } while (temp != tail);

        System.out.println("(back to tail)");
    }

    // 8. Get size
    public int getSize() {
        return size;
    }

    // Main method
    public static void main(String[] args) {

        DoublyCircularLL ll = new DoublyCircularLL();

        // Insertion
        ll.addFirst(20);
        ll.addFirst(10);
        ll.addLast(40);
        ll.addMiddle(2, 30);

        System.out.println("Forward:");
        ll.printForward();

        System.out.println("Backward:");
        ll.printBackward();

        System.out.println("Size: " + ll.getSize());

        // Delete first
        ll.removeFirst();

        System.out.println("\nAfter deleting first:");
        ll.printForward();

        // Delete last
        ll.removeLast();

        System.out.println("\nAfter deleting last:");
        ll.printForward();

        // Delete any node
        ll.removeMiddle(1);

        System.out.println("\nAfter deleting index 1:");
        ll.printForward();

        System.out.println("Final size: " + ll.getSize());
    }
}
