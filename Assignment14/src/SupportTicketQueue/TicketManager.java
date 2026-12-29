package SupportTicketQueue;
import java.util.*;
public class TicketManager {
    private TicketManager(){

    }
    public static List<Ticket> removeDuplicates(List<Ticket> tickets){
        if(tickets==null){
            throw new IllegalArgumentException("Ticket list cannot be null");
        }
        List<Ticket> sorted=new ArrayList<>(tickets);
        sorted.sort(Comparator.comparing(Ticket::getCreationTime)
                .thenComparingInt(Ticket::getTicketNumber));
        LinkedHashSet<Ticket> unique=new LinkedHashSet<>(sorted);
        return new ArrayList<>(unique);
    }

    public static List<Ticket> sortTickets(List<Ticket> tickets){
        if(tickets==null){
            throw new IllegalArgumentException("Ticket list cannot be null");
        }
        List<Ticket> sorted=new ArrayList<>(tickets);
        sorted.sort(
                Comparator.comparingInt(Ticket::getPriority).reversed()
                        .thenComparing(Ticket::getCreationTime)
                        .thenComparingInt(Ticket::getTicketNumber)
        );
        return sorted;
    }

    public static PriorityQueue<Ticket> createQueue(List<Ticket> tickets){
        if(tickets==null){
            throw new IllegalArgumentException("Ticket list cannot be null");
        }
        PriorityQueue<Ticket> queue=new PriorityQueue<>(
                Comparator.comparingInt(Ticket::getPriority).reversed()
                        .thenComparing(Ticket::getCreationTime)
                        .thenComparingInt(Ticket::getTicketNumber)
        );
        queue.addAll(tickets);
        return queue;
    }

    public static Map<String,Integer> countByCategory(List<Ticket> tickets){
        Map<String,Integer> categoryMap=new HashMap<>();
        for(Ticket ticket:tickets){
            categoryMap.put(ticket.getCategory(),
                    categoryMap.getOrDefault(ticket.getCategory(),0)+1
            );
        }
        return categoryMap;
    }

    public static Map<String,Integer> countByUser(List<Ticket> tickets){
        Map<String,Integer> userMap=new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        for(Ticket ticket:tickets){
            userMap.put(ticket.getUser(),
                    userMap.getOrDefault(ticket.getUser(),0)+1
            );
        }
        return userMap;
    }

    public static void removeResolved(List<Ticket> tickets){
        if(tickets==null){
            throw new IllegalArgumentException("Ticket list cannot be null");
        }
        Iterator<Ticket> iterator=tickets.iterator();
        while(iterator.hasNext()){
            Ticket ticket=iterator.next();
            if(ticket.isResolved()){
                iterator.remove();
            }
        }
    }
}