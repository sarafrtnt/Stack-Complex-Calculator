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
public class CalcolatriceException extends Exception{

    private String headerText;
    private String contentText;
    
     public CalcolatriceException(String headerText, String contentText) {
        super();
        this.headerText = headerText;
        this.contentText = contentText;
    }
     
       public String getHeaderText() {
        return headerText;
    }

    public String getContentText() {
        return contentText;
    }
    
    
  
}
