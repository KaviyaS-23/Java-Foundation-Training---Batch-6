package ordervalidation;
import java.util.function.Predicate;

public class OrderValidator{

    Predicate<Order> validAmount=order->order.getAmount()>0;

    Predicate<Order> validPincode= order->order.getPincode()!=null && order.getPincode().matches("\\d{6}");

    Predicate<Order> stockAvailable= order->order.getStock()>0;

    Predicate<Order> validCoupon= order->!order.isCouponExpired();

    Predicate<Order> validPayment=order->order.getPaymentMode()!=null
                    && (order.getPaymentMode().equalsIgnoreCase("UPI")
                    || order.getPaymentMode().equalsIgnoreCase("CARD")
                    || order.getPaymentMode().equalsIgnoreCase("CASH"));
}

