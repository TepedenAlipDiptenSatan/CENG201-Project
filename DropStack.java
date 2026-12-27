import java.util.Objects;

public class DropStack {

    private static class Node {
        private DropRecord record;
        private Node next;

        Node(DropRecord record, Node next) {
            this.record = record;
            this.next = next;
        }
    }

    private Node top; // En son eklenen kayit

    public void push(DropRecord record) {
        // Yeni kayit tepe olacak
        top = new Node(Objects.requireNonNull(record), top);
    }

    public DropRecord pop() {
        if(top == null)
            return null;

        DropRecord record = top.record;
        // Tepe altinda kalan kayit yeni tepe olur
        top = top.next;
        return record;
    }

    public DropRecord peek() {
        // Tepedeki kaydi cikarmadan goster
        if(top == null)
            return null;

        return top.record;
    }

    public void printStack() {
        Node current = top;
        while(current != null) {
            System.out.println(current.record);
            current = current.next;
        }
    }
}
