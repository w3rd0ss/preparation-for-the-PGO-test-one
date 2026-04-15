public class Main {
    public static void main(String[] args){
        MenuItem espresso = new MenuItem("CO1", "Espresso", 9.50);
        MenuItem latte = new MenuItem("CO2", "Latte", 9.50);

        CafeCustomer me = new CafeCustomer("w3rd0ss", "student@pjwstk.edu.pl");

        me.addToBasket(espresso);
        me.addToBasket(latte);


        System.out.println(me);

        double finalBill = me.calculateTotal();
        System.out.println("Total Bill to pay: " + finalBill + "PLN");

    }
}
