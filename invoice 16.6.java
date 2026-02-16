public class InvoiceGenerator {
    public static void main(String[] args) {

        String customerName = "Anjali";
        String product = "Laptop";
        int quantity = 2;
        double price = 45000;
        double total = quantity * price;

        StringBuilder invoice = new StringBuilder();

        invoice.append("------- INVOICE -------\n");
        invoice.append("Customer Name: ").append(customerName).append("\n");
        invoice.append("Product: ").append(product).append("\n");
        invoice.append("Quantity: ").append(quantity).append("\n");
        invoice.append("Price: ").append(price).append("\n");
        invoice.append("Total Amount: ").append(total).append("\n");
        invoice.append("-----------------------");

        System.out.println(invoice.toString());
    }
}

