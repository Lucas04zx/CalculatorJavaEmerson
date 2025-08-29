package View;

import java.util.Scanner;
import Model.CalculatorCodes;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        CalculatorCodes calc = new CalculatorCodes();

        int option = 0;

        do {
            System.out.println(" Calculadora para o Emerson");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Divisão");
            System.out.println("4 - Multiplicação");
            System.out.println("5 - Resto da Divisão");
            System.out.println("6 - Fatorial");
            System.out.println("7 - Decimal para Binário");
            System.out.println("8 - Decimal para Hexadecimal");
            System.out.println("9 - N + X%");
            System.out.println("10 - N - X%");
            System.out.println("11 - X% de N");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            option = input.nextInt();

            double n1, n2;
            int int1, int2;

            switch(option){

                case 1:
                    System.out.print("Digite o primeiro número: ");
                    n1 = input.nextDouble();
                    System.out.print("Digite o segundo número: ");
                    n2 = input.nextDouble();
                    System.out.println("Resultado: " + calc.sum(n1, n2));
                    break;

                case 2:
                    System.out.print("Digite o primeiro número: ");
                    n1 = input.nextDouble();
                    System.out.print("Digite o segundo número: ");
                    n2 = input.nextDouble();
                    System.out.println("Resultado: " + calc.subtract(n1, n2));
                    break;

                case 3:
                    System.out.print("Digite o primeiro número: ");
                    n1 = input.nextDouble();
                    System.out.print("Digite o segundo número: ");
                    n2 = input.nextDouble();
                    System.out.println("Resultado: " + calc.divide(n1, n2));
                    break;

                case 4:
                    System.out.print("Digite o primeiro número: ");
                    n1 = input.nextDouble();
                    System.out.print("Digite o segundo número: ");
                    n2 = input.nextDouble();
                    System.out.println("Resultado: " + calc.multiply(n1, n2));
                    break;

                case 5:
                    System.out.print("Digite o primeiro número inteiro: ");
                    int1 = input.nextInt();
                    System.out.print("Digite o segundo número inteiro: ");
                    int2 = input.nextInt();
                    System.out.println("Resultado: " + calc.mod(int1, int2));
                    break;

                case 6:
                    System.out.print("Digite um número inteiro: ");
                    int1 = input.nextInt();
                    System.out.println("Resultado: " + calc.factorial(int1));
                    break;

                case 7:
                    System.out.print("Digite um número inteiro: ");
                    int1 = input.nextInt();
                    System.out.println("Resultado: " + calc.decimalToBinary(int1));
                    break;

                case 8:
                    System.out.print("Digite um número inteiro: ");
                    int1 = input.nextInt();
                    System.out.println("Resultado: " + calc.decimalToHex(int1));
                    break;

                case 9:
                    System.out.print("Digite o número: ");
                    n1 = input.nextDouble();
                    System.out.print("Digite a porcentagem: ");
                    n2 = input.nextDouble();
                    System.out.println("Resultado: " + calc.addPercentage(n1, n2));
                    break;

                case 10:
                    System.out.print("Digite o número: ");
                    n1 = input.nextDouble();
                    System.out.print("Digite a porcentagem: ");
                    n2 = input.nextDouble();
                    System.out.println("Resultado: " + calc.subtractPercentage(n1, n2));
                    break;

                case 11:
                    System.out.print("Digite o número: ");
                    n1 = input.nextDouble();
                    System.out.print("Digite a porcentagem: ");
                    n2 = input.nextDouble();
                    System.out.println("Resultado: " + calc.percentageOf(n1, n2));
                    break;

                case 0:
                    System.out.println("Saindo...5 Histórico de operações:");
                    for(String h : calc.getHistory()){
                        System.out.println(h);
                    }
                    break;

                default:
                    System.out.println("Opção inválida.");
                    break;
            }

        } while(option != 0);

        input.close();
    }
}
