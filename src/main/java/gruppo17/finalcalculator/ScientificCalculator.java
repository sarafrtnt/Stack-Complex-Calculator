/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gruppo17.finalcalculator;

import java.io.IOException;
import java.util.Stack;
import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

/**
 *
 * @author Asus
 */
public class ScientificCalculator extends Application {
    private final String name = "Programmable Scientific Calculator";
    
    @Override
   public void start(Stage stage) throws IOException {
        double a = 0;
        double b = 0;
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Calculator.fxml"));
        Parent root = loader.load();
        CalculatorController calculator = loader.getController();
        ComplexNumber complexNumber = new ComplexNumber(a,b);
        StackCalculator stack = new StackCalculator(complexNumber, calculator);
        VarToValue variable = new VarToValue(stack);
        calculator.init(stack, complexNumber, variable);
        Scene scene = new Scene(root, 650, 600);
        stage.setScene(scene);
        stage.setTitle(name);
        Image icon = new Image(getClass().getResourceAsStream("calculator.png"));
        stage.getIcons().add(icon);
        stage.show();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
