interface IMixable {
    void mix();
}

abstract class Drink {
    protected String id;
    protected String name;
    protected double price;

    public Drink(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public abstract double calculatePrice();

    public void displayInfo() {
        System.out.println("--- THONG TIN DO UONG ---");
        System.out.println("Ma do uong: " + id);
        System.out.println("Ten do uong " + name);
        System.out.println("Gia do uong: " + price);
    }
}

class Coffee extends Drink {
    boolean hasMilk;

    public Coffee(String id, String name, double price, boolean hasMilk) {
        super(id, name, price);
        this.hasMilk = hasMilk;
    }

    @Override
    public double calculatePrice() {
        if (hasMilk) {
            return price += 500;
        } else {
            return price;
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        if (hasMilk) {
            System.out.println("Co sua");
        } else {
            System.out.println("Den da");
        }
    }
}

class FruitJuice extends Drink implements IMixable {
    int discountPercent;

    public FruitJuice(String id, String name, double price, int discountPercent) {
        super(id, name, price);
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculatePrice() {
        return price - (price * discountPercent / 100);
    }

    @Override
    public void mix() {
        System.out.println("Dang ep trai cay tuoi...");
    }

}

public class Main {
    public static void main(String[] args) {
        Drink[] drinks = new Drink[3];
        drinks[0] = new Coffee("1", "Bac siu", 30000, true);
        drinks[1] = new FruitJuice("2", "Nuoc cam", 40000, 10);
        for (int i = 0; i < drinks.length; i++) {
            if (drinks[i] != null) {
                drinks[i].displayInfo();
                System.out.println("Thanh tien: " + drinks[i].calculatePrice());
                if(drinks[i] instanceof FruitJuice){
                    FruitJuice fJuice = (FruitJuice) drinks[i];
                    fJuice.mix();
                }
                
            }
        }
    }
}