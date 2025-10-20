import java.util.ArrayList;
import java.util.List;



public class Invoice {
    private final String title;
    private final ArrayList <LineItem> lineItems;
    private final Customer customer;

    public Invoice(String title, Customer customer) {
        this.title = title;
        this.customer = customer;
        this.lineItems = new ArrayList<>();
    }

    public double getTotalAmountDue (){
        double total = 0.0;
        for (int i = 0; i < lineItems.size(); i++) {
            LineItem currentItem = lineItems.get(i);
            double itemTotal = currentItem.getTotal();
            total = total + itemTotal;
        }
        return total;
    }

    public String getTitle() {
        return title;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<LineItem> getLineItems() {
        return lineItems;
    }
    public void addLineItem(LineItem item) {
        lineItems.add(item);
    }

    @Override
    public String toString() {
        String output = "Invoice: " + title + "\n";
        output += "Customer:\n" + customer + "\n";
        output += "-----------------------------\n";
        output += "Items:\n";

        for (int i = 0; i < lineItems.size(); i++) {
            LineItem item = lineItems.get(i);
            String itemString = item.toString();
            output = output + itemString + "\n";
        }


        output += "-----------------------------\n";
        output += "Total Amount Due: $" + getTotalAmountDue() + "\n";
        return output;
    }


}
