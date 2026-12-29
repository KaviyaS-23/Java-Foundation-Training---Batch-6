package feediscount;

public interface DiscountRule {
    double applyDiscount(double fee);

    default void display(String name){
        System.out.println(name+" discount applied");
    }
}
