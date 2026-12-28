package InvoiceTextFormatter;



import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args){

        List<InvoiceLine> items=new ArrayList<>();
        items.add(new InvoiceLine("Laptop",2,45000));
        items.add(new InvoiceLine("Mouse",2,500));
        items.add(new InvoiceLine("Keyboard",1,1500));

        Invoice retail=new RetailInvoice("Asha",items,"MEM101");
        System.out.println(InvoiceFormatter.format(retail));

        Invoice corporate=new CorporateInvoice("ABC Technologies",items,"GST12345");
        System.out.println(InvoiceFormatter.format(corporate));

        InvoiceFormatter.comparePerformance();
    }
}