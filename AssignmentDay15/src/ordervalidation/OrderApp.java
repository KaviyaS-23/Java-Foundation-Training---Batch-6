package ordervalidation;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.BiFunction;
import java.util.function.UnaryOperator;

public class OrderApp{
    static Optional<Order> findOrderById(List<Order> orders,short id){
        return orders.stream()
                .filter(order->order.getOrderId()==id)
                .findFirst();
    }

    public static void main(String[] args){
        OrderValidator validator=new OrderValidator();
        List<Order> orders=Arrays.asList(
                new Order((short)1,5000,"600001",10,false,"UPI"),
                new Order((short)2,3000,"600002",5,false,"CARD"),
                new Order((short)3,0,"600003",5,false,"UPI"),
                new Order((short)4,2000,"12345",5,false,"CASH"),
                new Order((short)5,4000,"600005",0,false,"UPI"),
                new Order((short)6,6000,"600006",5,true,"CARD"),
                new Order((short)7,1000,"600007",5,false,"CHEQUE"),
                new Order((short)8,7000,"600008",8,false,"UPI"),
                new Order((short)9,2500,"600009",3,false,"CARD"),
                new Order((short)10,1500,"600010",2,true,"CASH")
        );

        System.out.println("Task 1 and 2: Order Validation");
        Predicate<Order> validOrder= validator.validAmount
                        .and(validator.validPincode)
                        .and(validator.stockAvailable)
                        .and(validator.validCoupon)
                        .and(validator.validPayment);

        orders.stream()
                .filter(validOrder)
                .forEach(order->System.out.println(order.getOrderId()));

        Predicate<Order> amountAndStock=validator.validAmount.and(validator.stockAvailable);
        Predicate<Order> upiOrCard=order->"UPI".equalsIgnoreCase(order.getPaymentMode())
                        || "CARD".equalsIgnoreCase(order.getPaymentMode());
        Predicate<Order> expiredCoupon=validator.validCoupon.negate();

        System.out.println("Amount and Stock:");
        orders.stream()
                .filter(amountAndStock)
                .forEach(order->System.out.println(order.getOrderId()));

        System.out.println("UPI or CARD:");
        orders.stream()
                .filter(upiOrCard)
                .forEach(order->System.out.println(order.getOrderId()));

        System.out.println("Expired Coupons:");
        orders.stream()
                .filter(expiredCoupon)
                .forEach(order->System.out.println(order.getOrderId()));


        System.out.println("\nTask 3: Functional Interface");

        UnaryOperator<Double> discount=amount->amount-(amount*0.10);
        Function<Double,Double> tax=amount->amount*0.05;
        BiFunction<Double,Double,Double> payable=(amount,taxAmount)->amount+taxAmount;

        double originalAmount=5000;
        double discountedAmount=discount.apply(originalAmount);
        double taxAmount=tax.apply(discountedAmount);
        double finalAmount=payable.apply(discountedAmount,taxAmount);

        System.out.println("Original Amount: "+originalAmount);
        System.out.println("After Discount: "+discountedAmount);
        System.out.println("Tax: "+taxAmount);
        System.out.println("Payable Amount: "+finalAmount);


        System.out.println("\nTask 4: optional");

        double amount=findOrderById(orders,(short)1)
                .map(Order::getAmount)
                .orElse(0.0);
        System.out.println("Order Amount: "+amount);

        String message=findOrderById(orders,(short)20)
                .map(order->"Order Found")
                .orElse("Order Not Found");
        System.out.println(message);

        try{
            Order order=findOrderById(orders,(short)20)
                    .orElseThrow(()->new IllegalArgumentException("Order not found"));

            System.out.println(order.getOrderId());
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        int bonus=500;
        Predicate<Order> p=new Predicate<Order>(){
            public boolean test(Order o){
                return o.getAmount()>bonus;
            }
        };
        Predicate<Order> p1=o->o.getAmount()>bonus;
        orders.stream()
                .filter(p1)
                .forEach(o->System.out.println(o.getOrderId()));
    }
}
