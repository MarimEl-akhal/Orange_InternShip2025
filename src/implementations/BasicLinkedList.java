package implementations;

import interfaces.ListNode;
import interfaces.MyLinkedList;

public class BasicLinkedList implements MyLinkedList {
    // TODO: maintain head and size
    private ListNode head;
    private int size;

    public BasicLinkedList() {
        // TODO: initialize an empty list
         head = null;
         size = 0;
    }

    public BasicLinkedList(ListNode head) {
        // TODO: use the given head as the start of the list
         this.head = head;
        // Walk the chain to compute size.
        int count  = 0 ;
        ListNode current = head;
        while(current != null){
            count++;
            current = current.getNext();
        }
        size = count;
    }

    @Override
    public int size() {
        // TODO: return the number of elements
      // throw new UnsupportedOperationException("TODO: implement size() ");
        return size;
    }

    @Override
    public boolean isEmpty() {
        // TODO: return true if the list is empty
//        throw new UnsupportedOperationException("TODO: implement isEmpty()");
        return size == 0;
    }

    @Override
    public void addFirst(int value) {
        // TODO: insert at the beginning
//        throw new UnsupportedOperationException("TODO: implement addFirst(int)");
        ListNode newNode = new SimpleNode(value);
        if(head == null){
            newNode.setNext(null);
        }else {
        newNode.setNext(head);
        }
        head = newNode;
        size++;
    }

    @Override
    public void addLast(int value) {
        // TODO: insert at the end
     //   throw new UnsupportedOperationException("TODO: implement addLast(int)");
        ListNode newNode = new SimpleNode(value);
        if (head == null) {
            addFirst(value);
        } else {
            ListNode current = head;
            while (current.getNext() != null) {
                current = current.getNext();
            }
            current.setNext(newNode);
            newNode.setNext(null);
        }
        size++;
    }


    @Override
    public Integer removeFirst() {
        // TODO: remove and return the first value (or null if empty)
        if (head == null) {
//            throw new UnsupportedOperationException("List is empty");
            return null;
        } else {
            int removedValue = head.getValue();
            head = head.getNext();
            size--;
            return removedValue;
        }

    }

    @Override
    public Integer removeLast() {
        // TODO: remove and return the last value (or null if empty)
        if (head == null) {
//            throw new UnsupportedOperationException("List is empty");
            return null;
        }
        if (size == 1) {
            return removeFirst();
        }
        else{
            ListNode current = head;
          while (current.getNext().getNext() != null) {
              current = current.getNext();
          }
            int removedValue = current.getNext().getValue();
              current.setNext(null);
            size--;
            return removedValue;
        }

    }

    @Override
    public boolean contains(int value) {
        // TODO: check whether value exists in the list
//        throw new UnsupportedOperationException("TODO: implement contains(int)");
        ListNode current = head;
        while (current != null) {
            if (current.getValue() == value) {
                return true;
            }
            current = current.getNext();
        }
        return false;
    }

    @Override
    public void clear() {
        // TODO: make the list empty
//        throw new UnsupportedOperationException("TODO: implement clear()");
        head = null;
        size = 0;
    }

    @Override
    public void print() {
        // TODO: print values like: 1 -> 2 -> 3
      //  throw new UnsupportedOperationException("TODO: implement print()");
        ListNode current = head;
        while (current != null){
            System.out.print(current.getValue() + " -> ");
            current = current.getNext();
        }

        System.out.println("null");


    }
}