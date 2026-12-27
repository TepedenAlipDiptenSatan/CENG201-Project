import java.util.Objects;

public class RegistrationQueue {

    private static class Node {
        private RegistrationRequest request;
        private Node next;

        Node(RegistrationRequest request) {
            this.request = request;
        }
    }

    private Node front; // ilk cikarilacak istek
    private Node rear; // Yeni istegin baglanacagi uc
    private int count;

    public void enqueue(RegistrationRequest request) {
        // Yeni istegi kuyrugun sonuna ekle
        Node node = new Node(Objects.requireNonNull(request));
        if (rear == null) {
            front = node;
        } else {
            rear.next = node;
        }
        rear = node;
        count++;
    }

    public RegistrationRequest dequeue() {
        // ilk gelen istegi kuyruktan cikar
        if (front == null) {
            return null;
        }
        RegistrationRequest request = front.request;
        front = front.next;
        if (front == null) {
            rear = null; // Son istek cikinca iki uc da bos olur
        }
        count--;
        return request;
    }

    public int size() {
        return count;
    }

    public void printQueue() {
        Node current = front;
        while (current != null) {
            System.out.println(current.request);
            current = current.next;
        }
    }
}
