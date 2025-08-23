public class VendingMachine implements IPurchasable {

    private Product[] products;

    public VendingMachine(Product[] products) {
        this.products = products;
    }

    public Product[] getProducts() {
        return products;
    }

    public String selectProduct(int index, int quantity, double insertedMoney) {
        if (index < 0 || index >= products.length) {
            return "Xeta : Mehsulu duz secin !!";
        }
        Product selectedProduct = products[index];
        if (selectedProduct.getStock() < quantity) {
            return "Xeta : Kifayet qeder mehsul yoxdur";
        }
        double totalPrice = quantity * selectedProduct.getPrice();

        if (totalPrice > insertedMoney) {
            return "Xeta : Kifayet qeder pulunuz yoxdur .";
        }
        selectedProduct.setStock(selectedProduct.getStock() - quantity);
        double change = insertedMoney - totalPrice;

        return "Alish ugurla basha catdi. Odenilen mebleg: " + totalPrice + " AZN. " + returnChange(change);
    }

    @Override
    public boolean purchase(double money, Product product) {
        return money >= product.getPrice();
    }

    @Override
    public String returnChange(double change) {
        return "Sizin qaliq pulunuz : " + change + " AZN.";
    }
}
