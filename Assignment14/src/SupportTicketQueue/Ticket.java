package SupportTicketQueue;
import java.time.LocalDateTime;
import java.util.Objects;
public class Ticket {
    private int ticketNumber;
    private String user;
    private String summary;
    private String category;
    private int priority;
    private LocalDateTime creationTime;
    private boolean resolved;

    public Ticket(int ticketNumber,String user,String summary,String category,int priority,LocalDateTime creationTime,boolean resolved){
        this.ticketNumber=Guard.requiredPositive(ticketNumber,"Ticket number");
        this.user=Guard.requiredText(user,"User",50);
        this.summary=Guard.requiredText(summary,"Summary",150);
        this.category=Guard.requiredText(category,"Category",50);
        this.priority=Guard.requiredPriority(priority);
        this.creationTime=Guard.requiredTime(creationTime);
        this.resolved=resolved;
    }
    public int getTicketNumber(){
        return ticketNumber;
    }
    public String getUser(){
        return user;
    }
    public String getSummary(){
        return summary;
    }
    public String getCategory(){
        return category;
    }
    public int getPriority(){
        return priority;
    }
    public LocalDateTime getCreationTime(){
        return creationTime;
    }
    public boolean isResolved(){
        return resolved;
    }
    public void setResolved(boolean resolved){
        this.resolved=resolved;
    }
    @Override
    public boolean equals(Object obj){
        if(this==obj){
            return true;
        }
        if(!(obj instanceof Ticket)){
            return false;
        }
        Ticket other=(Ticket)obj;
        return user.equalsIgnoreCase(other.user)&& summary.equalsIgnoreCase(other.summary);
    }
    @Override
    public int hashCode(){
        return Objects.hash(user.toLowerCase(),summary.toLowerCase());
    }
    @Override
    public String toString(){
        return "Ticket "+ticketNumber+
                " | User: "+user+
                " | Summary: "+summary+
                " | Category: "+category+
                " | Priority: "+priority+
                " | Created: "+creationTime+
                " | Resolved: "+resolved;
    }
}