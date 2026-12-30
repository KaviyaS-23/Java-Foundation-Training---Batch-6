package paymentfile;

public class Payment {
    private int paymentId;
    private String customerName;
    private double amount;
    private String paymentMode;

    public Payment(int paymentId,String customerName,double amount,String paymentMode){
        this.paymentId=paymentId;
        this.customerName=customerName;
        this.amount=amount;
        this.paymentMode=paymentMode;
    }

    public int getPaymentId(){
        return paymentId;
    }

    public String getCustomerName(){
        return customerName;
    }

    public double getAmount(){
        return amount;
    }

    public String getPaymentMode(){
        return paymentMode;
    }

    @Override
    public String toString(){
        return paymentId+","+customerName+","+amount+","+paymentMode;
    }
}

