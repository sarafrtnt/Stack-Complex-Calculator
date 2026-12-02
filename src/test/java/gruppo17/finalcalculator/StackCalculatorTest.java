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
public class StackCalculatorTest {
    
    public StackCalculatorTest() {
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
     * Test of peek method, of class StackCalculator.
     */
  /* @Test
    public void testPeek() {
        System.out.println("testPeek");

        // Creare uno stack
        StackCalculator instance = new StackCalculator();

        // Aggiungere un elemento allo stack
        instance.push("5");

        // Ottenere l'elemento in cima allo stack
        String expResult = "5";
        String result = instance.peek();

        // Verificare se l'elemento ottenuto è uguale all'elemento atteso
        assertEquals(expResult, result);
    }
*/
    /**
     * Test of size method, of class StackCalculator.
     */
    /* @Test
    public void testSize() {
        System.out.println("testSize");

        // Creare uno stack vuoto
        StackCalculator instance = new StackCalculator();

        // Ottenere la dimensione dello stack (che dovrebbe essere 0)
        int expResult = 0;
        int result = instance.size();

        // Verificare se la dimensione ottenuta è uguale alla dimensione attesa
        assertEquals(expResult, result);
    }
*/
    
    
    /**
     * Test of pop method, of class StackCalculator.
     */
    
   /* @Test
    public void testPop() {
        System.out.println("testPop");

        // Creare uno stack con alcuni elementi
        StackCalculator instance = new StackCalculator();
        instance.push("5");
        instance.push("10");

        // Chiamare il metodo pop per ottenere l'elemento in cima allo stack
        String expResult = "10";
        String result = instance.pop();

        // Verificare se l'elemento ottenuto è uguale all'elemento atteso
        assertEquals(expResult, result);

        // Verificare che la dimensione dello stack sia ridotta di uno
        assertEquals(1, instance.size());
    }
*/
    /**
     * Test of push method, of class StackCalculator.
     */
 /*   @Test
    public void testPush() {
        System.out.println("testPush");

        // Creare uno stack vuoto
        StackCalculator instance = new StackCalculator();

        // Aggiungere un elemento allo stack utilizzando il metodo push
        String item = "5";
        instance.push(item);

        // Verificare che la dimensione dello stack sia aumentata di uno
        assertEquals(1, instance.size());

        // Verificare che l'elemento in cima allo stack sia uguale all'elemento aggiunto
        assertEquals(item, instance.peek());
    }
   */ 

    /**
     *  UT-2.1.1 Test of operand method, of class StackCalculator.
     */
    @Test
    public void testOperand() {
        System.out.println("testOperand");

        // Verificare se la stringa "5" è un operando valido
        String obj = "5";
        boolean expResult = true;
        boolean result = StackCalculator.operand(obj);

        // Verificare che il risultato sia uguale all'aspettativa
        assertEquals(expResult, result);
        
    }
     /**
     *  UT-2.1.2 Test of operand method #2, of class StackCalculator.
     */
    @Test
    public void testOperand2() {
        System.out.println("testOperand #2");

        // Verificare se la stringa "3+4j" è un operando valido (numero complesso)
        String complexNumberStr = "+3+4j";
        boolean expResult = true;
        boolean result = StackCalculator.operand(complexNumberStr);

        // Verificare che il risultato sia uguale all'aspettativa
        assertEquals(expResult, result);
        
    }


    /**
     * UT-2.2.1 Test of operator method, of class StackCalculator.
     */
   @Test
    public void testOperator() {
        System.out.println("testOperator");

        // Test dell'operatore di addizione "+"
        String additionOperator = "+";
        assertTrue(StackCalculator.operator(additionOperator));

        // Test dell'operatore di sottrazione "-"
        String subtractionOperator = "-";
        assertTrue(StackCalculator.operator(subtractionOperator));

        // Test dell'operatore di moltiplicazione "*"
        String multiplicationOperator = "*";
        assertTrue(StackCalculator.operator(multiplicationOperator));

        // Test dell'operatore di divisione "/"
        String divisionOperator = "/";
        assertTrue(StackCalculator.operator(divisionOperator));

        // Test dell'operatore di confronto "<"
        String lessThanOperator = "<";
        assertTrue(StackCalculator.operator(lessThanOperator));

        // Test dell'operatore di confronto ">"
        String greaterThanOperator = ">";
        assertTrue(StackCalculator.operator(greaterThanOperator));

        // Test dell'operatore di radice quadrata "√"
        String squareRootOperator = "√";
        assertTrue(StackCalculator.operator(squareRootOperator));

        // Test dell'operatore di cambio di segno "±"
        String signChangeOperator = "+-";
        assertTrue(StackCalculator.operator(signChangeOperator));

        // Test dell'operatore non valido
        String invalidOperator = "@";
        assertFalse(StackCalculator.operator(invalidOperator));
    }

    /**
     * UT-2.3.1 Test of binaryOperator method, of class StackCalculator.
     */
   @Test
    public void testBinaryOperator() {
        System.out.println("testBinaryOperator");

        // Test dell'operatore di addizione "+"
        String additionOperator = "+";
        assertTrue(StackCalculator.binaryOperator(additionOperator));

        // Test dell'operatore di sottrazione "-"
        String subtractionOperator = "-";
        assertTrue(StackCalculator.binaryOperator(subtractionOperator));

        // Test dell'operatore di moltiplicazione "*"
        String multiplicationOperator = "*";
        assertTrue(StackCalculator.binaryOperator(multiplicationOperator));

        // Test dell'operatore di divisione "/"
        String divisionOperator = "/";
        assertTrue(StackCalculator.binaryOperator(divisionOperator));

        // Test dell'operatore non valido
        String invalidOperator = "@";
        assertFalse(StackCalculator.binaryOperator(invalidOperator));
    }

    /**
     * UT-2.4.1 Test of unaryOperator method, of class StackCalculator.
     */
     @Test
    public void testUnaryOperator() {
        System.out.println("testUnaryOperator");

        // Test dell'operatore di positività "+"
        String signOperator = "+-";
        assertTrue(StackCalculator.unaryOperator(signOperator));
        
        // Test dell'operatore radice quadrata "√"
        String squareRootOperator = "√";
        assertTrue(StackCalculator.unaryOperator(squareRootOperator));

        // Test dell'operatore non valido
        String invalidOperator = "*";
        assertFalse(StackCalculator.unaryOperator(invalidOperator));
    }

    /**
     * UT-2.5.1 Test of stackCommand method, of class StackCalculator.
     */
     @Test
    public void testStackCommand() {
        System.out.println("testStackCommand");

        // Test del comando Clear
        String clearCommand = "Clear";
        assertTrue(StackCalculator.stackCommand(clearCommand));

        // Test del comando Drop
        String dropCommand = "Drop";
        assertTrue(StackCalculator.stackCommand(dropCommand));

        // Test del comando Dup
        String dupCommand = "Dup";
        assertTrue(StackCalculator.stackCommand(dupCommand));

        // Test del comando Swap
        String swapCommand = "Swap";
        assertTrue(StackCalculator.stackCommand(swapCommand));

        // Test del comando Over
        String overCommand = "Over";
        assertTrue(StackCalculator.stackCommand(overCommand));

        // Test del comando non valido
        String invalidCommand = "Invalid";
        assertFalse(StackCalculator.stackCommand(invalidCommand));
    }

    /**
     * UT-2.6.1 Test of variabileCommand method, of class StackCalculator.
     */
  @Test
    public void testVariabileCommand() {
        System.out.println("testVariabileCommand");

        // Test comandi validi
        String validCommand1 = "<a";
        assertTrue(StackCalculator.variableCommand(validCommand1));

        String validCommand2 = ">a";
        assertTrue(StackCalculator.variableCommand(validCommand2));

        String validCommand3 = "+a";
        assertTrue(StackCalculator.variableCommand(validCommand3));

        String validCommand4 = "-a";
        assertTrue(StackCalculator.variableCommand(validCommand4));

        // Test comando non valido
        String invalidCommand2 = "123";
        assertFalse(StackCalculator.variableCommand(invalidCommand2));
    }

    /**
     * Test of isEmpty method, of class StackCalculator.
     */
 /* @Test
    public void testIsEmpty() {
        System.out.println("testIsEmpty");

        // Creare un'istanza di StackCalculator vuota
        StackCalculator emptyStack = new StackCalculator();
        assertTrue(emptyStack.isEmpty(), "Lo stack vuoto dovrebbe essere considerato vuoto");

        // Creare un'istanza di StackCalculator con elementi
        StackCalculator nonEmptyStack = new StackCalculator();
        nonEmptyStack.push("3.14");
        assertFalse(nonEmptyStack.isEmpty(), "Lo stack con elementi non dovrebbe essere considerato vuoto");
    }
    */
    /**
     * UT-2.7.1 Test of dup method, of class StackCalculator.
     */
    @Test
    public void testDup() {
        System.out.println("testDup");

        // Creare un'istanza di StackCalculator
        StackCalculator stack = new StackCalculator(null, null);

        // Aggiungere un elemento allo stack
        stack.push("3.14");

        // Duplicare l'elemento nello stack
        stack.dup();

        // Verificare se l'elemento è duplicato correttamente
        assertEquals("3.14", stack.pop(), "L'elemento duplicato deve essere uguale all'elemento originale");
        assertEquals("3.14", stack.pop(), "L'elemento duplicato deve essere uguale all'elemento originale");
    }
    
    /**
     * UT-2.8.1 Test of drop method, of class StackCalculator.
     */
    @Test
    public void testDrop() {
        System.out.println("testDrop");

        // Creare un'istanza di StackCalculator
        StackCalculator stack = new StackCalculator(null, null);

        // Aggiungere alcuni elementi allo stack
        stack.push("3.14");
        stack.push("2.0");

        // Eseguire il metodo drop
        stack.drop();

        // Verificare se l'elemento è stato rimosso correttamente
        assertEquals("3.14", stack.pop(), "Lo stack deve contenere solo l'elemento rimanente");
    }

    /**
     * UT-2.9.1 Test of swap method, of class StackCalculator.
     */
    @Test
    public void testSwap() {
        System.out.println("testSwap");

        // Creare un'istanza di StackCalculator
        StackCalculator stack = new StackCalculator(null, null);

        // Aggiungere alcuni elementi allo stack
        stack.push("3.14");
        stack.push("2.0");

        // Eseguire il metodo swap
        stack.swap();

        // Verificare se gli elementi sono stati scambiati correttamente
        assertEquals("3.14", stack.pop(), "Il primo elemento nello stack deve essere 3.14");
        assertEquals("2.0", stack.pop(), "Il secondo elemento nello stack deve essere 2.0");
    }

    /**
     * UT-2.10.1 Test of over method, of class StackCalculator.
     */
    @Test
    public void testOver() {
        System.out.println("testOver");

        // Creare un'istanza di StackCalculator
        StackCalculator stack = new StackCalculator(null, null);

        // Aggiungere alcuni elementi allo stack
        stack.push("5.0");
        stack.push("2.5");

        // Eseguire il metodo over
        stack.over();

        // Verificare se il metodo ha duplicato correttamente il secondo elemento
        assertEquals("5.0", stack.pop(), "Il primo elemento nello stack deve essere 5.0");
        assertEquals("2.5", stack.pop(), "Il secondo elemento nello stack deve essere 2.5");
        assertEquals("5.0", stack.pop(), "Il terzo elemento nello stack deve essere 5.0");
    }
    /**
     * UT-2.11.1 Test of clear method, of class StackCalculator.
     */
    @Test
    public void testClear() {
        System.out.println("testClear");

        // Creare uno stack con alcuni elementi
        StackCalculator instance = new StackCalculator(null, null);
        instance.push("5");
        instance.push("10");

        // Chiamare il metodo clear per svuotare lo stack
        instance.clear();

        // Verificare che la dimensione dello stack sia 0 dopo la chiamata a clear
        assertEquals(0, instance.size());
    }

    /**
     * UT-2.12.1 Test of solve method, of class StackCalculator.
     */
     @Test
    public void testSolve() {
        System.out.println("testSolve");

        // Test per l'operatore binario con numeri reali
        StackCalculator binaryRealStack = new StackCalculator(null, null);
        binaryRealStack.push("5.0");
        binaryRealStack.push("2.0");
        binaryRealStack.push("+");
        binaryRealStack.solve();
        assertEquals("7.0", binaryRealStack.pop(), "Il risultato dell'operazione binaria con numeri reali deve essere 7.0");

      
    }
     /**
     * UT-2.12.2 Test of solve method #2, of class StackCalculator.
     */
     @Test
    public void testSolve2() {
        System.out.println("testSolve #2");

        // Test per l'operatore binario con numeri complessi
        StackCalculator binaryComplexStack = new StackCalculator(null, null);
        binaryComplexStack.push("2.0+3.0j");
        binaryComplexStack.push("1.0-2.0j");
        binaryComplexStack.push("*");
        binaryComplexStack.solve();
        assertEquals("8.0-1.0j", binaryComplexStack.pop(), "Il risultato dell'operazione binaria con numeri complessi deve essere 8.0+1.0j");

      
    }
      /**
     * UT-2.12.3 Test of solve method #3, of class StackCalculator.
     */
     @Test
    public void testSolve3() {
        System.out.println("testSolve #3");

        // Test per l'operatore unario con numero reale
        StackCalculator unaryRealStack = new StackCalculator(null, null);
        unaryRealStack.push("4.0");
        unaryRealStack.push("√");
        unaryRealStack.solve();
        assertEquals("2.0", unaryRealStack.pop(), "Il risultato dell'operazione unaria con numero reale deve essere 2.0");

       
    }
     /**
     * UT-2.12.4 Test of solve method #4, of class StackCalculator.
     */
     @Test
    public void testSolve4() {
        System.out.println("testSolve #4");

        // Test per l'operatore unario con numero complesso
        StackCalculator unaryComplexStack = new StackCalculator(null, null);
        unaryComplexStack.push("4.0+3.0j");
        unaryComplexStack.push("√");
        unaryComplexStack.solve();
        assertEquals("2.121+0.707j", unaryComplexStack.pop(), "Il risultato dell'operazione unaria con numero complesso deve essere 2.0+1.0j");

      
    }
    /**
     * UT-2.12.5 Test of solve method #5, of class StackCalculator.
     */
     @Test
    public void testSolve5() {
        System.out.println("testSolve #5");

        // Test per l'operatore di cambio segno con numero reale
        StackCalculator signOppositeRealStack = new StackCalculator(null, null);
        signOppositeRealStack.push("3.5");
        signOppositeRealStack.push("+-");
        signOppositeRealStack.solve();
        assertEquals("-3.5", signOppositeRealStack.pop(), "Il risultato dell'operazione di cambio segno con numero reale deve essere -3.5");

       
    }
     /**
     * UT-2.12.6 Test of solve method #6, of class StackCalculator.
     */
     @Test
    public void testSolve6() {
        System.out.println("testSolve #6");

        // Test per l'operatore di cambio segno con numero complesso
        StackCalculator signOppositeComplexStack = new StackCalculator(null, null);
        signOppositeComplexStack.push("3.0-2.0j");
        signOppositeComplexStack.push("+-");
        signOppositeComplexStack.solve();
        assertEquals("-3.0+2.0j", signOppositeComplexStack.pop(), "Il risultato dell'operazione di cambio segno con numero complesso deve essere -3.0+2.0j");
    }

    /**
     * Test of get method, of class StackCalculator.
     */
   /* @Test
    public void testGet() {
        System.out.println("testGet");

        // Creare uno stack con alcuni elementi
        StackCalculator stack = new StackCalculator();
        stack.push("3.0");
        stack.push("5.0");
        stack.push("2.0");

        // Testare il metodo get per ottenere un elemento specifico
        assertEquals("5.0", stack.get(1), "Il valore ottenuto con get(1) deve essere 5.0");
    }
    */
}