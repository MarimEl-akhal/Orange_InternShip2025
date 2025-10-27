import implementations.BasicLinkedList;
import implementations.SimpleNode;
import interfaces.ListNode;
import interfaces.MyLinkedList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
// TODO: create nodes and lists to test your implementation
        MyLinkedList myLinkedList = new BasicLinkedList();
        myLinkedList.addFirst(30);
        myLinkedList.addFirst(20);
        myLinkedList.addFirst(10);
        myLinkedList.addLast(50);
        myLinkedList.print();

        System.out.println("Is contains 50 " + myLinkedList.contains(50));
        System.out.println("Is contains 40 " + myLinkedList.contains(40));

        System.out.println("Is empty: " + myLinkedList.isEmpty());

        System.out.println("Size: " + myLinkedList.size());

//        myLinkedList.clear();

        Integer removedFirst = myLinkedList.removeFirst();
        System.out.println("Removed first: " + removedFirst);
        myLinkedList.print();

        Integer removedLast = myLinkedList.removeLast();
        System.out.println("Removed last: " + removedLast);
        myLinkedList.print();

        ListNode node1 = new SimpleNode(100);
        ListNode node2 = new SimpleNode(200);
        ListNode node3 = new SimpleNode(300);
        node1.setNext(node2);
        node2.setNext(node3);
        MyLinkedList listFromNode = new BasicLinkedList(node1);
        listFromNode.print();



//        // Example skeleton (uncomment after you implement):
//         MyLinkedList list = new BasicLinkedList();
//         list.addFirst(2);
//         list.addFirst(1);
//         list.addLast(3);
//         list.addLast(4);
//         list.print(); // Expected: 1 -> 2 -> 3
//
//         Integer first = list.removeFirst();
//         Integer last = list.removeLast();
//         System.out.println("Removed first: " + first + ", last: " + last);
//         list.print(); // Expected: 2 -> 3
//
//         ListNode n1 = new SimpleNode(10);
//         ListNode n2 = new SimpleNode(20);
//         ListNode n3 = new SimpleNode(30);
//         n1.setNext(n2);
//         n2.setNext(n3);
//         MyLinkedList fromHead = new BasicLinkedList(n1);
//         fromHead.print(); // Expected: 10 -> 20 -> 30
  }
}