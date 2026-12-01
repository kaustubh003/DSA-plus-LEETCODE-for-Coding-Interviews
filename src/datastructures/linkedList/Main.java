package datastructures.linkedList;

public class Main {
    public static void main(String[] args) {
        LinkedList linkedList = new LinkedList(2);
        linkedList.append(1);

        // (2) Items - Returns 2 Node
        System.out.println(linkedList.removeFirst().value);
        // (1) Item - Returns 1 Node
        System.out.println(linkedList.removeFirst().value);
        // (0) Items - Returns null
        System.out.println(linkedList.removeFirst());

    }
}
