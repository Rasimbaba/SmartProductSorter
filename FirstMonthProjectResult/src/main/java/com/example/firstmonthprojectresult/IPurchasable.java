public interface IPurchasable {
    boolean purchase ( double money , Product product);
    String returnChange(double change);
}
