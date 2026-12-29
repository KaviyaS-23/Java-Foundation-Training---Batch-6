package ordervalidation;

public class Order{
    private short orderId;
    private double amount;
    private String pincode;
    private int stock;
    private boolean couponExpired;
    private String paymentMode;

    public Order(short orderId,double amount,String pincode,int stock,boolean couponExpired,String paymentMode){
        this.orderId=orderId;
        this.amount=amount;
        this.pincode=pincode;
        this.stock=stock;
        this.couponExpired=couponExpired;
        this.paymentMode=paymentMode;
    }
    public short getOrderId(){
        return orderId;
    }
    public double getAmount(){
        return amount;
    }
    public String getPincode(){
        return pincode;
    }
    public int getStock(){
        return stock;
    }
    public boolean isCouponExpired(){
        return couponExpired;
    }
    public String getPaymentMode(){
        return paymentMode;
    }
}
