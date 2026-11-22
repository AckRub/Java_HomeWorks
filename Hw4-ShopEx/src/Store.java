public class Store {
    private String storeName;
    private Product[] products;
    private int[] soldCount;
    private int productCount;

    public Store(String storeName, int capacity){
        this.storeName = storeName;
        this.products = new Product[capacity];
        this.soldCount = new int[capacity];

        for (int i = 0; i < capacity; i++)
            soldCount[i] = 0;

    }

    public void addProduct(Product product){
        for (int i = 0; i < products.length; i++){
            if (products[i] == null){
                products[i] = product;
                productCount++;
                return;
            }
            if (products[i].getName().equals(product.getName()))
                return;

        }
    }

    public int findProductIndex(int id){
        int i = 0;
        while (i < products.length){
            if (products[i].getId() == id)
                break;
            i++;
        }
        if (i == products.length)
            return -1;
        return i;
    }

    public boolean sellProduct(int id, int quantity){
        int i = 0;
        while (i < products.length){
            if (products[i].getId() == id){

                boolean valid = products[i].sell(quantity);
                if (valid)
                    soldCount[i] += quantity;

                return valid;
            }
            i++;
        }
        return false;
    }

    public void printAvailableProducts(){
        for (int i = 0; i < soldCount.length; i++){
            if (products[i].getStock() < 1)
                continue;
            System.out.println(products[i].getName());
        }
    }

    public void printSalesReport(){
        System.out.println("Store name: " + storeName);
        for (int i = 0; i < products.length; i++){
            if (products[i] == null)
                return;
            System.out.println(products[i].getName() + " : " + soldCount[i]);
        }
    }

    public int getTotalUnitsSold(){
        int sum = 0;
        for (int i = 0; i < products.length; i++)
            sum += soldCount[i];
        return sum;
    }

}
