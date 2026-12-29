package CourseWaitlist;

public class Course {
    private String courseName;
    private int capacity;

    public Course(String courseName,int capacity){
        this.courseName=Guard.requiredText(courseName,"Course name",100);
        this.capacity=Guard.requiredPositive(capacity,"Course capacity");
    }

    public String getCourseName(){
        return courseName;
    }
    public int getCapacity(){
        return capacity;
    }

    @Override
    public String toString(){
        return "Course: "+courseName+", Capacity: "+capacity;
    }
}
