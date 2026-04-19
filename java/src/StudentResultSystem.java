import java.util.*;
import java.sql.*;
import com.itextpdf.kernel.pdf.*;
import com.itextpdf.layout.*;
import com.itextpdf.layout.element.*;

class Student { 

//
void saveToDatabase() {
    try {
        Connection con = DBConnection.getConnection();

        double p1 = percentage(sem1);
        double p2 = percentage(sem2);

        String query = "INSERT INTO results (name, sem1_percentage, sem2_percentage, sem1_grade, sem2_grade) VALUES (?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, name);
        ps.setDouble(2, p1);
        ps.setDouble(3, p2);
        ps.setString(4, String.valueOf(grade(p1)));
        ps.setString(5, String.valueOf(grade(p2)));

        ps.executeUpdate();

        con.close();

        System.out.println("Saved to database!");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
// 

String name;
int[] sem1, sem2;
int subjects;
Student(String name, int subjects) {
this.name = name.trim();
this.subjects = subjects;
sem1 = new int[subjects];
sem2 = new int[subjects];
}
void inputMarks(Scanner sc) {
System.out.println("\nEnter marks out of 100 for " + name);
for (int i = 0; i < subjects; i++) {
sem1[i] = getValidMarks(sc,
"Enter Sem-1 marks for Subject " + (i + 1) + ": ");
}
for (int i = 0; i < subjects; i++) {
sem2[i] = getValidMarks(sc,
"Enter Sem-2 marks for Subject " + (i + 1) + ": ");
}
}
int getValidMarks(Scanner sc, String message) {
int m;
while (true) {
System.out.print(message);
m = sc.nextInt();
if (m >= 0 && m <= 100) return m;
System.out.println("Invalid input! Please enter marks between 0 and 100.");}
}
double percentage(int[] arr) {
int sum = 0;
for (int x : arr) sum += x;
return sum / (double) subjects;
}
char grade(double p) {
if (p >= 90) return 'A';
if (p >= 75) return 'B';
if (p >= 60) return 'C';
if (p >= 50) return 'D';
return 'F';}
void showResult() {
double p1 = percentage(sem1);
double p2 = percentage(sem2);
System.out.println("\n===== Result for " + name + " =====");
System.out.printf("Semester 1 Percentage: %.2f%% | Grade: %c\n", p1, grade(p1));
System.out.printf("Semester 2 Percentage: %.2f%% | Grade: %c\n", p2, grade(p2));
System.out.println("\nSubject-wise Performance Comparison:");
for (int i = 0; i < subjects; i++) {
int diff = sem2[i] - sem1[i];
if (diff > 0)
System.out.println("Subject " + (i + 1) + ": Improved by " + diff + " marks");
else if (diff < 0)
System.out.println("Subject " + (i + 1) + ": Decreased by " + Math.abs(diff) + " marks");
else
System.out.println("Subject " + (i + 1) + ": No change");
}
System.out.println("\nOverall Performance:");
if (p2 > p1)
System.out.println("Overall performance has Improved.");
else if (p2 < p1)
System.out.println("Overall performance has Decreased.");
else
System.out.println("No overall change in performance.");
}
}
public class StudentResultSystem {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter the number of students: ");
int n = sc.nextInt();
System.out.print("Enter the number of subjects: ");
int subjects = sc.nextInt();
sc.nextLine();
Student[] students = new Student[n];
for (int i = 0; i < n; i++){
System.out.print("\nEnter the name of student " + (i + 1) + ": ");
String name = sc.nextLine();
students[i] = new Student(name, subjects);
students[i].inputMarks(sc);
sc.nextLine();
}
System.out.println("\n========== FINAL REPORT ==========");
for (Student s : students){
    s.showResult();
    s.saveToDatabase();
}
PDFReport.generateReport();
sc.close();}
}

