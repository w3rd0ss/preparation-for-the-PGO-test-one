public class MenuItem {
    private String code;
    private String name;
    private double price;

    private static int productCount = 0;
    public MenuItem(String code, String name, double price){
        this.code = code;
        this.name= name;
        this.price = price;
        productCount++;
    }
    @Override
    public String toString(){
        return name + "("+ code +") - " + price + " PLN ";
    }
    public double getPrice(){
        return price;
    }
}