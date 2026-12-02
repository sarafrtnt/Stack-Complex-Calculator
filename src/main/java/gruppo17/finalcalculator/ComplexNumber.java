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
public class ComplexNumber {

    private double realPart;
    private double imaginaryPart;

    public ComplexNumber(double realPart) {
        /*
        Costruttore per la gestione dei numeri naturali o decimali
         */
        this.realPart = realPart;
    }

    public ComplexNumber(double realPart, double imaginaryPart) {
        /*
        Costruttore per la gestione dei numeri complessi
         */
        this.realPart = realPart;
        this.imaginaryPart = imaginaryPart;
    }

    public double getRealPart() {
        return realPart;
    }

    public void setRealPart(double realPart) {
        this.realPart = realPart;
    }

    public double getImaginaryPart() {
        return imaginaryPart;
    }

    public void setImaginaryPart(double imaginaryPart) {
        this.imaginaryPart = imaginaryPart;
    }

    public static ComplexNumber parse(CharSequence text) {
        /*
        Il metodo parse è responsabile della conversione della CharSequence in ComplexNumber
         */
    String complexNumber = text.toString().trim(); //rimozione di spazi bianchi inizio e fine stringa 
    double realPart = 0;
    double imaginaryPart = 0;
    if(!complexNumber.contains("j")){
        realPart = Double.parseDouble(complexNumber);
        return new ComplexNumber(realPart, imaginaryPart);
    }else{
    complexNumber = complexNumber.replaceAll("\\s", "").replaceAll("j", "");
    // Dividi la stringa in parte reale e parte immaginaria (se presente)
    String[] parts = complexNumber.split("(?=\\+)|(?=\\-)");

    if (parts.length == 1) {
        
            // Se non ci sono segni, l'intera stringa rappresenta la parte immaginaria
            String imagPart = complexNumber;
            if (imagPart.startsWith("-")) {
                imaginaryPart = -Double.parseDouble(imagPart.substring(1));
            } else {
                imaginaryPart = Double.parseDouble(imagPart);
                return new ComplexNumber(realPart, imaginaryPart);
            }
        
    } else {
        realPart = Double.parseDouble(parts[0]); //assegnazione della parte reale

        if (parts.length == 2) {
            String imagPart = parts[1]; //assegnazione parte immaginaria

            // Verifica se la parte immaginaria è negativa
            if (imagPart.startsWith("-")) {
                imaginaryPart = -Double.parseDouble(imagPart.substring(1));
            } else {
                imaginaryPart = Double.parseDouble(imagPart);
            }
        }
    }
    return new ComplexNumber(realPart, imaginaryPart); 
    }
    }

    public ComplexNumber sum(ComplexNumber number) {
        /*
        Il metodo sum è responsabile del calcolo della somma tra due numeri, complessi o non.
         */
        double real = this.realPart + number.getRealPart();
        double imag = this.imaginaryPart + number.getImaginaryPart();
        return new ComplexNumber(real, imag);

    }

    public ComplexNumber sub(ComplexNumber number) {
        /*
        Il metodo sub è responsabile del calcolo della sottrazione tra due numeri, complessi o non.
         */
        double real = this.realPart - number.getRealPart();
        double imag = this.imaginaryPart - number.getImaginaryPart();
        return new ComplexNumber(real, imag);
    }

    public ComplexNumber multiplication(ComplexNumber number) {
        /*
        Il metodo multiplication è responsabile del calcolo del prodotto tra due numeri, complessi o non.
         */
        double real = this.realPart * number.getRealPart() - this.imaginaryPart * number.getImaginaryPart();
        double imag = this.realPart * number.getImaginaryPart() + this.imaginaryPart * number.getRealPart();
        return new ComplexNumber(real, imag);
    }

    public ComplexNumber division(ComplexNumber number) {
        /*
        Il metodo division è responsabile del calcolo del rapporto tra due numeri, complessi o non.
         */
        double divisor = number.getRealPart() * number.getRealPart() + number.getImaginaryPart() * number.getImaginaryPart();
        double real = Math.round(((this.realPart * number.getRealPart() + this.imaginaryPart * number.getImaginaryPart()) / divisor) * Math.pow(10, 4)) / Math.pow(10, 4);
        double imag = Math.round(((this.imaginaryPart * number.getRealPart() - this.realPart * number.getImaginaryPart()) / divisor) * Math.pow(10, 4)) / Math.pow(10, 4);

        return new ComplexNumber(real, imag);
    }

    public ComplexNumber signOpposite(ComplexNumber number) {
        /*
        Il metodo signOpposite è responsabile del calcolo dell'inversione di segno 
        del ComplexNumber passato come parametro, complesso o non.
         */
        return new ComplexNumber(-this.realPart, -this.imaginaryPart);
    }

    public ComplexNumber squareRoot(ComplexNumber number) {
        /*
        Il metodo squareRoot è responsabile del calcolo della radice quadrata 
        del ComplexNumber passato come parametro, complesso o non.
         */
        double real = number.getRealPart();
        double imag = number.getImaginaryPart();
        // Calcolo della radice quadrata
        double r = Math.sqrt(Math.sqrt(real * real + imag * imag));
        double theta = Math.atan2(imag, real) / 2;

        // Conversione in forma polare
        double realP = Math.round(r * Math.cos(theta) * Math.pow(10, 3)) / Math.pow(10, 3);
        double imagP = Math.round(r * Math.sin(theta) * Math.pow(10, 3)) / Math.pow(10, 3);

        return new ComplexNumber(realP, imagP);
    }

    @Override
    public String toString() {
        /*
        Il metodo toString è responsabile della stampa del valore complesso corrente
         */
        StringBuilder result = new StringBuilder();
        result.append(realPart);
        if (imaginaryPart > 0) {
            result.append("+").append(imaginaryPart).append("j");
        } else if (imaginaryPart < 0) {
            result.append("-").append(-imaginaryPart).append("j");
        }
        return result.toString();
    }
}
