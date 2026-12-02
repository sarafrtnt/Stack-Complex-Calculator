/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gruppo17.finalcalculator;

import java.awt.event.ActionListener;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Timer;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;

/**
 *
 * @author Asus
 */
public class CalculatorController implements Initializable {

    @FXML
    Label lblInputDisplay, lblInput1, lblInput2, lblInput3, lblInput4, lblInput5, lblInput6, lblInput7, lblInput8, lblInput9, lblInput10, lblInput11, lblInput12, lblError;

    /*
    * Buttons
     */
    @FXML
    Button btnDivide, btnMultiply, btnSubtract, btnAdd, btnEnter, btnClear, btnSwap, btnOver,
            btnDup, btnDrop, btnDot, btnZero, btnOne, btnTwo, btnThree, btnFour, btnFive,
            btnSix, btnSeven, btnEight, btnNine, btnSqrt, btnLess, btnDel,
            btnX, btnNegate, btnJ, btnSolve, btnAbc, btnNumber, btnA, btnB, btnC, btnD, btnE, btnF, btnG,
            btnH, btnI, btnK, btnL, btnM, btnN, btnO, btnP, btnQ, btnR, btnS, btnT, btnU, btn, btnV, btnW, X, btnY, btnZ;

    @FXML
    private ImageView img;
    public Pane Pane2 = new Pane();
    public Pane Pane1 = new Pane();
    private StackCalculator stack;
    private ComplexNumber number;
    private VarToValue variable;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        //To change body of generated methods, choose Tools | Templates.
        img.setImage(new Image(ScientificCalculator.class.getResource("bg.png").toExternalForm()));
    }

    public void init(StackCalculator stack, ComplexNumber number, VarToValue variable) {
        this.number = number;
        this.stack = stack;
        this.variable = variable;
    }

    public void clearLabels() {
        /*
        Il metodo clearLabels è responsabile del settaggio a "" di tutte le label relative ai valori presenti 
        nello Stack.
         */
        lblInput1.setText("");
        lblInput2.setText("");
        lblInput3.setText("");
        lblInput4.setText("");
        lblInput5.setText("");
        lblInput6.setText("");
        lblInput7.setText("");
        lblInput8.setText("");
        lblInput9.setText("");
        lblInput10.setText("");
        lblInput11.setText("");
        lblInput12.setText("");
    }

    public void updateDisplay() {
        /*
        Il metodo updateDisplay è responsabile dell'aggiornamento del display contenente i valori 
        presenti nello Stack, utilizza uno switch case per gestire tutti i casi possibili.
         */
        int size = stack.size();

        lblInputDisplay.setText("");
        clearLabels();

        /*
        setta la label a "" per poi settarle correttamente al valore della corrispondente
        posizione dello Stack
         */
        if (size > 12) { //casistica di size dello stack>12
            lblInput1.setText(String.valueOf(stack.get(size - 1)));
            lblInput2.setText(String.valueOf(stack.get(size - 2)));
            lblInput3.setText(String.valueOf(stack.get(size - 3)));
            lblInput4.setText(String.valueOf(stack.get(size - 4)));
            lblInput5.setText(String.valueOf(stack.get(size - 5)));
            lblInput6.setText(String.valueOf(stack.get(size - 6)));
            lblInput7.setText(String.valueOf(stack.get(size - 7)));
            lblInput8.setText(String.valueOf(stack.get(size - 8)));
            lblInput9.setText(String.valueOf(stack.get(size - 9)));
            lblInput10.setText(String.valueOf(stack.get(size - 10)));
            lblInput11.setText(String.valueOf(stack.get(size - 11)));
            lblInput12.setText(String.valueOf(stack.get(size - 12)));
        }
        switch (size) {
            case 0:
                lblInput1.setText("");
                break;
            case 1:
                lblInput1.setText(String.valueOf(stack.get(size - 1)));
                break;
            case 2:
                lblInput1.setText(String.valueOf(stack.get(size - 1)));
                lblInput2.setText(String.valueOf(stack.get(size - 2)));
                break;
            case 3:
                lblInput1.setText(String.valueOf(stack.get(size - 1)));
                lblInput2.setText(String.valueOf(stack.get(size - 2)));
                lblInput3.setText(String.valueOf(stack.get(size - 3)));
                break;
            case 4:
                lblInput1.setText(String.valueOf(stack.get(size - 1)));
                lblInput2.setText(String.valueOf(stack.get(size - 2)));
                lblInput3.setText(String.valueOf(stack.get(size - 3)));
                lblInput4.setText(String.valueOf(stack.get(size - 4)));
                break;
            case 5:
                lblInput1.setText(String.valueOf(stack.get(size - 1)));
                lblInput2.setText(String.valueOf(stack.get(size - 2)));
                lblInput3.setText(String.valueOf(stack.get(size - 3)));
                lblInput4.setText(String.valueOf(stack.get(size - 4)));
                lblInput5.setText(String.valueOf(stack.get(size - 5)));

                break;
            case 6:
                lblInput1.setText(String.valueOf(stack.get(size - 1)));
                lblInput2.setText(String.valueOf(stack.get(size - 2)));
                lblInput3.setText(String.valueOf(stack.get(size - 3)));
                lblInput4.setText(String.valueOf(stack.get(size - 4)));
                lblInput5.setText(String.valueOf(stack.get(size - 5)));
                lblInput6.setText(String.valueOf(stack.get(size - 6)));
                break;
            case 7:
                lblInput1.setText(String.valueOf(stack.get(size - 1)));
                lblInput2.setText(String.valueOf(stack.get(size - 2)));
                lblInput3.setText(String.valueOf(stack.get(size - 3)));
                lblInput4.setText(String.valueOf(stack.get(size - 4)));
                lblInput5.setText(String.valueOf(stack.get(size - 5)));
                lblInput6.setText(String.valueOf(stack.get(size - 6)));
                lblInput7.setText(String.valueOf(stack.get(size - 7)));
                break;
            case 8:
                lblInput1.setText(String.valueOf(stack.get(size - 1)));
                lblInput2.setText(String.valueOf(stack.get(size - 2)));
                lblInput3.setText(String.valueOf(stack.get(size - 3)));
                lblInput4.setText(String.valueOf(stack.get(size - 4)));
                lblInput5.setText(String.valueOf(stack.get(size - 5)));
                lblInput6.setText(String.valueOf(stack.get(size - 6)));
                lblInput7.setText(String.valueOf(stack.get(size - 7)));
                lblInput8.setText(String.valueOf(stack.get(size - 8)));
                break;
            case 9:
                lblInput1.setText(String.valueOf(stack.get(size - 1)));
                lblInput2.setText(String.valueOf(stack.get(size - 2)));
                lblInput3.setText(String.valueOf(stack.get(size - 3)));
                lblInput4.setText(String.valueOf(stack.get(size - 4)));
                lblInput5.setText(String.valueOf(stack.get(size - 5)));
                lblInput6.setText(String.valueOf(stack.get(size - 6)));
                lblInput7.setText(String.valueOf(stack.get(size - 7)));
                lblInput8.setText(String.valueOf(stack.get(size - 8)));
                lblInput9.setText(String.valueOf(stack.get(size - 9)));

                break;
            case 10:
                lblInput1.setText(String.valueOf(stack.get(size - 1)));
                lblInput2.setText(String.valueOf(stack.get(size - 2)));
                lblInput3.setText(String.valueOf(stack.get(size - 3)));
                lblInput4.setText(String.valueOf(stack.get(size - 4)));
                lblInput5.setText(String.valueOf(stack.get(size - 5)));
                lblInput6.setText(String.valueOf(stack.get(size - 6)));
                lblInput7.setText(String.valueOf(stack.get(size - 7)));
                lblInput8.setText(String.valueOf(stack.get(size - 8)));
                lblInput9.setText(String.valueOf(stack.get(size - 9)));
                lblInput10.setText(String.valueOf(stack.get(size - 10)));
                break;
            case 11:
                lblInput1.setText(String.valueOf(stack.get(size - 1)));
                lblInput2.setText(String.valueOf(stack.get(size - 2)));
                lblInput3.setText(String.valueOf(stack.get(size - 3)));
                lblInput4.setText(String.valueOf(stack.get(size - 4)));
                lblInput5.setText(String.valueOf(stack.get(size - 5)));
                lblInput6.setText(String.valueOf(stack.get(size - 6)));
                lblInput7.setText(String.valueOf(stack.get(size - 7)));
                lblInput8.setText(String.valueOf(stack.get(size - 8)));
                lblInput9.setText(String.valueOf(stack.get(size - 9)));
                lblInput10.setText(String.valueOf(stack.get(size - 10)));
                lblInput11.setText(String.valueOf(stack.get(size - 11)));
                break;
            case 12:
                lblInput1.setText(String.valueOf(stack.get(size - 1)));
                lblInput2.setText(String.valueOf(stack.get(size - 2)));
                lblInput3.setText(String.valueOf(stack.get(size - 3)));
                lblInput4.setText(String.valueOf(stack.get(size - 4)));
                lblInput5.setText(String.valueOf(stack.get(size - 5)));
                lblInput6.setText(String.valueOf(stack.get(size - 6)));
                lblInput7.setText(String.valueOf(stack.get(size - 7)));
                lblInput8.setText(String.valueOf(stack.get(size - 8)));
                lblInput9.setText(String.valueOf(stack.get(size - 9)));
                lblInput10.setText(String.valueOf(stack.get(size - 10)));
                lblInput11.setText(String.valueOf(stack.get(size - 11)));
                lblInput12.setText(String.valueOf(stack.get(size - 12)));
        }
    }

    public void handleEnter(ActionEvent event) throws InterruptedException {
        /*
        Il metodo handleEnter è responsabile della gestione dell'inserimento nello Stack, gestisce oltre l'inserimento
        anche il formato, lo stato dello Stack nel caso di operazioni che richiedono operandi o operatori
        attraverso un blocco try-catch, al cui interno sono gestite tutte le casistiche trattate nel documento dei
        Requisiti.
         */
        lblError.setText("");
        try { //try-catch per la gestione delle eccezioni.
            String input = lblInputDisplay.getText();

            if (StackCalculator.binaryOperator(input)) { //Verifica di tutti i casi possibili di valori da confermare
                // Operatore aritmetico
                if (stack.size() >= 2 && !StackCalculator.operator(stack.peek())) {
                    stack.push(input);
                    lblError.setText("Press = to solve");
                } else {
                    throw new CalcolatriceException("Not Enough numbers", " Please Try Again.");
                }
            } else if (StackCalculator.operand(input)) {
                // Numero reale o immaginario
                if (StackCalculator.operand(input)) {
                    stack.push(input);
                    lblError.setText("Make a move: insert operand, operator or command");
                } else {
                    throw new NotValidFormatException("Not Valid Format:", " Please Try Again.");
                }
            } else if (input.equals(".")) { // input utente "." ---> errore
                throw new NotValidFormatException("Not Valid Format:", " Please Try Again.");
            } else if (input.matches("^-?\\d*\\.+$")) {
                // Inserisci il numero nello stack con uno zero dopo il punto
                stack.push(input + "0");
                lblError.setText("Make a move: insert operand, operator or command");
            } else if (StackCalculator.variableCommand(input)) {
                // Stringa del tipo (<x,>x,+x,-x), chiama perform della classe Variable

                if (input.contains("<")) { //sempre possibile dato l'inizializzazione a 0.0
                    variable.Solve(input);
                    lblError.setText("Make a move: insert operand, operator or command");
                } else {
                    if (stack.isEmpty()) {
                        throw new EmptyStackException("Stack is empty:", " Please insert a number.");
                    }
                    if (StackCalculator.operator(stack.peek())) {
                        throw new NotValidFormatException("Not Valid Format : ", "Try again");
                    }
                    variable.Solve(input);
                    lblError.setText("Rember the value inside your variable!");
                }

            } else if (input.equals("√")) {
                // Radice quadrata
                if (StackCalculator.operator(stack.peek())) {
                    throw new NotValidFormatException("Not Valid Operation:", " Try again");
                } else if (!stack.isEmpty()) {
                    stack.push(input);
                    lblError.setText("Press = to solve");
                } else {
                    throw new CalcolatriceException("Stack is empty:", " Insert a number.");
                }
            } else if (input.equals("+-")) {
                // Cambia il segno dell'ultimo elemento nello stack
                if (StackCalculator.operator(stack.peek())) {
                    throw new NotValidFormatException("Not Valid Operation:", " Try again");
                } else if (!stack.isEmpty()) {
                    stack.push(input);
                    lblError.setText("Press = to solve");
                } else {
                    throw new CalcolatriceException("Stack is empty:", " Insert a number.");
                }
            } else if (input.equals("Swap")) {
                stack.swap();
            } else if (input.equals("Dup")) {
                stack.dup();
            } else if (input.equals("Drop")) {
                stack.drop();
            } else if (input.equals("Over")) {
                stack.over();
            } else if (input.equals("Clear")) {
                stack.clear();
                lblError.setText("Make a move: insert operand, operator or command");
            } else if (input.equals("=")) {
                stack.solve();
                lblError.setText("Make a move: insert operand, operator or command");
            } else {
                throw new NotValidFormatException("Not Valid Format:", " Try again");
            }
        } catch (CalcolatriceException e) {
            System.err.println(e.getHeaderText() + e.getContentText());
            e.printStackTrace();
            lblError.setText(e.getHeaderText() + e.getContentText());
        }
        updateDisplay();

    }

    public void handleDot(ActionEvent ae) {
        /*
        Il metodo handleDot è responsabile dell'inserimento del "."
         */
        String currentDisplayText = lblInputDisplay.getText();

        if (currentDisplayText.isEmpty() || !currentDisplayText.equals(".")) {
            /*
            se il currentDisplay  è "" oppure non è uguale al "." ---> aggiungi il "."
             */
            lblInputDisplay.setText(currentDisplayText + ".");
        }
    }

    public void handleSolve() {
        /*
        Il metodo handleSolve è responsabile dell'inserimento a display dell'operatore = ,visualizzando
        una label di aiuto all'usabilità da parte dell'utente
         */
        String text = lblInputDisplay.getText();
        lblInputDisplay.setText("");
        lblInputDisplay.setText(text + "=");
        lblError.setText("Press enter to confirm");

    }

    public void handleLetter(ActionEvent event) {
        /*
        Il metodo handleLetter è responsabile dell'inserimento a display di qualsiasi delle 26 lettere 
        dell'alfabeto come definito nel documento dei Requisiti.
         */
        String s = lblInputDisplay.getText();
        Button letter = (Button) event.getSource();
        String buttonText = letter.getText();
        lblInputDisplay.setText(s + buttonText);
    }

    public void handleJ(ActionEvent ae) {
        /*
        Il metodo handleJ r è responsabile della visione a display della lettera J, responsabile
        della gestione dei numeri complessi come definito nel documento dei Requisiti.
         */
        String text = lblInputDisplay.getText();
        lblInputDisplay.setText("");
        lblInputDisplay.setText(text + "j");
    }

    public void handleX(ActionEvent ae) {
        /*
        Il metodo handleX è responsabile della visione a display della lettera (variabile) x
         */
        String text = lblInputDisplay.getText();
        lblInputDisplay.setText("");
        lblInputDisplay.setText(text + "x");
    }

    public void handleAdd(ActionEvent ae) {
        /*
        Il metodo handleAdd è responsabile della visione a display dell'operatore binario +
         */
        String text = lblInputDisplay.getText();
        if (StackCalculator.stackCommand(text)) {
            lblInputDisplay.setText("+");
            lblError.setText("Press enter to confirm");
        } else {

            lblInputDisplay.setText("");
            lblInputDisplay.setText(text + "+");
            lblError.setText("Press enter to confirm");
        }
    }

    public void handleSubtract(ActionEvent ae) {
        /*
        Il metodo handleSubtract è responsabile della visione a display dell'operatore binario -
         */

        String text = lblInputDisplay.getText();
        if (StackCalculator.stackCommand(text)) {
            lblInputDisplay.setText("-");
            lblError.setText("Press enter to confirm");
        } else {

            lblInputDisplay.setText("");
            lblInputDisplay.setText(text + "-");
            lblError.setText("Press enter to confirm");
        }

    }

    public void handleMultiply(ActionEvent ae) {
        /*
        Il metodo handleMultiply è responsabile della visione a display dell'operatore binario *
         */
        String text = lblInputDisplay.getText();
        if (StackCalculator.stackCommand(text)) {
            lblInputDisplay.setText("*");
            lblError.setText("Press enter to confirm");
        } else {

            lblInputDisplay.setText("");
            lblInputDisplay.setText(text + "*");
            lblError.setText("Press enter to confirm");
        }
    }

    public void handleDivide(ActionEvent ae) {
        /*
        Il metodo handleDivide è responsabile della visione a display dell'operatore binario /
         */
        String text = lblInputDisplay.getText();
        if (StackCalculator.stackCommand(text)) {
            lblInputDisplay.setText("/");
            lblError.setText("Press enter to confirm");
        } else {

            lblInputDisplay.setText("");
            lblInputDisplay.setText(text + "/");
            lblError.setText("Press enter to confirm");
        }
    }

    public void handleNegate(ActionEvent ae) {
        /*
        Il metodo handleNegate è responsabile della visione a display dell'operatore unario +-
         */
        String text = lblInputDisplay.getText();
        if (StackCalculator.stackCommand(text)) {
            lblInputDisplay.setText("+-");
            lblError.setText("Press enter to confirm");
        } else {

            lblInputDisplay.setText("");
            lblInputDisplay.setText(text + "+-");
            lblError.setText("Press enter to confirm");
        }
    }

    public void handleSqrt(ActionEvent ae) {
        /*
        Il metodo handleSqrt è responsabile della visione a display dell'operatore unario √
         */
        String text = lblInputDisplay.getText();
        if (StackCalculator.stackCommand(text)) {
            lblInputDisplay.setText("√");
            lblError.setText("Press enter to confirm");
        } else {

            lblInputDisplay.setText("");
            lblInputDisplay.setText(text + "√");
            lblError.setText("Press enter to confirm");
        }
    }

    public void keypadNum(String s) {
        /*
        Il metodo keypadNum è responsabile della visione a display di qualsiasi numero possibile.
         */
        String currentText = lblInputDisplay.getText();
        if (StackCalculator.stackCommand(currentText)) {
            if (currentText.isEmpty()) { // se il currentText è "" aggiungi il  numero
                lblInputDisplay.setText(s);
                lblError.setText("Press enter to confirm");
            } else { //altrimenti aggiungi a ciò che è gia presente, il nuoov numero
                lblInputDisplay.setText(s);
                lblError.setText("Press enter to confirm");
            }
        } else {
            if (currentText.isEmpty()) { // se il currentText è "" aggiungi il  numero
                lblInputDisplay.setText(s);
                lblError.setText("Press enter to confirm");
            } else { //altrimenti aggiungi a ciò che è gia presente, il nuoov numero
                lblInputDisplay.setText(currentText + s);
                lblError.setText("Press enter to confirm");
            }
        }
    }

    public void handleZero(ActionEvent ae) {
        /*
        Il metodo handleZero è responsabile della visione a display del numero 0.
         */
        keypadNum("0");
    }

    public void handleOne(ActionEvent ae) {
        /*
        Il metodo handleOne è responsabile della visione a display del numero 1.
         */
        keypadNum("1");
    }

    public void handleTwo(ActionEvent ae) {
        /*
        Il metodo handleTwo è responsabile della visione a display del numero 2.
         */
        keypadNum("2");
    }

    public void handleThree(ActionEvent ae) {
        /*
        Il metodo handleThree è responsabile della visione a display del numero 3.
         */
        keypadNum("3");
    }

    public void handleFour(ActionEvent ae) {
        /*
        Il metodo handleFour è responsabile della visione a display del numero 4.
         */
        keypadNum("4");
    }

    public void handleFive(ActionEvent ae) {
        /*
        Il metodo handleFive è responsabile della visione a display del numero 5.
         */
        keypadNum("5");
    }

    public void handleSix(ActionEvent ae) {
        /*
        Il metodo handleSix è responsabile della visione a display del numero 6.
         */
        keypadNum("6");
    }

    public void handleSeven(ActionEvent ae) {
        /*
        Il metodo handleSeven è responsabile della visione a display del numero 7.
         */
        keypadNum("7");
    }

    public void handleEight(ActionEvent ae) {
        /*
        Il metodo handleEight è responsabile della visione a display del numero 8.
         */
        keypadNum("8");
    }

    public void handleNine(ActionEvent ae) {
        /*
        Il metodo handleNine è responsabile della visione a display del numero 9.
         */
        keypadNum("9");
    }

    public void handleDel(ActionEvent ae) {
        /*
        Il metodo handleDel è responsabile della cancellazione a display dell'ultima cifra inserita 
        dall'utente, eccezion fatta per i comandi dello Stack.
         */
        String s = lblInputDisplay.getText();
        if (!StackCalculator.stackCommand(s)) {
            /*
            Se s è un comando per lo stack questo if evita di creare situazioni del tipo inserisco Dup
            Uso del e ottengo Du
             */
            if (s.length() > 0) { //se non è un comando utilizziamo il metodo substring della classe String 
                s = s.substring(0, s.length() - 1);
            }
            lblInputDisplay.setText(s);
            if(s.equals("")){
            lblError.setText("Make a move: insert operand, operator or command");

            }
            lblError.setText("Confirm or Make a Move");
        } else {
            lblInputDisplay.setText("");
            lblError.setText("Make a move: insert operand, operator or command");
        }
    }

    public void handleC(ActionEvent ae) {
        /*
        Il metodo handleC è responsabile della cancellazione totale di ciò che viene mostrato a display 
         */
        lblInputDisplay.setText("");
        lblError.setText("");
        lblError.setText("Make a move: insert operand, operator or command");
    }

    public void handleOff(ActionEvent ae) {
        /*
        Il metodo handleOff è responsabile dello spegnimento della calcolatrice.
         */
        Platform.exit();
    }

    public void handleLess() {
        /*
        Il metodo handleLess è responsabile della gestione del simbolo <
         */
        String text = lblInputDisplay.getText();
        if (StackCalculator.stackCommand(text)) {
            lblInputDisplay.setText("<");
            lblError.setText("Make a move: insert command");
        } else {

            lblInputDisplay.setText("");
            lblInputDisplay.setText(text + "<");
            lblError.setText("Make a move: insert command");
        }

    }

    public void handleMax() {
        /*
        Il metodo handleMax è responsabile della gestione del simbolo >
         */
        String text = lblInputDisplay.getText();
        if (StackCalculator.stackCommand(text)) {
            lblInputDisplay.setText(">");
            lblError.setText("Make a move: insert command");
        } else {

            lblInputDisplay.setText("");
            lblInputDisplay.setText(text + ">");
            lblError.setText("Make a move: insert command");
        }
    }

    public void handleAbc(ActionEvent ae) throws IOException {
        /*
        Il metodo handleAbc è responsabile della gestione della visione dell'interfaccia
         */
        Pane1.setVisible(false);
        Pane2.setVisible(true);

    }

    public void handleNumber(ActionEvent e) throws IOException {
        /*
        Il metodo handleNumber è responsabile della gestione della visione dell'interfaccia
         */
        Pane2.setVisible(false);
        Pane1.setVisible(true);
    }

    public void handleClear(ActionEvent ae) {
        /*
        Il metodo handleClear è responsabile della visione a display del comando Clear
         */
        lblInputDisplay.setText("Clear");
        lblError.setText("Press enter to confirm");
    }

    public void handleSwap(ActionEvent ae) {
        /*
        Il metodo handleSwap è responsabile della visione a display del comando Swap
         */
        lblInputDisplay.setText("Swap");
        lblError.setText("Press enter to confirm");
    }

    public void handleDup(ActionEvent ae) {
        /*
        Il metodo handleDup è responsabile della visione a display del comando Dup
         */
        lblInputDisplay.setText("Dup");
        lblError.setText("Press enter to confirm");
    }

    public void handleOver(ActionEvent ae) {
        /*
        Il metodo handleOver è responsabile della visione a display del comando Over
         */
        lblInputDisplay.setText("Over");
        lblError.setText("Press enter to confirm");
    }

    public void handleDrop(ActionEvent ae) {
        /*
        Il metodo handleDrop è responsabile della visione a display del comando Drop
         */
        lblInputDisplay.setText("Drop");
        lblError.setText("Press enter to confirm");
    }

    @FXML
    public void keyPress(KeyEvent e) {
        /*
        Il metodo keyPress è responsabile della gestione di input da tastiera, trattando solo operazioni base
         */
        if (e.getCode() == KeyCode.ENTER) {
            btnEnter.fire();
        } else if (e.getCode() == KeyCode.EQUALS || (e.isShiftDown() && e.getCode() == KeyCode.DIGIT0)) {
            btnSolve.fire();
        } else if (e.getCode() == KeyCode.MULTIPLY || e.getText().equals("*")) {
            btnMultiply.fire();
        } else if (e.getCode() == KeyCode.ADD || e.getText().equals("+")) {
            btnAdd.fire();
        } else if (e.getCode() == KeyCode.SUBTRACT || e.getText().equals("-")) {
            btnSubtract.fire();
        } else if (e.getCode() == KeyCode.DIVIDE || e.getText().equals("/")) {
            btnDivide.fire();
        } else if (e.getCode() == KeyCode.PERIOD || e.getCode() == KeyCode.DECIMAL) {
            btnDot.fire();
        } else if (e.getCode() == KeyCode.NUMPAD0 || (!e.isShiftDown() && e.getCode() == KeyCode.DIGIT0)) {
            keypadNum("0");
        } else if (e.getCode() == KeyCode.NUMPAD1 || e.getCode() == KeyCode.DIGIT1) {
            keypadNum("1");
        } else if (e.getCode() == KeyCode.NUMPAD2 || e.getCode() == KeyCode.DIGIT2) {
            keypadNum("2");
        } else if (e.getCode() == KeyCode.NUMPAD3 || e.getCode() == KeyCode.DIGIT3) {
            keypadNum("3");
        } else if (e.getCode() == KeyCode.NUMPAD4 || e.getCode() == KeyCode.DIGIT4) {
            keypadNum("4");
        } else if (e.getCode() == KeyCode.NUMPAD5 || e.getCode() == KeyCode.DIGIT5) {
            keypadNum("5");
        } else if (e.getCode() == KeyCode.NUMPAD6 || e.getCode() == KeyCode.DIGIT6) {
            keypadNum("6");
        } else if (e.getCode() == KeyCode.NUMPAD7 || e.getCode() == KeyCode.DIGIT7) {
            keypadNum("7");
        } else if (e.getCode() == KeyCode.NUMPAD8 || e.getCode() == KeyCode.DIGIT8) {
            keypadNum("8");
        } else if (e.getCode() == KeyCode.NUMPAD9 || e.getCode() == KeyCode.DIGIT9) {
            keypadNum("9");
        } else if (e.getCode() == KeyCode.BACK_SPACE) {
            btnDel.fire();
        } else if (e.getCode() == KeyCode.C) {
            btnC.fire();
        } else if (e.getCode() == KeyCode.J) {
            btnJ.fire();
        } else if (e.getCode() == KeyCode.X) {
            btnX.fire();
        } else if (!e.isShiftDown() && e.getText().equals(">")) { //KeyCode.PERIOD && e.isShiftDown()) {
            // Simbolo "Maggiore" (>)
            //btnMax.fire();

        } else if (e.getCode() == KeyCode.COMMA && e.isShiftDown()) {
            // Simbolo "Minore" (<)
            btnLess.fire();

        }

    }
}
