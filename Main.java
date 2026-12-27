import java.time.Instant;

public class Main {

    // Her calistirmada ayni cikti icin baslangic zamani sabit
    static final long START = Instant.parse("2026-12-28T09:00:00Z").toEpochMilli();

    public static void main(String[] args) {
        // Numara verilmezse dort gorev sırayla calisir
        if(args.length == 0) {
            task1();
            System.out.println();
            task2();
            System.out.println();
            task3();
            System.out.println();
            task4();
        } else if(args.length == 1) {
            String secim = args[0];
            if(secim.equals("1"))
                task1();
            else if(secim.equals("2"))
                task2();
            else if(secim.equals("3"))
                task3();
            else if(secim.equals("4"))
                task4();
            else
                System.out.println("Kullanim: java Main [1|2|3|4]");
        } else
            System.out.println("Kullanim: java Main [1|2|3|4]");
    }

    static Student[] getStudents() {
        Student[] s = {
            new Student(101, "Ayşe Yılmaz", "CENG", 3.45, 42),
            new Student(102, "Mert Kaya", "CENG", 2.85, 36),
            new Student(103, "Elif Demir", "SENG", 3.72, 48),
            new Student(104, "Deniz Çelik", "CENG", 3.10, 39),
            new Student(105, "Ece Arslan", "SENG", 3.58, 45),
            new Student(106, "Ali Akın", "CENG", 3.90, 54),
            new Student(107, "İrem Şen", "SENG", 3.45, 42),
            new Student(108, "Can Koç", "CENG", 2.94, 33),
            new Student(109, "Selin Öz", "SENG", 3.81, 50),
            new Student(110, "Bora Kurt", "CENG", 3.21, 38)
        };
        return s;
    }

    static void task1() {
        // Bes ogrenci ekle birini sil ve digerini ara
        StudentList list = new StudentList();
        Student[] s = getStudents();
        for(int i = 0; i < 5; i++)
            list.addStudent(s[i]);

        System.out.println("Görev 1 - Öğrenci listesi");
        System.out.println("5 öğrenci eklendi.");
        System.out.println("103 silindi mi? " + list.removeStudent(103));
        System.out.println("102 arama sonucu: " + list.findStudent(102));
        System.out.println();
        System.out.println("Kalan öğrenciler:");
        list.printList();
    }

    static void task2() {
        // Sekiz istek ekle ilk gelen ucunu cikar
        RegistrationQueue q = new RegistrationQueue();
        for(int i = 0; i < 8; i++)
            q.enqueue(new RegistrationRequest(101 + i, "CENG201", START + i * 60000));

        System.out.println("Görev 2 - Ders kayıt kuyruğu");
        System.out.println("Eklenen istek sayısı: " + q.size());
        for(int i = 0; i < 3; i++)
            System.out.println("İşlenen: " + q.dequeue());

        System.out.println("Bekleyen istekler (" + q.size() + "):");
        q.printQueue();
    }

    static void task3() {
        // Bes kayit ekle son gelen ikisini cikar
        DropStack stack = new DropStack();
        for(int i = 0; i < 5; i++) {
            stack.push(new DropRecord(101 + i, "MATH201", START + i * 60000));
        }

        System.out.println("Görev 3 - Ders bırakma yığını");
        System.out.println("5 bırakma kaydı eklendi.");
        System.out.println("Tepedeki kayıt (çıkarılmadan): " + stack.peek());
        for(int i = 0; i < 2; i++)
            System.out.println("Çıkarılan: " + stack.pop());

        System.out.println("Kalan bırakma kayıtları:");
        stack.printStack();
    }

    static void task4() {
        // Dort istegi isle ve sistemin son durumunu goster
        UniversitySystem sys = new UniversitySystem();
        for(Student s : getStudents())
            sys.addStudent(s);

        for(int i = 0; i < 5; i++)
            sys.addRegistrationRequest(new RegistrationRequest(101 + i, "CENG201", START + i * 60000));

        sys.addDropRecord(new DropRecord(109, "MATH201", START));
        sys.addDropRecord(new DropRecord(110, "PHYS201", START + 60000));

        System.out.println("Görev 4 - Birleşik üniversite sistemi");
        System.out.println("10 öğrenci, 5 kayıt isteği ve 2 bırakma kaydı eklendi.");
        for(int i = 0; i < 4; i++)
            System.out.println("İşlenen: " + sys.processRegistrationRequest());

        System.out.println("Öğrenci listesi:");
        sys.printAllStudents();
        System.out.println("Bekleyen kayıt istekleri:");
        sys.printPendingRequests();
        System.out.println("Ders bırakma kayıtları:");
        sys.printDropRecords();
        System.out.println("Ek özellik - İşlenen istek geçmişi:");
        sys.printProcessedRequests();
        System.out.println("GPA sıralaması (yüksekten düşüğe):");
        sys.printStudentsByGpa();
    }
}
