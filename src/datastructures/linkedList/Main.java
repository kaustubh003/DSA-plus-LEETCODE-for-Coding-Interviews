package datastructures.linkedList;

public class Main {
    public static void main(String[] args) {
        LinkedList linkedList = new LinkedList(0);
        linkedList.append(1);
        linkedList.append(2);
        linkedList.append(3);

        System.out.println(linkedList.get(2).value + "\n");

        linkedList.printList();

    }
}
