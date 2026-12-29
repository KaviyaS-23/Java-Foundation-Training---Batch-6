package SupportTicketQueue;
import java.time.LocalDateTime;

public class Guard {
    private Guard(){}
    public static int requiredPositive(int value,String field){
        if(value<=0){
            throw new IllegalArgumentException(field+" must be positive.");
        }
        return value;
    }

    public static String requiredText(String value,String field,int maxLength){
        if(value==null || value.isBlank()){
            throw new IllegalArgumentException(field+" cannot be blank.");
        }
        String clean=value.strip();
        if(clean.length()>maxLength){
            throw new IllegalArgumentException(field+" exceeds maximum length.");
        }

        return clean;
    }

    public static int requiredPriority(int priority){
        if(priority<1 || priority>5){
            throw new IllegalArgumentException("Priority must be between 1 and 5.");
        }
        return priority;
    }

    public static LocalDateTime requiredTime(LocalDateTime time){
        if(time==null){
            throw new IllegalArgumentException("Creation time cannot be null.");
        }
        return time;
    }
}
