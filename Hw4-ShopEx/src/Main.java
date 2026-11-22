//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Store store = new Store("Rubins_Store",3);
        Product notebook = new Product("Notebook",12.5, 3);
        Product pen = new Product("Pen",4.0, 2);
        Product bottle = new Product("Bottle",30.0, 0);

        store.addProduct(notebook);
        store.addProduct(pen);
        store.addProduct(bottle);

        store.printAvailableProducts();
        System.out.println("");

        Product test = new Product("test", 50.0, 1);
        store.addProduct(test);
        store.printAvailableProducts(); // should not print test (worked)
        System.out.println("");

        store.sellProduct(notebook.getId(),2);
        store.printSalesReport();
        System.out.println("");

        store.sellProduct(pen.getId(),3);
        store.printSalesReport(); // should not change
        System.out.println("");

        store.sellProduct(pen.getId(),2);
        store.printSalesReport(); // should change
        System.out.println("");

        bottle.setPrice(-5);
        System.out.println(bottle.getPrice());
        System.out.println("");

        store.printAvailableProducts();
        System.out.println("");

        store.printSalesReport();
        System.out.println("Overall sales amount: " + store.getTotalUnitsSold());
        System.out.println("");

        int i;
        for (i = 1000; i < Product.getNextId(); i++)
            System.out.println("ID: " + i);

        System.out.println("Next ID: " + i);
        System.out.println("");


    }
}