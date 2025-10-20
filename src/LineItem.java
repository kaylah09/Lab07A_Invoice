import java.util.List;

public class LineItem {
    private final Product product;
    private final int quantity;

    public LineItem (Product product, int quantity){
        this.product = product;
        this.quantity = quantity;


    }
    public double getTotal (){
        return quantity * product.getUnitPrice();
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return String.format("%-20s %5d   $%6.2f   $%7.2f",
                product.getName(), quantity, product.getUnitPrice(), getTotal());
    }

}
