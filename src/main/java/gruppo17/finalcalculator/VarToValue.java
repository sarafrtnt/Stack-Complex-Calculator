/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gruppo17.finalcalculator;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

/**
 *
 * @author Asus
 */
public class VarToValue {

    private final StackCalculator stack;
    private final Map<Character, String> variables;

    public VarToValue(StackCalculator stack) {
        this.stack = stack;
        variables = new HashMap<>();
        initVariables();
    }

    private void initVariables() {
        /*
        Il metodo initVariables è responsabile dell'inizializzazione di tutte le variabili possibili
        a 0.
        */
        String s = "0.0";
        for (char variable = 'a'; variable <= 'z'; variable++) {
            variables.put(variable, s);
        }
    }

    public void loadVariable(char variableName, StackCalculator stack) {
        /*
        Il metodo loadVariable è responsabile del caricamento di un valore all'interno di una variabile
        */

        variables.put(variableName, stack.peek());
    }

    public String getVariable(char variableName) {
        /*
        Il metodo getVariable è responsabile del ritorno della corrispondenza
        numerica a partire dal nome della variabile.
        */
        return variables.get(variableName);
    }

    public void addValueVar(char variableName, StackCalculator stack) {
         /*
         Il metodo addValueVar è responsabile dell'addizione tra il valore della variabile
         attuale con l'elemento in cima allo stack.
         */

        String adderStr = stack.peek();
        String currentStr = getVariable(variableName);
        ComplexNumber adder = ComplexNumber.parse(adderStr);
        ComplexNumber currentNumber = ComplexNumber.parse(currentStr);
        ComplexNumber result = currentNumber.sum(adder);
        String resultStr = result.toString();
        variables.put(variableName, resultStr);
    }

    public void subtractValueVar(char variableName, StackCalculator stack) {
         /*
         Il metodo subtractValueVar è responsabile della sottrazione tra il valore della variabile
         attuale con l'elemento in cima allo stack.
         */

        String subtracterStr = stack.peek();
        String currentStr = getVariable(variableName);
        ComplexNumber subtracter = ComplexNumber.parse(subtracterStr);
        ComplexNumber currentNumber = ComplexNumber.parse(currentStr);
        ComplexNumber result = currentNumber.sub(subtracter);
        String resultStr = result.toString();
        variables.put(variableName, resultStr);
    }

    public void pushVar(char variableName, StackCalculator stack) {
        /*
        Il metodo pushVar è responsabile della gestine dell'inserimento del valore corrispondente
        alla variabile specificata nello Stack secondo la politica LIFO
         */
        stack.push(variables.get(variableName));
    }

    public void Solve(String str) {
        /*
        Il metodo Solve, analogo del metodo presente nello Stack è responsabile della risoluzione
        dell'operazioni ammissibili sulle variabili.
        */
        char action = str.charAt(0);
        if (str.length() >= 2) {
            char variable = str.charAt(1);

            switch (action) {
                case '>':
                    loadVariable(variable, stack);
                    break;
                case '<':
                    pushVar(variable, stack);
                    break;
                case '+':
                    addValueVar(variable, stack);
                    break;
                case '-':
                    subtractValueVar(variable, stack);
                    break;
                default:
                    break;
            }
        }
    }
}
