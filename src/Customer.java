public class Customer {

    private final String address;
    private final String name;

    public Customer(String name, String address) {
        this.name= name;
        this.address = address;
    }
    public String getName(){
        return name;
    }

    public String getAddress() {
        return address;
    }

    @Override
    public String toString() {
        return name + "\n" + address;
    }
}
