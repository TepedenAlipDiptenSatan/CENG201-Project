public class StudentList {
    private static class Node {
        private Student student;
        private Node next;

        Node(Student student, Node next) {
            this.student = student;
            this.next = next;
        }
    }

    private Node head = null; // Listenin ilk dugumu

    public void addStudent(Student student) {
        if(findStudent(student.getStudentId()) != null) // Ayni numara iki kez eklenemez
            throw new IllegalArgumentException("This student id is already registered.");

        // Yeni dugumu eski basa bagla
        head = new Node(student, head);
    }

    public boolean removeStudent(int id) {
        Node prev = null;
        Node curr = head;

        while(curr != null) {
            if(curr.student.getStudentId() == id) {
                if(prev == null) // ilk dugum siliniyorsa basi degistir
                    head = curr.next;
                else
                    prev.next = curr.next; // Silinen dugumu atla
                return true;
            }
            prev = curr;
            curr = curr.next;
        }
        return false;
    }

    public Student findStudent(int id) {
        // bastan baslayipp numaralari sirayla karsilastir
        Node curr = head;
        while(curr != null) {
            if(curr.student.getStudentId() == id)
                return curr.student;
            curr = curr.next;
        }
        return null;
    }

    public boolean containsStudent(int id) {
        return findStudent(id) != null;
    }

    public void printList() {
        Node curr = head;
        while(curr != null) {
            System.out.println(curr.student);
            curr = curr.next;
        }
    }

    public Student[] toArray() {
        // Diziyi olusturmadan once ogrencileri say
        int count = 0;
        for(Node curr = head; curr != null; curr = curr.next)
            count++;

        Student[] students = new Student[count];
        int i = 0;
        //ogrenci referanslarini diziye kopyala
        for(Node curr = head; curr != null; curr = curr.next)
            students[i++] = curr.student;

        return students;
    }
}
