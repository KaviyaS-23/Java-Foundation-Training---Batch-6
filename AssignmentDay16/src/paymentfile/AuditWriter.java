package paymentfile;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class AuditWriter implements AutoCloseable {
    private BufferedWriter writer;

    public AuditWriter(String fileName) throws IOException {
        writer=new BufferedWriter(new FileWriter(fileName));
        System.out.println("Audit Writer Opened");
    }
    public void write(String message) throws IOException {
        writer.write(message);
        writer.newLine();
    }

    @Override
    public void close() throws IOException {
        writer.close();
        System.out.println("Audit Writer Closed");
    }
}
