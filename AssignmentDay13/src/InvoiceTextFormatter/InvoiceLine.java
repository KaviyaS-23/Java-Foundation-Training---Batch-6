package InvoiceTextFormatter;

public class InvoiceLine {
    private String itemName;
    private int quantity;
    private double unitPrice;

    public InvoiceLine(String itemName,int quantity,double unitPrice){
        if(itemName==null || itemName.trim().isEmpty()){
            throw new IllegalArgumentException("Item name cannot be empty");
        }
        if(quantity<=0){
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if(unitPrice<0 || !Double.isFinite(unitPrice)){
            throw new IllegalArgumentException("Invalid unit price");
        }
        this.itemName=itemName.trim();
        this.quantity=quantity;
        this.unitPrice=unitPrice;
    }
    public String getItemName(){
        return itemName;
    }
    public int getQuantity(){
        return quantity;
    }
    public double getUnitPrice(){
        return unitPrice;
    }
    public double getTotal(){
        return quantity*unitPrice;
    }
    @Override
    public String toString(){
        return itemName+" | "+quantity+" | "+unitPrice+" | "+getTotal();
    }
}
