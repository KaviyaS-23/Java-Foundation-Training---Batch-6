package InvoiceTextFormatter;
import java.util.List;
public class Invoice {
    private static int invoiceCounter;
    private static final double TAX_RATE=0.18;
    static{
        invoiceCounter=1000;
        System.out.println("Invoice System Initialized");
    }
    private int invoiceNumber;
    private String customerName;
    private List<InvoiceLine> items;

    public Invoice(String customerName,List<InvoiceLine> items){
        if(customerName==null || customerName.trim().isEmpty()){
            throw new IllegalArgumentException("Customer name cannot be empty");
        }
        if(items==null || items.isEmpty()){
            throw new IllegalArgumentException("Invoice must contain items");
        }
        this.invoiceNumber=++invoiceCounter;
        this.customerName=customerName.trim();
        this.items=List.copyOf(items);
    }
    public int getInvoiceNumber(){
        return invoiceNumber;
    }
    public String getCustomerName(){
        return customerName;
    }
    public List<InvoiceLine> getItems(){
        return items;
    }
    public double getSubtotal(){
        double total=0;
        for(InvoiceLine item:items){
            total+=item.getTotal();
        }
        return total;
    }
    public double getTax(){
        return getSubtotal()*TAX_RATE;
    }
    public double getGrandTotal(){
        return getSubtotal()+getTax();
    }
    public static double getTaxRate(){
        return TAX_RATE;
    }
    @Override
    public String toString(){
        return "Invoice Number: "+invoiceNumber+
                "\nCustomer: "+customerName+
                "\nSubtotal: "+getSubtotal()+
                "\nTax: "+getTax()+
                "\nGrand Total: "+getGrandTotal();
    }
}
