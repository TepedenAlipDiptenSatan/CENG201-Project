public class Student {
   // Her ogrenci icin bu bes bilgi tutulur
   private int studentId;
   private String name;
   private String department;
   private double gpa;
   private int completedCredits;

   public Student(int studentId, String name, String department, double gpa, int completedCredits){
      this.studentId = studentId;
      this.name = name;
      this.department = department;
      this.gpa = gpa;
      this.completedCredits = completedCredits;
   }

   public int getStudentId(){
      return studentId;
   }

   public double getGpa(){
      return gpa;
   }

   @Override
   public String toString(){
      return studentId + " | " + name + " | " + department + " | GPA: " + gpa + " | Tamamlanan kredi: " + completedCredits;
   }
}
