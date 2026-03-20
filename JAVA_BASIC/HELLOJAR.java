import java.util.*;
import java.io.*;

public class HELLOJAR {
    public static void main(String[] args) {
        PaymentController pc = new PaymentController();
        Invoice invoice = pc.getInvoice();
        InvoiceView.show(invoice);            

}   
}