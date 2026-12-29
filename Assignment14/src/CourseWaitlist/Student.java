package CourseWaitlist;
import java.time.LocalDateTime;

public class Student implements Comparable<Student> {
    private int studentId;
    private String name;
    private int priority;
    private LocalDateTime registrationTime;

    public Student(int studentId,String name,int priority,LocalDateTime registrationTime){
        this.studentId=Guard.requiredPositive(studentId,"Student ID");
        this.name=Guard.requiredText(name,"Student name",50);
        this.priority=Guard.requiredPriority(priority);
        this.registrationTime=Guard.requiredTime(registrationTime);
    }
    public int getStudentId(){
        return studentId;
    }

    public String getName(){
        return name;
    }

    public int getPriority(){
        return priority;
    }

    public LocalDateTime getRegistrationTime(){
        return registrationTime;
    }

    @Override
    public int compareTo(Student other){
        return Integer.compare(this.studentId,other.studentId);
    }

    @Override
    public String toString(){
        return "ID: "+studentId+
                ", Name: "+name+
                ", Priority: "+priority+
                ", Time: "+registrationTime;
    }
}