package InvoiceTextFormatter;
import java.util.List;
public class CorporateInvoice extends Invoice{
    private String companyTaxId;

    public CorporateInvoice(String customerName,List<InvoiceLine> items, String companyTaxId){
        super(customerName,items);
        if(companyTaxId==null || companyTaxId.trim().isEmpty()){
            throw new IllegalArgumentException("Company Tax ID cannot be empty");
        }
        this.companyTaxId=companyTaxId.trim();
    }
    public String getCompanyTaxId(){
        return companyTaxId;
    }
}
