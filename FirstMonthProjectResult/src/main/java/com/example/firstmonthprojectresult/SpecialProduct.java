public class SpecialProduct extends Product{
    private String specialFeature;

    public SpecialProduct(String name, double price, int stock, String specialFeature) {
        super(name, price, stock);
        this.specialFeature = specialFeature;
    }

    public String getSpecialFeature() {
        return specialFeature;
    }

    public void setSpecialFeature(String specialFeature) {
        this.specialFeature = specialFeature;
    }

    @Override
    public String getInfo() {
        return "Name : " + getName() + ", Price : " + getPrice() + " AZN, Stock : " +
                getStock() + " eded, Xususiyyet : " + getSpecialFeature();
    }
}
