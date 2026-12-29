package CourseWaitlist;
import java.util.*;

public class WaitlistManager {

    private Set<Student> registered=new HashSet<>();
    private PriorityQueue<Student> waitlist=new PriorityQueue<>(
            Comparator.comparingInt(Student::getPriority).reversed()
                    .thenComparing(Student::getRegistrationTime)
    );
    private List<Student> roster=new ArrayList<>();
    private Course course;

    public WaitlistManager(Course course){
        this.course=Objects.requireNonNull(course,"Course cannot be null.");
    }


    public void register(Student student){
        Objects.requireNonNull(student,"Student cannot be null.");
        for(Student s:registered){
            if(s.getStudentId()==student.getStudentId()){
                System.out.println("Student already registered.");
                return;
            }
        }

        for(Student s:waitlist){
            if(s.getStudentId()==student.getStudentId()){
                System.out.println("Student already in waitlist.");
                return;
            }
        }

        if(registered.size()<course.getCapacity()){
            registered.add(student);
            roster.add(student);
            System.out.println(student.getName()+" registered successfully.");
        }
        else{
            waitlist.offer(student);
            System.out.println(student.getName()+" added to waitlist.");
        }
    }


    public Optional<Student> searchStudent(int studentId){
        for(Student s:registered){
            if(s.getStudentId()==studentId){
                return Optional.of(s);
            }
        }

        for(Student s:waitlist){
            if(s.getStudentId()==studentId){
                return Optional.of(s);
            }
        }
        return Optional.empty();
    }

    public void displayWaitlist(){
        List<Student> list=new ArrayList<>(waitlist);
        list.sort(Comparator.comparingInt(Student::getPriority).reversed()
                        .thenComparing(Student::getRegistrationTime)
        );
        System.out.println("\nWaitlist:");
        for(Student s:list){
            System.out.println(s);
        }
    }

    public void displayRoster(){
        roster.sort(Comparator.naturalOrder());
        System.out.println("\nCourse Roster:");
        for(Student s:roster){
            System.out.println(s);
        }
    }


    public Optional<Student> promoteStudent(){
        if(registered.size()>=course.getCapacity()){
            return Optional.empty();
        }
        Student student=waitlist.poll();
        if(student==null){
            return Optional.empty();
        }
        registered.add(student);
        roster.add(student);
        return Optional.of(student);
    }


    public void displayUniqueStudents(){
        Set<Student> unique=new TreeSet<>(registered);
        System.out.println("\nUnique Students:");
        for(Student s:unique){
            System.out.println(s);
        }
    }

    public static int calculateCapacity(List<? extends Number> capacities){
        Objects.requireNonNull(capacities,"Capacity list cannot be null.");
        int total=0;
        for(Number n:capacities){
            total+=Objects.requireNonNull(n,"Capacity cannot be null.").intValue();
        }
        return total;
    }
}
