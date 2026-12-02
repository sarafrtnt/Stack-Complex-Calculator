/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gruppo17.finalcalculator;

/**
 *
 * @author Asus
 */
public class NotEnoughNumbersException extends CalcolatriceException {
    
    public NotEnoughNumbersException(String headerText, String contentText) {
        super(headerText, contentText);
    }
    
}
