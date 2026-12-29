package CourseWaitlist;
import java.time.LocalDateTime;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Course course=new Course("Java Programming",3);
        WaitlistManager manager=new WaitlistManager(course);
        LocalDateTime base=LocalDateTime.of(2026,12,28,9,0);

        Student s1=new Student(101,"Asha",2,base.plusMinutes(10));
        Student s2=new Student(102,"Bharath",5,base.plusMinutes(20));
        Student s3=new Student(103,"Divya",3,base.plusMinutes(30));
        Student s4=new Student(104,"Karan",4,base.plusMinutes(40));
        Student s5=new Student(105,"Meena",5,base.plusMinutes(50));
        Student s6=new Student(106,"Ravi",1,base.plusMinutes(60));
        Student s7=new Student(107,"Priya",3,base.plusMinutes(70));
        Student s8=new Student(108,"Arun",2,base.plusMinutes(80));

        System.out.println("STUDENT REGISTRATION");
        manager.register(s1);
        manager.register(s2);
        manager.register(s3);
        manager.register(s4);
        manager.register(s5);
        manager.register(s6);
        manager.register(s7);
        manager.register(s8);

        manager.displayWaitlist();
        manager.displayRoster();


        System.out.println("\nSTUDENT SEARCH");
        manager.searchStudent(104).ifPresentOrElse(
                s->System.out.println("Found: "+s),
                ()->System.out.println("Student not found.")
        );
        manager.searchStudent(999).ifPresentOrElse(
                s->System.out.println("Found: "+s),
                ()->System.out.println("Student not found.")
        );


        System.out.println("\nSTUDENT PROMOTION");
        manager.promoteStudent().ifPresentOrElse(
                s->System.out.println(s.getName()+" promoted successfully."),
                ()->System.out.println("Promotion not possible.")
        );

        manager.displayRoster();
        manager.displayWaitlist();
        manager.displayUniqueStudents();


        System.out.println("\nCAPACITY CALCULATION");
        List<Integer> capacities=Arrays.asList(3,5,10,15);
        int total=WaitlistManager.calculateCapacity(capacities);
        System.out.println("Total Capacity: "+total);

    }
}
