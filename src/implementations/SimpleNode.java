package implementations;

import interfaces.ListNode;

public class SimpleNode implements ListNode {
    // TODO: add fields
    private int value;
    private ListNode next;

    public SimpleNode(int value) {
        // TODO: initialize fields
         this.value = value;
         this.next = null;
    }

    @Override
    public int getValue() {
        // TODO: return the node's value
//        throw new UnsupportedOperationException("TODO: implement getValue()");
        return value;
    }

    @Override
    public void setValue(int value) {
        // TODO: set the node's value
//        throw new UnsupportedOperationException("TODO: implement setValue(int)");
        this.value = value;
    }

    @Override
    public ListNode getNext() {
        // TODO: return the next node
//        throw new UnsupportedOperationException("TODO: implement getNext()");
        return next;
    }

    @Override
    public void setNext(ListNode next) {
        // TODO: set the next node
//        throw new UnsupportedOperationException("TODO: implement setNext(ListNode)");
        this.next = next;
    }
}