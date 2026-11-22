public class Product {
    private static int nextId = 1000;
    private int id;
    private String name;
    private double price;
    private int stock;

    public Product(String name, double price, int stock){
        boolean name1 = setName(name);
        boolean price1 = setPrice(price);
        boolean stock1 = setStock(stock);

        if (!name1)
            this.name = "Unknown";

        if (!price1)
            this.price = 1.0;

        if (!stock1)
            this.stock = 0;

        id = nextId;
        nextId++;
    }

    public int getId() {
        return id;
    }

    public int getStock() {
        return stock;
    }

    public boolean setStock(int stock) {
        if (stock < 0){
            return false;
        }
        this.stock = stock;
        return true;
    }

    public double getPrice() {
        return price;
    }

    public boolean setPrice(double price) {
        if (price < 0){
            return false;
        }
        this.price = price;
        return true;
    }

    public String getName() {
        return name;
    }

    public boolean setName(String name) {
        if (name == null || name.strip().isBlank()){
            return false;
        }
        this.name = name;
        return true;
    }

    public boolean sell(int quantity){
        if (stock < quantity || quantity <= 0) {
            return false;
        }
        stock -= quantity;
        return true;
    }

    public String getInfo(){
        return "Product_ID: " + id + ", Name: " + name + ", Price: " + price + ", Stock" + stock;
    }

    public static int getNextId() {
        return nextId;
    }


}
