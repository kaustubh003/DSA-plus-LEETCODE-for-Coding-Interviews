package datastructures;

import datastructures.linkedList.LinkedList;

public class Main {
    public static void main(String[] args) {
        LinkedList linkedList = new LinkedList(1);
        linkedList.append(2);

        // (2) Items - Returns 2 Node
        System.out.println(linkedList.removeLast().value);
        // (1) Item - Returns 1 Node
        System.out.println(linkedList.removeLast().value);
        //(0) Item - Returns null
        System.out.println(linkedList.removeLast());

    }
}
