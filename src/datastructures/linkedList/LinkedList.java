package datastructures.linkedList;

public class LinkedList {

    private Node head;
    private Node tail;
    private int length;

    public class Node {
        public int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    public LinkedList(int value) {
        Node newNode = new Node(value);
        this.head = newNode;
        this.tail = newNode;
        this.length = 1;
    }

    public void getHead() {
        System.out.println("Head: " + this.head.value);
    }

    public void getTail() {
        System.out.println("Tail: " + this.tail.value);
    }

    public void getLength() {
        System.out.println("Length: " + this.length);
    }

    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.value);
            temp = temp.next;
        }
    }

    public void append(int value) {
        Node newNode = new Node(value);
        if (this.length == 0) {
            this.head = newNode;
            this.tail = newNode;
        } else {
            this.tail.next = newNode;
            this.tail = newNode;
        }
        length++;
    }

    public Node removeLast() {
        if (this.length == 0)
            return null;
        Node temp = this.head;
        Node prev = this.head;
        while (temp.next != null) {
            prev = temp;
            temp = temp.next;
        }
        this.tail = prev;
        this.tail.next = null;
        this.length--;
        if (this.length == 0) {
            this.head = null;
            this.tail = null;
        }
        return temp;
    }

    public void prepend(int value) {
        Node newNode = new Node(value);
        if (this.length == 0)
            this.tail = newNode;
        else
            newNode.next = this.head;
        this.head = newNode;
        length++;
    }

    public Node removeFirst() {
        if (this.length == 0)
            return null;
        Node temp = this.head;
        this.head = this.head.next;
        temp.next = null;
        length--;
        if (length == 0)
            this.tail = null;
        return temp;
    }

    public Node get(int index) {
        if (this.length == 0 || index < 0 || index >= this.length)
            return null;
        Node temp = this.head;
        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }
        return temp;
    }

    public boolean set(int index, int value) {
        Node temp = this.get(index);
        if (temp == null)
            return false;
        temp.value = value;
        return true;
    }
}