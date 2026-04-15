import java.util.ArrayList;
public class CafeCustomer {
    private String name;
    private String email;
    private ArrayList<MenuItem> basket;

    public CafeCustomer(String name, String email){
        this.name = name;
        this.email = email;
        this.basket = new ArrayList<>();
    }
    public void addToBasket(MenuItem item){
        basket.add(item);
    }
    @Override
    public String toString() {
        return "Custumer:" + name +", Items in Basket: " + basket;
    }
    public double calculateTotal(){
        double total = 0.0;
        for (MenuItem item : basket){
            total += item.getPrice();
        }
        return total;
    }
}