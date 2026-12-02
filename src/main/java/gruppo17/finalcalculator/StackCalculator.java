/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gruppo17.finalcalculator;

import java.awt.event.ActionListener;
import java.util.Stack;
import java.util.Timer;
import javafx.event.ActionEvent;

/**
 *
 * @author Asus
 */
public class StackCalculator {

    private final Stack<String> stack = new Stack<>();
    private final ComplexNumber number;
    private final CalculatorController calculator;

    public StackCalculator(ComplexNumber number, CalculatorController calculator) {
        this.number = number;
        this.calculator = calculator;
    }

    public String peek() {
        /*
        Il metodo peek è responsabile della sola visione del top element dello stack
         */
        return stack.peek();
    }

    public int size() {
        /*
        Il metodo size ritorna il numero di elementi presenti nello stack
         */
        return stack.size();
    }

    public void clear() {
        /*
        Il metodo clear è responsabile dell'eliminazione degli elementi dello stack
         */
        stack.clear();
    }

    public String pop() {
        /*
        Il metodo pop è responsabile del prelievo del top element dello stack
         */
        return stack.pop();
    }

    public void push(String item) {
        /*
        Il metodo push è responsabile dell'inserimento in cima allo stack di item
         */
        stack.push(item);
    }

    public static boolean operand(String obj) {
        /*
        Il metodo statico operand è responsabile della verifica della corrispondenza tra una stringa passata
        tramite parametro e un operando.
         */
        // Verifica se obj è un numero intero
        if (obj.matches("[+-]?\\d+")) {
        return true; // Numero intero
    }

    if (obj.matches("[+-]?\\d+(\\.\\d+)?")) {
        return true; // Numero decimale
    }

    if (obj.equals("j")) {
        return false; // Solo "j"
    }

    // Verifica se la stringa corrisponde al formato con al massimo un operatore (+ o -) vicino alla parte immaginaria
   if (obj.matches("[+-]?\\d*(\\.\\d+)?[\\+\\-]?\\d*(\\.\\d+)?[\\+\\-]?j") && !obj.matches(".*[\\+\\-]{2,}.*")) {
        return true;
    }

    return false;

    }

    public static boolean operator(String obj) {
        /*
        Il metodo statico operator è responsabile della verifica della corrispondenza tra una stringa passata
        tramite parametro e un operatore.
         */
        return obj.equals("+") || obj.equals("-") || obj.equals("+-") || obj.equals("*") || obj.equals("/") || obj.equals("√") || obj.equals(">") || obj.equals("<");
    }

    public static boolean binaryOperator(String obj) {
        /*
        Il metodo statico binaryOperator è responsabile della verifica della corrispondenza
        tra una stringa passata tramite parametro e un operatore binario.
         */
        return obj.equals("+") || obj.equals("-") || obj.equals("*") || obj.equals("/");
    }

    public static boolean unaryOperator(String obj) {
        /*
        Il metodo statico unaryOperato è responsabile della verifica della corrispondenza
        tra una stringa passata tramite parametro e un operatore unario.
         */
        return obj.equals("+-") || obj.equals("√");
    }

    public static boolean stackCommand(String obj) {
        /*
        Il metodo statico stackCommand è responsabile della verifica della corrispondenza 
        tra una stringa passata tramite parametro e un comando per lo stack.
         */
        return obj.equals("Clear") || obj.equals("Dup") || obj.equals("Over") || obj.equals("Drop") || obj.equals("Swap");
    }

    public static boolean variableCommand(String obj) {
        /*
        Il metodo statico variableCommand è responsabile della verifica della corrispondenza
        tra una stringa passata tramite parametro e un'operazione per le variabili
         */
        return obj.matches("[<+>-][a-z]");
    }

    public boolean isEmpty() {
        /*
        Il metodo isEmpty è responsabile del controllo della presenza o dell'assenza
        di elementi nello stack, restituisce un tipo boolean
         */
        return stack.isEmpty();
    }

    public void dup() {
        /*
        Il metodo dup come definito nel documento dei requisiti, dopo il controllo della presenza di
        almeno un elemento nello stack, procede alla duplicazione del top element dello stack
         */
        try {
            if (isEmpty()) {
                throw new EmptyStackException("Stack is empty:", " Enter at least a number");
            }
            String top = pop();

            if (operator(top)) {

                push(top);
                throw new NotValidFormatException("Not valid format", " Please try again");
            }
            push(top);
            push(top);
        } catch (EmptyStackException | NotValidFormatException e) {
            System.err.println(e.getHeaderText() + e.getContentText());
            e.printStackTrace();
            calculator.lblError.setText(e.getHeaderText() + e.getContentText());
        }

    }

    public String drop() {
        /*
        Il metodo drop come definito nel documento dei requisiti, dopo il controllo della presenza di
        almeno un elemento nello stack, procede all'eliminazione del top element dello stack
         */
        try {
            if (isEmpty()) {
                throw new EmptyStackException("Stack is empty:", " Enter at least a number.");
            }

        } catch (EmptyStackException e) {
            System.err.println(e.getHeaderText() + e.getContentText());
            e.printStackTrace();
            calculator.lblError.setText(e.getHeaderText() + e.getContentText());
        }
        return pop();
    }

    public void swap() {
        /*
        Il metodo swap come definito nel documento dei requisiti, dopo il controllo della presenza di
        almeno due elementi nello stack, procede allo swap dell'ultimo e penultimo elemento presente
        nello stack
         */
        try {
            if (size() < 2) {
                throw new NotEnoughNumbersException("Not Enough Numbers: ", " Enter at least two numbers.");
            }
            String top = pop();

            if (operator(top)) {

                push(top);
                throw new NotValidFormatException("Not valid format", " Please try again");
            }

            String tmp = pop();
            push(top);
            push(tmp);

        } catch (NotEnoughNumbersException | NotValidFormatException e) {
            System.err.println(e.getHeaderText() + e.getContentText());
            e.printStackTrace();
            calculator.lblError.setText(e.getHeaderText() + e.getContentText());
        }

    }

    public void over() {
        /*
        Il metodo over come definito nel documento dei requisiti, dopo il controllo della presenza di
        almeno due elementi nello stack, procede all'aggiunta di una copia del penulitmo elemento, 
        diventando così top element dello stack
         */

        try {
            if (size() < 2) {
                throw new NotEnoughNumbersException("Not Enough Numbers: ", " Please enter at least two numbers.");
            }
            String top = pop();
            String tmp = pop();
            if (operator(tmp)) {
                push(tmp);
                push(top);
                throw new NotValidFormatException("Not valid format", " Please try again");
            }

            push(tmp);
            push(top);
            push(tmp);

        } catch (NotEnoughNumbersException | NotValidFormatException e) {
            System.err.println(e.getHeaderText() + e.getContentText());
            e.printStackTrace();
            calculator.lblError.setText(e.getHeaderText() + e.getContentText());
        }

    }

    public void solve() {
        /*
        Il metodo solve è responsabile della risoluzione di qualasisi tipo di operazione possibile,
        opportunamente implementata.
         */
        try {
            if (isEmpty()) {
                throw new EmptyStackException("Stack is empty:", " Not Valid Operation, try again!");
            }
        } catch (EmptyStackException e) {
            System.err.println(e.getHeaderText() + e.getContentText());
            e.printStackTrace();
            calculator.lblError.setText(e.getHeaderText() + e.getContentText());
        }

        String oper = peek();
        try {
            if (!StackCalculator.operator(oper)) {
                throw new NotValidFormatException("Not Valid Operation: ", "Try again");
            } else {
                if (StackCalculator.binaryOperator(oper)) {
                    // Estrai i primi tre elementi dallo stack
                    String op = stack.pop();
                    String operand1 = stack.pop();
                    String operand2 = stack.pop();
                    ComplexNumber num1;
                    ComplexNumber num2;
                    ComplexNumber result;
                    // Verifica che il primo elemento sia un operatore e gli altri due siano numeri
                    if (op.matches("^[+\\-*/]$") && operand(operand1) && operand(operand2)) {
                        // Esegui l'operazione tra i due numeri in base all'operatore
                        switch (op) { //si richiamano i metodi della classe ComplexNumber
                            case "+":
                                num1 = ComplexNumber.parse(operand1);
                                num2 = ComplexNumber.parse(operand2);
                                result = num2.sum(num1);
                                stack.push(result.toString());

                                break;
                            case "-":
                                num1 = ComplexNumber.parse(operand1);
                                num2 = ComplexNumber.parse(operand2);
                                result = num2.sub(num1);
                                stack.push(result.toString());

                                break;
                            case "*":
                                num1 = ComplexNumber.parse(operand1);
                                num2 = ComplexNumber.parse(operand2);
                                result = num2.multiplication(num1);
                                stack.push(result.toString());

                                break;
                            case "/":
                                // Gestisci la divisione per zero
                                if (operand1.equals("0") || operand1.equals("0.0")) {
                                    stack.push(operand2); // rimette nello stack
                                    stack.push(operand1);
                                    throw new CalcolatriceException("Not valid operation: ", "try again");
                                } else {
                                    num1 = ComplexNumber.parse(operand1);
                                    num2 = ComplexNumber.parse(operand2);
                                    result = num2.division(num1);
                                    stack.push(result.toString());
                                    break;
                                }
                        }

                    }

                } else {
                    String op = stack.pop();
                    String a = stack.pop();
                    if (unaryOperator(op)) {
                        switch (op) {

                            case "+-":
                                if (a.startsWith("-")) {
                                    // Se il numero è già negativo, rimuovi il segno "-"
                                    ComplexNumber num = ComplexNumber.parse(a.substring(1));
                                    ComplexNumber sqrtResult = num.signOpposite(num);
                                    stack.push(String.valueOf(sqrtResult));
                                } else {
                                    // Se il numero è positivo, aggiungi il segno "-"
                                    ComplexNumber num = ComplexNumber.parse(a);
                                    ComplexNumber sqrtResult = num.signOpposite(num);
                                    stack.push(String.valueOf(sqrtResult));

                                }

                                break;
                            case "√":
                                ComplexNumber num = ComplexNumber.parse(a);
                                ComplexNumber sqrtResult = num.squareRoot(num);
                                stack.push(String.valueOf(sqrtResult));
                                break;
                        }

                    }

                }

            }
        } catch (CalcolatriceException e) {
            System.err.println(e.getHeaderText() + e.getContentText());
            e.printStackTrace();
            calculator.lblError.setText(e.getHeaderText() + e.getContentText());
        }
    }

    public String get(int i) {
        /*
        Il metodo get ritorna l'elemento presente nello stack alla posizione indicata
         */
        return stack.get(i);
    }

}
