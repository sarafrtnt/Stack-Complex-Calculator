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

public class ComplexNumberTest {
    
    public ComplexNumberTest() {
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
     * UT-1.1.1 Test of getRealPart method, of class ComplexNumber.
     */
    @Test
    public void testGetRealPart() {
        System.out.println("getRealPart");
        
        // Creare un oggetto ComplexNumber con la parte reale desiderata
        ComplexNumber instance = new ComplexNumber(-5.0, 2.0);
        
        // Valore atteso
        double expResult = -5.0;
        
        // Ottenere il risultato effettivo
        double result = instance.getRealPart();
        
        // Verificare se il risultato è uguale al valore atteso con una tolleranza di 0.0
        assertEquals(expResult, result, 0.0);
    }
    /**
     * UT-1.2.1 Test of setRealPart method, of class ComplexNumber.
     */
   @Test
    public void testSetRealPart() {
        System.out.println("setRealPart");
        
        // Creare un oggetto ComplexNumber
        ComplexNumber instance = new ComplexNumber(1.0, 2.0);
        
        // Valore da impostare come parte reale
        double realPart = 5.0;
        
        // Impostare la parte reale
        instance.setRealPart(realPart);
        
        // Ottenere il risultato effettivo utilizzando getRealPart
        double result = instance.getRealPart();
        
        // Verificare se il risultato è uguale al valore atteso
        assertEquals(realPart, result, 0.0);
    }

    /**
     * UT-1.3.1 Test of getImaginaryPart method, of class ComplexNumber.
     */
   @Test
    public void testGetImaginaryPart() {
        System.out.println("getImaginaryPart");
        
        // Creare un oggetto ComplexNumber con la parte immaginaria desiderata
        ComplexNumber instance = new ComplexNumber(2.0, -3.0);
        
        // Valore atteso
        double expResult = -3.0;
        
        // Ottenere il risultato effettivo
        double result = instance.getImaginaryPart();
        
        // Verificare se il risultato è uguale al valore atteso con una tolleranza di 0.0
        assertEquals(expResult, result, 0.0);
    }
    /**
     * UT-1.4.1 Test of setImaginaryPart method, of class ComplexNumber.
     */
    @Test
    public void testSetImaginaryPart() {
        System.out.println("setImaginaryPart");
        
        // Creare un oggetto ComplexNumber
        ComplexNumber instance = new ComplexNumber(1.0,2.0);
        
        // Valore da impostare come parte immaginaria
        double imaginaryPart = -5.0;
        
        // Impostare la parte immaginaria
        instance.setImaginaryPart(imaginaryPart);
        
        // Ottenere il risultato effettivo utilizzando getImaginaryPart
        double result = instance.getImaginaryPart();
        
        // Verificare se il risultato è uguale al valore atteso
        assertEquals(imaginaryPart, result, 0.0);
    }

    /**
     * UT-1.5.1 Test of parse method, of class ComplexNumber.
     */
    @Test
    public void testParse() {
        System.out.println("parse");
        CharSequence text1 = "+2.5-3.0j";
        ComplexNumber expResult1 = new ComplexNumber(2.5, -3.0);
        ComplexNumber result1 = ComplexNumber.parse(text1);
        assertEquals(expResult1.getRealPart(), result1.getRealPart());
        assertEquals(expResult1.getImaginaryPart(), result1.getImaginaryPart());

    }

    /**
     * UT-1.6.1 Test of sum method, of class ComplexNumber.
     */
   @Test
    public void testSum() {
        System.out.println("sum");

        // Creare due numeri complessi da sommare
        ComplexNumber number1 = new ComplexNumber(-2.0, 3.0);
        ComplexNumber number2 = new ComplexNumber(1.0, -3.0);

        // Creare un risultato atteso
        ComplexNumber expResult = new ComplexNumber(-1.0, 0.0);

        // Sommare i due numeri complessi
        ComplexNumber result = number2.sum(number1);

        // Verificare se il risultato è uguale al valore atteso
        assertEquals(expResult.getRealPart(), result.getRealPart(),1e-14);
        assertEquals(expResult.getImaginaryPart(), result.getImaginaryPart(), 1e-14);
    }
     /**
     * UT-1.6.2 Test of sum method #2, of class ComplexNumber.
     */
    @Test
    public void testSum2() {
        System.out.println("sum #2");

        // Creare due numeri complessi da sommare
        ComplexNumber number1 = new ComplexNumber(0, 0);
        ComplexNumber number2 = new ComplexNumber(1.0, 2.0);

        // Creare un risultato atteso
        ComplexNumber expResult = new ComplexNumber(1.0, 2.0);

        // Sommare i due numeri complessi
        ComplexNumber result = number2.sum(number1);

        // Verificare se il risultato è uguale al valore atteso
        assertEquals(expResult.getRealPart(), result.getRealPart(),1e-14);
        assertEquals(expResult.getImaginaryPart(), result.getImaginaryPart(), 1e-14);
    }
/**
     * UT-1.6.3 Test of sum method #3, of class ComplexNumber.
     */
    @Test
    public void testSum3() {
        System.out.println("sum #3");

        // Creare due numeri complessi da sommare
        ComplexNumber number1 = new ComplexNumber(9.6, 2.5);
        ComplexNumber number2 = new ComplexNumber(-1.0, -2.0);

        // Creare un risultato atteso
        ComplexNumber expResult = new ComplexNumber(8.6, 0.5);

        // Sommare i due numeri complessi
        ComplexNumber result = number2.sum(number1);

        // Verificare se il risultato è uguale al valore atteso
       assertEquals(expResult.getRealPart(), result.getRealPart(),1e-14);
        assertEquals(expResult.getImaginaryPart(), result.getImaginaryPart(), 1e-14);
    }

    
    
    
    /**
     * UT-1.7.1 Test of sub method, of class ComplexNumber.
     */
   @Test
    public void testSub() {
        System.out.println("sub");

        // Creare due numeri complessi da sottrarre
        ComplexNumber number1 = new ComplexNumber(-5.0, 3.0);
        ComplexNumber number2 = new ComplexNumber(2.0, 1.0);

        // Creare un risultato atteso
        ComplexNumber expResult = new ComplexNumber(7.0, -2.0);

        // Sottrarre i due numeri complessi
        ComplexNumber result = number2.sub(number1);

        // Verificare se il risultato è uguale al valore atteso
       assertEquals(expResult.getRealPart(), result.getRealPart(),1e-14);
        assertEquals(expResult.getImaginaryPart(), result.getImaginaryPart(), 1e-14);
    }
    /**
     * UT-1.7.2 Test of sub method, of class ComplexNumber.
     */
   @Test
    public void testSub2() {
        System.out.println("sub #2");

        // Creare due numeri complessi da sottrarre
        ComplexNumber number1 = new ComplexNumber(-30.67, 2.89);
        ComplexNumber number2 = new ComplexNumber(20.67, -11.73);

        // Creare un risultato atteso
        ComplexNumber expResult = new ComplexNumber(51.34, -14.62);

        // Sottrarre i due numeri complessi
        ComplexNumber result = number2.sub(number1);

        // Verificare se il risultato è uguale al valore atteso
       assertEquals(expResult.getRealPart(), result.getRealPart(),1e-14);
        assertEquals(expResult.getImaginaryPart(), result.getImaginaryPart(), 1e-14);
    }

    /**
     * UT-1.8.1 Test of multiplication method, of class ComplexNumber.
     */
     @Test
    public void testMultiplication() {
        System.out.println("multiplication");

        // Creare due numeri complessi da moltiplicare
        ComplexNumber number1 = new ComplexNumber(2.6, -3.5);
        ComplexNumber number2 = new ComplexNumber(1.2, 2.2);

        // Creare un risultato atteso
        ComplexNumber expResult = new ComplexNumber(10.82, 1.52);

        // Moltiplicare i due numeri complessi
        ComplexNumber result = number2.multiplication(number1);

        // Verificare se il risultato è uguale al valore atteso
         assertEquals(expResult.getRealPart(), result.getRealPart(),1e-14);
        assertEquals(expResult.getImaginaryPart(), result.getImaginaryPart(), 1e-14);
    }

    /**
     * UT-1.8.2 Test of multiplication method, of class ComplexNumber.
     */
     @Test
    public void testMultiplication2() {
        System.out.println("multiplication #2");

        // Creare due numeri complessi da moltiplicare
        ComplexNumber number1 = new ComplexNumber(3, 0);
        ComplexNumber number2 = new ComplexNumber(9, -2);

        // Creare un risultato atteso
        ComplexNumber expResult = new ComplexNumber(27, -6);

        // Moltiplicare i due numeri complessi
        ComplexNumber result = number2.multiplication(number1);

        // Verificare se il risultato è uguale al valore atteso
         assertEquals(expResult.getRealPart(), result.getRealPart(),1e-14);
        assertEquals(expResult.getImaginaryPart(), result.getImaginaryPart(), 1e-14);
    }
    /**
     * UT-1.9.1 Test of division method, of class ComplexNumber.
     */
   @Test
    public void testDivision() {
        System.out.println("division");

        // Creare due numeri complessi per il numeratore e il denominatore
        ComplexNumber num1 = new ComplexNumber(3.2, -4.2);
        ComplexNumber num2 = new ComplexNumber(-1.0, -2.9);

        // Creare un risultato atteso
        ComplexNumber expResult = new ComplexNumber(0.3221, -0.4835);

        // Eseguire la divisione dei due numeri complessi
        ComplexNumber result = num2.division(num1);

        // Verificare se il risultato è uguale al valore atteso
        assertEquals(expResult.getRealPart(), result.getRealPart(),1e-14);
        assertEquals(expResult.getImaginaryPart(), result.getImaginaryPart(), 1e-14);
    }
     /**
     * UT-1.9.2 Test of division method, of class ComplexNumber.
     */
   @Test
    public void testDivision2() {
        System.out.println("division #2");

    // Creare due numeri complessi per il numeratore e il denominatore
    ComplexNumber num1 = new ComplexNumber(2.0); 
    ComplexNumber num2 = new ComplexNumber(5.0, 3.0);
         

    // Creare un risultato atteso
    ComplexNumber expResult = new ComplexNumber(2.5, 1.5);

    // Eseguire la divisione dei due numeri complessi
    ComplexNumber result = num2.division(num1);
    
    // Verificare se il risultato è uguale al valore atteso
        assertEquals(expResult.getRealPart(), result.getRealPart(),1e-14);
        assertEquals(expResult.getImaginaryPart(), result.getImaginaryPart(), 1e-14);
    }
    /**
     *  UT-1.10.1 Test of signOpposite method, of class ComplexNumber.
     */
   @Test
    public void testSignOpposite() {
        System.out.println("testSignOpposite");

        // Creare un numero complesso da cui ottenere l'opposto del segno
        ComplexNumber number = new ComplexNumber(3.0, -4.0);

        // Creare un risultato atteso
        ComplexNumber expResult = new ComplexNumber(-3.0, 4.0);

        // Ottenere l'opposto del segno del numero complesso
        ComplexNumber result = number.signOpposite(number);

        // Verificare se il risultato è uguale al valore atteso
        assertEquals(expResult.getRealPart(), result.getRealPart(),1e-14);
        assertEquals(expResult.getImaginaryPart(), result.getImaginaryPart(), 1e-14);
    }
    /**
     *  UT-1.11.1 Test of squareRoot method, of class ComplexNumber.
     */
   @Test
    public void testSquareRoot() {
        System.out.println("testSquareRoot");

        // Creare un numero complesso da cui ottenere la radice quadrata
        ComplexNumber number = new ComplexNumber(1.0, 1.0);

        // Creare un risultato atteso
        ComplexNumber expResult = new ComplexNumber(1.099, 0.455); // I valori sono approssimati per brevità

        // Ottenere la radice quadrata del numero complesso
        ComplexNumber result = number.squareRoot(number);

        // Verificare se il risultato è vicino al valore atteso
         assertEquals(expResult.getRealPart(), result.getRealPart(),1e-14);
        assertEquals(expResult.getImaginaryPart(), result.getImaginaryPart(), 1e-14);
    }
    /**
     * UT-1.12.1 Test of toString method, of class ComplexNumber.
     */
    @Test
    public void testToString() {
        System.out.println("testToString");

        // Creare un numero complesso
        ComplexNumber instance = new ComplexNumber(2.5, -3.0);

        // Creare una stringa attesa
        String expResult = "2.5-3.0j"; // L'esempio è basato su una rappresentazione comune

        // Ottenere la rappresentazione in stringa del numero complesso
        String result = instance.toString();

        // Verificare se la rappresentazione in stringa è uguale alla stringa attesa
        assertEquals(expResult, result);
    }
}