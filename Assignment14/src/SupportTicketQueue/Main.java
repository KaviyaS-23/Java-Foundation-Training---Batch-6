package SupportTicketQueue;
import java.time.LocalDateTime;
import java.util.*;
public class Main {
    public static void main(String[] args){
        List<Ticket> tickets=new ArrayList<>();
        LocalDateTime base=LocalDateTime.of(2026,12,1,9,0);

        tickets.add(new Ticket(1,"Asha","Login Issue","Technical",4,base.plusMinutes(10),false));
        tickets.add(new Ticket(2,"Bharath","Payment Failed","Billing",5,base.plusMinutes(20),false));
        tickets.add(new Ticket(3,"Divya","Password Reset","Technical",3,base.plusMinutes(30),true));
        tickets.add(new Ticket(4,"Karan","Delivery Delay","Delivery",2,base.plusMinutes(35),false));
        tickets.add(new Ticket(5,"Ravi","Payment Failed","Billing",4,base.plusMinutes(40),false));
        tickets.add(new Ticket(6,"Meena","App Crash","Technical",5,base.plusMinutes(45),false));
        tickets.add(new Ticket(7,"Asha","Refund Request","Billing",3,base.plusMinutes(50),true));
        tickets.add(new Ticket(8,"Bharath","Order Status","Delivery",2,base.plusMinutes(55),false));
        tickets.add(new Ticket(9,"Divya","Login Issue","Technical",4,base.plusMinutes(60),false));
        tickets.add(new Ticket(10,"Karan","Account Locked","Account",5,base.plusMinutes(65),false));

        tickets.add(new Ticket(11,"Ravi","Delivery Delay","Delivery",3,base.plusMinutes(70),false));
        tickets.add(new Ticket(12,"Meena","Refund Request","Billing",2,base.plusMinutes(75),true));
        tickets.add(new Ticket(13,"Asha","App Crash","Technical",5,base.plusMinutes(80),false));
        tickets.add(new Ticket(14,"Bharath","Account Locked","Account",4,base.plusMinutes(85),false));
        tickets.add(new Ticket(15,"Divya","Payment Failed","Billing",3,base.plusMinutes(90),false));
        tickets.add(new Ticket(16,"Karan","Password Reset","Technical",2,base.plusMinutes(95),false));
        tickets.add(new Ticket(17,"Ravi","Login Issue","Technical",5,base.plusMinutes(100),false));
        tickets.add(new Ticket(18,"Meena","Order Status","Delivery",4,base.plusMinutes(105),true));
        tickets.add(new Ticket(19,"Asha","Account Locked","Account",3,base.plusMinutes(110),false));
        tickets.add(new Ticket(20,"Bharath","App Crash","Technical",5,base.plusMinutes(115),false));

        tickets.add(new Ticket(21,"Divya","Refund Request","Billing",2,base.plusMinutes(120),false));
        tickets.add(new Ticket(22,"Karan","Payment Failed","Billing",4,base.plusMinutes(125),false));
        tickets.add(new Ticket(23,"Ravi","Password Reset","Technical",3,base.plusMinutes(130),false));
        tickets.add(new Ticket(24,"Meena","Delivery Delay","Delivery",5,base.plusMinutes(135),false));
        tickets.add(new Ticket(25,"Asha","Order Status","Delivery",2,base.plusMinutes(140),true));
        tickets.add(new Ticket(26,"Bharath","Login Issue","Technical",4,base.plusMinutes(145),false));
        tickets.add(new Ticket(27,"Divya","Account Locked","Account",3,base.plusMinutes(150),false));
        tickets.add(new Ticket(28,"Karan","App Crash","Technical",5,base.plusMinutes(155),true));

        tickets.add(new Ticket(29,"asha","login issue","Technical",4,base.plusMinutes(5),false));
        tickets.add(new Ticket(30,"Ravi","Payment Failed","Billing",4,base.plusMinutes(160),false));

        System.out.println("TOTAL TICKETS: "+tickets.size());

        List<Ticket> uniqueTickets=TicketManager.removeDuplicates(tickets);
        System.out.println("\n1. DUPLICATE REMOVAL");
        System.out.println("Original Tickets: "+tickets.size());
        System.out.println("After Removal: "+uniqueTickets.size());
        System.out.println("Duplicates Removed: "+(tickets.size()-uniqueTickets.size()));
        for(Ticket ticket:uniqueTickets){
            System.out.println(ticket);
        }

        List<Ticket> sortedTickets=TicketManager.sortTickets(uniqueTickets);
        System.out.println("\n2. SORTED TICKETS");
        for(Ticket ticket:sortedTickets){
            System.out.println(ticket);
        }


        PriorityQueue<Ticket> queue=TicketManager.createQueue(uniqueTickets);
        System.out.println("\n3. TICKET SERVICE QUEUE");
        while(!queue.isEmpty()){
            System.out.println("Serving: "+queue.poll());
        }

        System.out.println("\n4. TICKETS BY CATEGORY (HashMap)");
        Map<String,Integer> categoryMap= TicketManager.countByCategory(uniqueTickets);
        categoryMap.forEach((category,count)-> System.out.println(category+": "+count));


        System.out.println("\nTICKETS BY USER (TreeMap)");
        Map<String,Integer> userMap= TicketManager.countByUser(uniqueTickets);
        userMap.forEach((user,count)->System.out.println(user+": "+count));

        List<Ticket> pendingTickets=new ArrayList<>(uniqueTickets);
        TicketManager.removeResolved(pendingTickets);
        System.out.println("\n5. REMOVE RESOLVED TICKETS");
        System.out.println("Before Removal: "+uniqueTickets.size());
        System.out.println("After Removal: "+pendingTickets.size());

        for(Ticket ticket:pendingTickets){
            System.out.println(ticket);
        }
    }
}
