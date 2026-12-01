package datastructures.linkedList;

public class Main {
    public static void main(String[] args) {
        LinkedList linkedList = new LinkedList(11);
        linkedList.append(3);
        linkedList.append(23);
        linkedList.append(7);

        linkedList.set(1, 4);

        linkedList.printList();

    }
}
