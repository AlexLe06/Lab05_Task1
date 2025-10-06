/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab05_fall;

import javafx.application.Application;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author tanal
 */
public class Lab05_Fall extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        GridPane root = new GridPane();
        root.setVgap(20);
        root.setHgap(20);
        root.setPadding(new Insets(20));
        
        Label selectionBagStyle = new Label("Select Bag Style");
        ListView<String> bagTypes = new ListView<>();
        String[] bags = {"Full Decorative", "Beaded", "Pirate Design", "Fringed", "Leather", "Plain"};
        bagTypes.setItems(FXCollections.observableArrayList(bags));
        bagTypes.setPrefHeight(Integer.MAX_VALUE);
        Label result = new Label();
//        String message = "no text";
        
        ComboBox<String> bagQuantity = new ComboBox<>();
        ComboBox<String> bagSize = new ComboBox<>();
        for (int i = 1; i <= 10 ; i++){
            bagQuantity.getItems().add(String.valueOf(i));
        }
        bagSize.getItems().addAll("Small", "Medium", "Large");
        bagSize.setPromptText("Select Size");
        bagSize.setEditable(true);
        bagSize.setVisibleRowCount(3);
        bagQuantity.setPromptText("Select Quantity");
        bagQuantity.setEditable(true);
        bagQuantity.setVisibleRowCount(10);
        
//        bagTypes.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
//                if (newSelection != null) {
//                System.out.println("Selected Bag Style: " + newSelection);
//                String bagType = newSelection;
//            }       
//        });
        
        Button orderButton = new Button("Create Order");
        Button clearButton = new Button("Clear Selection");
        
        orderButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                String selectedQuantity = bagQuantity.getValue();  
                String selectedSize = bagSize.getValue();
                String selectedBagType = bagTypes.getSelectionModel().getSelectedItem();
                if (selectedQuantity != null && !selectedQuantity.trim().isEmpty() && selectedSize != null && !selectedSize.trim().isEmpty()) {
                    result.setText("You have "+ selectedSize.toLowerCase() 
                            + " " + selectedBagType.toLowerCase() + " "+ selectedQuantity + " bags");
                    bagQuantity.setValue(null);
                    bagSize.setValue(null);
                    bagTypes.getSelectionModel().clearSelection();
                } else {
                    result.setText("You have not selected a bag quantity, bag type or bag size");
                }
            }
        });
        
        clearButton.setOnAction(e -> {
            bagTypes.getSelectionModel().clearSelection();
            bagQuantity.setValue(null);
            result.setText("");
        });
        
        HBox hbox = new HBox(orderButton, clearButton);
        hbox.setSpacing(10);
        HBox hbox2 = new HBox(new Label("Select Quantity"), bagQuantity);
        hbox2.setSpacing(10);
        HBox hbox3 = new HBox(new Label("Select Bag Size"), bagSize);
        hbox3.setSpacing(10);
        VBox vbox = new VBox(hbox2, hbox3);
        vbox.setSpacing(50);
        
        root.add(selectionBagStyle, 0, 1);
        root.add(bagTypes, 1, 1);
        root.add(hbox, 2, 2);
        root.add(vbox,2, 1);
        root.add(result, 0, 2);
        Scene scene = new Scene(root, 1000, 400);
        primaryStage.setTitle("Bag Order Form");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
