/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gruppo17.finalcalculator;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Asus
 */
public class VarToValueTest {
    
    public VarToValueTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * UT-3.1.1 Test of loadVariable method, of class VarToValue.
     */
    @Test
    public void testLoadVariable() {
        System.out.println("testLoadVariable");

        // Creare uno stack e un'istanza di VarToValue
        StackCalculator stack = new StackCalculator(null, null);
        VarToValue varToValue = new VarToValue(stack);

        // Inserire un valore nello stack
        stack.push("3.0");

        // Caricare la variabile 'a' con il valore dallo stack
        varToValue.loadVariable('a', stack);

        // Verificare che il valore di 'a' sia corretto
        assertEquals("3.0", varToValue.getVariable('a'), "Il valore di 'a' deve essere 3.0");

    }
    
    /**
     * UT-3.1.2 Test of loadVariable method #2, of class VarToValue.
     */
    @Test
    public void testLoadVariable2() {
        System.out.println("testLoadVariable #2");

        // Creare uno stack e un'istanza di VarToValue
        StackCalculator stack = new StackCalculator(null, null);
        VarToValue varToValue = new VarToValue(stack);

        // Inserire un valore nello stack
        stack.push("3.0-4j");

        // Caricare la variabile 'a' con il valore dallo stack
        varToValue.loadVariable('a', stack);

        // Verificare che il valore di 'a' sia corretto
        assertEquals("3.0-4j", varToValue.getVariable('a'), "Il valore di 'a' deve essere 3.0-4j");

    }
    /**
     * UT-3.2.1 Test of getVariable method, of class VarToValue.
     */
   @Test
    public void testGetVariable() {
        System.out.println("testGetVariable");

        // Creare un'istanza di StackCalculator
        StackCalculator stack = new StackCalculator(null, null);

        // Inserire un valore nello stack
        stack.push("5.0");

        // Creare un'istanza di VarToValue passando lo stack
        VarToValue varToValue = new VarToValue(stack);

        // Inserire un valore nella variabile 'a'
        varToValue.loadVariable('a', stack);

        // Verificare che il valore di 'a' sia corretto
        assertEquals("5.0", varToValue.getVariable('a'), "Il valore di 'a' deve essere 5.0");
    }

    /**
     * UT-3.3.1 Test of addValueVar method, of class VarToValue.
     */
    @Test
    public void testAddValueVar() {
        System.out.println("testAddValueVar");

        // Creare un'istanza di StackCalculator
        StackCalculator stack = new StackCalculator(null, null);

        // Inserire valori nello stack
        stack.push("5.0");
        stack.push("3.0+2.6j");

        // Creare un'istanza di VarToValue passando lo stack
        VarToValue varToValue = new VarToValue(stack);

        // Aggiungere il valore nello stack alla variabile 'a'
        varToValue.addValueVar('a', stack);

        // Verificare che il valore di 'a' sia corretto dopo l'aggiunta
        assertEquals("3.0+2.6j", varToValue.getVariable('a'), "Il valore di 'a' deve essere 3.0+2.6j");
    }

    /**
     * UT-3.4.1 Test of subtractValueVar method, of class VarToValue.
     */
   @Test
   public void testSubtractValueVar() {
    System.out.println("testSubtractValueVar");

    // Inizializza la variabile e lo stack necessari per il test
    StackCalculator stack = new StackCalculator(null, null);
     stack.push("3.0");
     
    // Crea un'istanza di VarToValue e chiama il metodo subtractValueVar
    VarToValue instance = new VarToValue(stack);
    instance.subtractValueVar('a', stack);

    // Verifica che il risultato sia corretto confrontandolo con il valore atteso
    assertEquals("-3.0", instance.getVariable('a'), "Il risultato della sottrazione del valore della variabile deve essere -3.0");
}
    /**
     * UT-3.5.1 Test of pushVar method, of class VarToValue.
     */
    @Test
    public void testPushVar() {
    System.out.println("testPushVar");

    // Inizializza la variabile e lo stack necessari per il test
    StackCalculator stack = new StackCalculator(null, null);

    // Crea un'istanza di VarToValue e chiama il metodo pushVar
    VarToValue instance = new VarToValue(stack);
    instance.pushVar('a', stack);

    // Verifica che la variabile sia stata correttamente inserita nello stack
     assertEquals("0.0", stack.pop(), "Il primo elemento nello stack dovrebbe essere 0 dopo l'inserimento della variabile");
}
    /**
     * UT-3.6.1 Test of Solve method, of class VarToValue.
     */
    @Test
    public void testSolve() {
        System.out.println("TestSolve");
        
         // Inizializza lo stack necessario per il test
        StackCalculator stack = new StackCalculator(null, null);

        // Crea un'istanza di VarToValue
        VarToValue instance = new VarToValue(stack);
        
        // Chiama Solve con l'azione "<"
        instance.Solve("<a");
        
        // Verifica che il valore della variabile sia stato caricato nello stack
         assertEquals("0.0", stack.pop(), "Il primo elemento nello stack dovrebbe essere 0 dopo l'inserimento della variabile");
         
    }
    /**
     * UT-3.6.2 Test of Solve method #2, of class VarToValue.
     */
    @Test
    public void testSolve2() {
        System.out.println("TestSolve #2");
        
         // Inizializza lo stack necessario per il test
        StackCalculator stack = new StackCalculator(null, null);

        // Crea un'istanza di VarToValue
        VarToValue instance = new VarToValue(stack);

         stack.push("5");
         // Chiama Solve con l'azione ">"
         instance.Solve(">a");
          // Verifica che il valore dello stack sia stato caricato nella variabile
         assertEquals("5", instance.getVariable('a'), "Il valore della variabile dopvrebbe essere 5");
         
    }
    /**
     * UT-3.6.3 Test of Solve method #3, of class VarToValue.
     */
    @Test
    public void testSolve3() {
        System.out.println("TestSolve #3");
        
         // Inizializza lo stack necessario per il test
        StackCalculator stack = new StackCalculator(null, null);

        // Crea un'istanza di VarToValue
        VarToValue instance = new VarToValue(stack);

         stack.push("24-8j");
         // Chiama Solve con l'azione "+" 
         instance.Solve("+a");
         assertEquals("24.0-8.0j", instance.getVariable('a'), "Il valore della variabile dovrebbe essere 24.0-8.0j");
         
    }
    /**
     * UT-3.6.4 Test of Solve method #4, of class VarToValue.
     */
    @Test
    public void testSolve4() {
        System.out.println("TestSolve #4");
         // Inizializza lo stack necessario per il test
        StackCalculator stack = new StackCalculator(null, null);

        // Crea un'istanza di VarToValue
        VarToValue instance = new VarToValue(stack);

         stack.push("8.9-9j");
         // Chiama Solve con l'azione "-" 
         instance.Solve("-a");
         assertEquals("-8.9+9.0j", instance.getVariable('a'), "Il valore della variabile dovrebbe essere -8.9+9j");
    }
}