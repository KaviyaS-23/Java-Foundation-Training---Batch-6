package InvoiceTextFormatter;

public class InvoiceFormatter {
    private static final String HEADER="""
            ==========================================
                     INVOICE DETAILS
            ==========================================
            """;

    private InvoiceFormatter(){}
    public static String format(Invoice invoice){
        if(invoice==null){
            throw new IllegalArgumentException("Invoice cannot be null");
        }

        StringBuilder result=new StringBuilder(HEADER);
        result.append("Invoice Number: ")
                .append(invoice.getInvoiceNumber())
                .append(System.lineSeparator());
        result.append("Customer: ")
                .append(invoice.getCustomerName())
                .append(System.lineSeparator());
        if(invoice instanceof RetailInvoice retail){
            result.append("Membership ID: ")
                    .append(retail.getMembershipId())
                    .append(System.lineSeparator());
        }
        else if(invoice instanceof CorporateInvoice corporate){
            result.append("Company Tax ID: ")
                    .append(corporate.getCompanyTaxId())
                    .append(System.lineSeparator());
        }

        result.append("------------------------------------------\n");
        result.append(String.format("%-15s %5s %12s %12s%n","Item","Qty","Price","Total"));
        result.append("------------------------------------------\n");
        for(InvoiceLine item:invoice.getItems()){
            result.append(String.format("%-15s %5d %12.2f %12.2f%n",
                    item.getItemName(),
                    item.getQuantity(),
                    item.getUnitPrice(),
                    item.getTotal()));
        }
        result.append("------------------------------------------\n");
        result.append(String.format("Subtotal: %.2f%n",invoice.getSubtotal()));
        result.append(String.format("Tax: %.2f%n",invoice.getTax()));
        result.append(String.format("Grand Total: %.2f%n",invoice.getGrandTotal()));
        return result.toString();
    }
    public static void comparePerformance(){
        String str="";
        StringBuilder sb=new StringBuilder();
        StringBuffer buffer=new StringBuffer();
        long start,end;

        start=System.nanoTime();
        for(int i=1;i<=1000;i++){
            str+="Item "+i+"\n";
        }
        end=System.nanoTime();
        long stringTime=end-start;

        start=System.nanoTime();
        for(int i=1;i<=1000;i++){
            sb.append("Item ").append(i).append("\n");
        }
        end=System.nanoTime();
        long builderTime=end-start;

        start=System.nanoTime();
        for(int i=1;i<=1000;i++){
            buffer.append("Item ").append(i).append("\n");
        }
        end=System.nanoTime();
        long bufferTime=end-start;

        System.out.println("\nPERFORMANCE COMPARISON");
        System.out.println("String: "+stringTime+" ns");
        System.out.println("StringBuilder: "+builderTime+" ns");
        System.out.println("StringBuffer: "+bufferTime+" ns");
    }
}