package InvoiceTextFormatter;

import java.util.List;

public class RetailInvoice extends Invoice {
    private String membershipId;

    public RetailInvoice(String customerName,List<InvoiceLine> items,String membershipId){
        super(customerName,items);
        if(membershipId==null || membershipId.trim().isEmpty()){
            throw new IllegalArgumentException("Membership ID cannot be empty");
        }
        this.membershipId=membershipId.trim();
    }
    public String getMembershipId(){
        return membershipId;
    }
}
