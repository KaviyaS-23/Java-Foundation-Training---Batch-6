package paymentfile;
import java.io.*;
import java.util.*;

public class PaymentProcessor {
    static List<Payment> payments=new ArrayList<>();
    static List<String> errors=new ArrayList<>();

    public static void processFile() {
        try(BufferedReader br=new BufferedReader(new FileReader("payments.csv"));
            AuditWriter audit=new AuditWriter("audit.txt")){
            String line;
            br.readLine();

            while((line=br.readLine())!=null) {
                try {
                    String[] data=line.split(",");
                    int id=Integer.parseInt(data[0]);
                    String name=data[1];
                    double amount;

                    try {
                        amount=Double.parseDouble(data[2]);
                    }
                    catch(NumberFormatException e) {
                        throw new InvalidAmountException("Invalid amount",e);
                    }

                    if(amount<=0) {
                        throw new InvalidAmountException("Amount must be positive", new IllegalArgumentException("Invalid amount")
                        );
                    }

                    Payment p=new Payment(id,name,amount,data[3]);
                    payments.add(p);

                    audit.write("SUCCESS: "+p);
                }
                catch(InvalidAmountException e) {
                    errors.add("InvalidAmountException");
                    audit.write("FAILED: "+e.getMessage());
                }
                catch(NumberFormatException e) {
                    errors.add("NumberFormatException");
                    audit.write("FAILED: Invalid payment ID");
                }
                catch(Exception e) {
                    errors.add("ValidationException");
                    audit.write("FAILED: "+e.getMessage());
                }
            }

            System.out.println("Processing completed");

        }
        catch(IOException e) {
            System.out.println(e.getMessage());
        }
    }
}

