import java.util.Scanner;

public class Main {
    static SuperMarket superMarket;
    static Customer customer;

    //define attributes
    static String productName; //define here as static so the value can be called again in setAmount()
    static int amount;

    //define scanner
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        //create the various product and assign values to it
        //use below line to test passing null values to SuperMarket, it will show error from this method line 28
        //Product bread = new Product(null, 2.50, 25); //price per unit = 2.50, we have 25 in stock

        Product bread = new Product("Brood", 2.50, 25); //price per unit = 2.50, we have 25 in stock
        Product fruit = new Product("Fruit", 1.75, 15);
        Product toiletPaper = new Product("Billenlint", 8.25, 10);
        Product cheese = new Product("Kaas", 3.25, 1);

        // instantiate these two classes otherwise they remain empty
        superMarket = new SuperMarket(bread, fruit, toiletPaper, cheese);

        if (superMarket.bread == null || superMarket.fruit == null || superMarket.toiletPaper == null || superMarket.cheese == null) {
            System.out.println("Supermarket is null and not allowed, please fix and try again");
            return;
        }

        customer = new Customer("Bob");
        customer.goToSuperMarket(superMarket);

        //call the helpers to trigger input from user
        setProductName();
        setAmount();

        //make the final sale
        customer.buyItem(productName, amount);
    }

    //helpers to prompt the messages to user
    private static void setProductName(){
        System.out.println("Which product do you want to purchase?");
        productName = scanner.nextLine().trim();
        System.out.println("Product opgeslagen: " + productName);
    }

    private static void setAmount(){
        System.out.println("How many of product '" + productName + " do you wish to purchase?");
        amount = scanner.nextInt();
        System.out.println("Aantal opgeslagen : " + amount);
    }
    //
}
