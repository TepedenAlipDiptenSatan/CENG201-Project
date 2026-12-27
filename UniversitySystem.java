public class UniversitySystem {

    StudentList students = new StudentList();
    RegistrationQueue pendingRequests = new RegistrationQueue();
    DropStack dropHistory = new DropStack();
    RegistrationQueue processedRequests = new RegistrationQueue();

    public void addStudent(Student s) {
        students.addStudent(s);
    }

    public void addRegistrationRequest(RegistrationRequest r) {
        // istegi kuyruga almadan once ogrenciyi bul
        if (!students.containsStudent(r.getStudentId()))
            throw new IllegalArgumentException("No student found to make the registration request.");

        pendingRequests.enqueue(r);
    }

    public void addDropRecord(DropRecord d) {
        dropHistory.push(d);
    }

    public RegistrationRequest processRegistrationRequest() {
        // Bekleyen ilk istegi al ve islenenler gecmisine ekle
        RegistrationRequest r = pendingRequests.dequeue();
        if (r != null)
            processedRequests.enqueue(r);
        return r;
    }

    public void printAllStudents() {
        students.printList();
    }

    public void printPendingRequests() {
        pendingRequests.printQueue();
    }

    public void printDropRecords() {
        dropHistory.printStack();
    }

    public void printProcessedRequests() {
        processedRequests.printQueue();
    }

    public void printStudentsByGpa() {
        // Siralamayi bagli listenin dizi kopyasinda yap
        Student[] toSort = students.toArray();
        for (int i=1; i<toSort.length; i++) {
            Student student = toSort[i];
            int j = i-1;
            // Daha dusuk ortalamalari saga kaydir
            while (j >= 0 && toSort[j].getGpa() < student.getGpa()) {
                toSort[j+1] = toSort[j];
                j--;
            }
            toSort[j+1] = student;
        }

        for (Student s : toSort)
            System.out.println(s);

        printGpaSummary(toSort);
    }

    private void printGpaSummary(Student[] list) {
        if (list.length == 0) {
            System.out.println("Kayıtlı öğrenci yok");
            return;
        }

        // Once sinifin ortalamasini bul
        double total = 0;
        for (Student s : list)
            total += s.getGpa();
        double average = total / list.length;

        // Ortalamayi gecen ogrencileri say
        int above = 0;
        for (Student s : list) {
            if (s.getGpa() > average)
                above++;
        }

        System.out.println("Ek özellik - Sınıf özeti");
        System.out.printf("Sınıfın GPA ortalaması: %.3f%n", average);
        System.out.println("Ortalamanın üzerindeki öğrenci sayısı: " + above);
    }
}
