package feediscount;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

public class FeeDiscountApp{

    static double calculateTax(double fee){
        return fee*0.05;
    }
    double addTax(double fee){
        return fee+calculateTax(fee);
    }

    static Optional<String> findStudent(int id){
        if(id==101){
            return Optional.of("Asha");
        }
        else if(id==102){
            return Optional.of("Rahul");
        }
        return Optional.empty();
    }

    public static void main(String[] args){
        double fee=50000;

        System.out.println("Task 1: Discount Rules");
        DiscountRule earlyBird=f->f-(f*10/100);
        DiscountRule sibling=f->f-(f*5/100);
        DiscountRule scholarship=f->f-(f*15/100);

        System.out.println("Original Fee: "+fee);

        System.out.println("Early Bird: "+earlyBird.applyDiscount(fee));
        earlyBird.display("Early Bird");

        System.out.println("Sibling: "+sibling.applyDiscount(fee));
        sibling.display("Sibling");

        System.out.println("Scholarship: "+scholarship.applyDiscount(fee));
        scholarship.display("Scholarship");

        System.out.println("\nTask 2: Discount Chaining");

        Function<Double,Double> discount10=f->f-(f*10/100);
        Function<Double,Double> discount5=f->f-(f*5/100);
        double andThenResult=discount10.andThen(discount5).apply(fee);
        double composeResult=discount5.compose(discount10).apply(fee);
        System.out.println("andThen: "+andThenResult);
        System.out.println("compose: "+composeResult);

        System.out.println("\nTask 3: Refactoring");
        BiFunction<Double,Double,Double> calculateFee= (f,d)->f-(f*d/100);
        System.out.println("Fee after discount: "+calculateFee.apply(fee,10.0));

        Function<Double,Double> tax=FeeDiscountApp::calculateTax;
        System.out.println("Tax amount: "+tax.apply(fee));

        findStudent(101).ifPresentOrElse(name->System.out.println("Student: "+name),
                ()->System.out.println("Student not found")
        );

        System.out.println("\nTask 4: Method References");
        Function<Double,Double> staticMethod=FeeDiscountApp::calculateTax;
        System.out.println("Static: "+staticMethod.apply(10000.0));

        FeeDiscountApp obj=new FeeDiscountApp();
        Function<Double,Double> boundMethod=obj::addTax;
        System.out.println("Bound Instance: "+boundMethod.apply(10000.0));

        Function<String,String> unboundMethod=String::toUpperCase;
        System.out.println("Unbound Instance: "+unboundMethod.apply("student"));


        Supplier<ArrayList<String>> constructor=ArrayList::new;
        ArrayList<String> students=constructor.get();
        students.add("Asha");
        System.out.println("Constructor: "+students);

        System.out.println("\nTask 5: Optional");

        // Wrong way
        Optional<String> result=findStudent(101);
        if(result.isPresent()){
            System.out.println("Misuse: "+result.get());
        }

        // Correct way 
        String name=findStudent(101)
                .map(String::toUpperCase)
                .orElse("Student not found");
        System.out.println("Correct: "+name);

        try{
            String student=findStudent(103)
                    .orElseThrow(()->new NoSuchElementException("Student not found"));

            System.out.println(student);
        }
        catch(NoSuchElementException e){
            System.out.println(e.getMessage());
        }
    }
}
