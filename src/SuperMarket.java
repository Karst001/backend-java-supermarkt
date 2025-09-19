public class SuperMarket {
    //define the attributes that use class Product
    public Product bread;
    public Product fruit;
    public Product toiletPaper;
    public Product cheese;

    //constructor that can be called to set values
    public SuperMarket(Product bread, Product fruit, Product toiletPaper, Product cheese) {
        //check if the attributes are null, if so exit and warn user
        if (bread.name == null || bread.unitPrice == 0 || bread.amount == 0) {
            return;
        } else if (fruit.name == null || fruit.unitPrice == 0 || fruit.amount == 0) {
            return;
        } else if (toiletPaper.name == null || toiletPaper.unitPrice == 0 || toiletPaper.amount == 0) {
            return;
        } else if (cheese.name == null || cheese.unitPrice == 0 || cheese.amount == 0) {
            return;
        }

        //good to go, assign the passed attributes to the local attributes so values can be updated and used
        this.bread = bread;
        this.fruit = fruit;
        this.toiletPaper = toiletPaper;
        this.cheese = cheese;
    }

    //helper method to update stock qty and print result
    private void buyItem(Product product, int amount) {
        if (amount <= 0) {
            System.out.println("Warning: you cannot order a negative quantity.");
            return;
        }

        if (amount > product.amount) {
            System.out.println("You cannot buy " + amount + " units of product " + product.name + ", unfortunately we only have " + product.amount + " in stock.");
        } else {
            //deduct the sold amount from existing product amount
            product.amount -= amount;
            double totalOrderValue = amount * product.unitPrice;
            System.out.println("You bought " + amount + " pcs. of " + product.name + " for a total of " + totalOrderValue + " euros.");
        }
    }

    //exposed methods called from class Customer
    public void buyBread(int amount){
        buyItem(this.bread, amount);
    }

    public void buyFruit(int amount){
        buyItem(this.fruit, amount);
    }

    public void buyToiletPaper(int amount){
        buyItem(this.toiletPaper, amount);
    }

    public void buyCheese(int amount){
        buyItem(this.cheese, amount);
    }

}
