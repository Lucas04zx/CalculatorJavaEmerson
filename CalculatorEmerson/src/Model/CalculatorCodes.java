package Model;

import java.util.ArrayList;

public class CalculatorCodes {

    private ArrayList<String> history = new ArrayList<>();

    public double sum(double number1, double number2) {
        double result = number1 + number2;
        history.add(number1 + " + " + number2 + " = " + result);
        return result;
    }

    public double subtract(double number1, double number2) {
        double result = number1 - number2;
        history.add(number1 + " - " + number2 + " = " + result);
        return result;
    }

    public double multiply(double number1, double number2) {
        double result = number1 * number2;
        history.add(number1 + " * " + number2 + " = " + result);
        return result;
    }

    public double divide(double number1, double number2) {
        if(number2 == 0){
            history.add(number1 + " / " + number2 + " = Erro divisão por zero");
            return 0;
        }
        double result = number1 / number2;
        history.add(number1 + " / " + number2 + " = " + result);
        return result;
    }

    // operações extra
    public int mod(int number1, int number2){
        int result = number1 % number2;
        history.add(number1 + " % " + number2 + " = " + result);
        return result;
    }

    public long factorial(int number){
        long result = 1;
        for(int i = 1; i <= number; i++){
            result *= i;
        }
        history.add(number + "! = " + result);
        return result;
    }

    public String decimalToBinary(int number){
        String result = Integer.toBinaryString(number);
        history.add(number + " em binário = " + result);
        return result;
    }

    public String decimalToHex(int number){
        String result = Integer.toHexString(number);
        history.add(number + " em hexadecimal = " + result);
        return result;
    }

    public double addPercentage(double number, double percent){
        double result = number + (number * percent / 100);
        history.add(number + " + " + percent + "% = " + result);
        return result;
    }

    public double subtractPercentage(double number, double percent){
        double result = number - (number * percent / 100);
        history.add(number + " - " + percent + "% = " + result);
        return result;
    }

    public double percentageOf(double number, double percent){
        double result = (number * percent) / 100;
        history.add(percent + "% de " + number + " = " + result);
        return result;
    }

    public ArrayList<String> getHistory(){
        return history;
    }
}
