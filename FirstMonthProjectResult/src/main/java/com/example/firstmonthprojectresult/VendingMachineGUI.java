import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class VendingMachineGUI extends Application {

    private VendingMachine machine;
    private ListView<String> productListView;
    private TextField quantityField;
    private TextField moneyField;
    private Label messageLabel;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Vending Machine");

        Product[] products = {
                new Product("Fanta", 0.7, 150),
                new Product("Cipsi", 1.5, 10),
                new Product("Dondurma", 2.5, 12),
                new Product("Shokolad", 3, 8),
                new SpecialProduct("Redbull", 4, 15, "Enerji verir")
        };
        machine = new VendingMachine(products);

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10, 10, 10, 10));
        grid.setVgap(8);
        grid.setHgap(10);

        // Product List
        Label productLabel = new Label("Mehsullar:");
        GridPane.setConstraints(productLabel, 0, 0);

        productListView = new ListView<>();
        updateProductList();
        productListView.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        GridPane.setConstraints(productListView, 0, 1, 2, 5);

        // Quantity
        Label quantityLabel = new Label("Eded:");
        GridPane.setConstraints(quantityLabel, 0, 6);
        quantityField = new TextField("1");
        GridPane.setConstraints(quantityField, 1, 6);

        // Money
        Label moneyLabel = new Label("Mebleg (AZN):");
        GridPane.setConstraints(moneyLabel, 0, 7);
        moneyField = new TextField();
        GridPane.setConstraints(moneyField, 1, 7);

        // Purchase Button
        Button purchaseButton = new Button("Almaq");
        GridPane.setConstraints(purchaseButton, 1, 8);
        purchaseButton.setOnAction(e -> purchaseButtonClicked());

        // Message Label
        messageLabel = new Label("Zehmet olmasa mehsul secin.");
        messageLabel.setWrapText(true);
        GridPane.setConstraints(messageLabel, 0, 9, 2, 1);

        grid.getChildren().addAll(productLabel, productListView, quantityLabel, quantityField, moneyField, purchaseButton, messageLabel);

        Scene scene = new Scene(grid, 450, 350);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void purchaseButtonClicked() {
        int selectedIndex = productListView.getSelectionModel().getSelectedIndex();
        if (selectedIndex < 0) {
            messageLabel.setText("Xeta: Zehmet olmasa mehsul secin.");
            return;
        }

        try {
            int quantity = Integer.parseInt(quantityField.getText());
            if (quantity <= 0) {
                messageLabel.setText("Xeta: Eded musbet olmalidir.");
                return;
            }
            double money = Double.parseDouble(moneyField.getText());
            if (money <= 0) {
                messageLabel.setText("Xeta: Mebleg musbet olmalidir.");
                return;
            }

            String result = machine.selectProduct(selectedIndex, quantity, money);
            messageLabel.setText(result.replace("\n", " "));
            updateProductList();
            moneyField.clear();


        } catch (NumberFormatException e) {
            messageLabel.setText("Xeta: Eded ve mebleg duzgun daxil edilmelidir.");
        }
    }

    private void updateProductList() {
        ObservableList<String> productItems = FXCollections.observableArrayList();
        for (Product p : machine.getProducts()) {
            productItems.add(p.getInfo());
        }
        productListView.setItems(productItems);
    }
}
