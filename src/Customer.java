import java.util.Objects;

public class Customer {
    //define attributes
    private String name;
    private SuperMarket superMarket;

    //constructor
    public Customer(String name) {
        this.name = name;
    }

    //optional helpers to expose name and superMarket to other classes
    public String getName() {
        return name;
    }

    public SuperMarket getSuperMarket() {
        return superMarket;
    }

    public void goToSuperMarket(SuperMarket superMarket){
        this.superMarket = superMarket;
    }

    //called from class Main to register the sale
    public void buyItem(String productName, int amount){
        String product = productName.toLowerCase(); //change to lowercase so the if statements will work

        if (Objects.equals(product, "brood") || Objects.equals(product, "bread")) {
            superMarket.buyBread(amount);
        } else if (Objects.equals(product, "fruit")) {
            superMarket.buyFruit(amount);
        } else if (Objects.equals(product, "billenlint") || Objects.equals(product, "toiletpaper")) {
            superMarket.buyToiletPaper(amount);
        } else if (Objects.equals(product, "kaas") || Objects.equals(product, "cheese")) {
            superMarket.buyCheese(amount);
        }
    }
}

