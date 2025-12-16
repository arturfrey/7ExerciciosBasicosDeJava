import java.util.Scanner;

public class Calculadora {
    public static int soma(int a, int b){
        return a + b;
    }
    public static int subtracao(int a, int b){
        return a - b;
    }
    public static int multiplicacao(int a, int b){
        return a * b;
    }
    public static int divisao(int a, int b){
        return a / b;
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Qual operação quer realizar?");
        System.out.println("1-soma\n2-subtração\n3-multiplicação\n4-divisão");

        int operacao = sc.nextInt();

        switch(operacao){
            case 1:
                System.out.println("Digite o primeiro valor: ");
                int a = sc.nextInt();
                System.out.println("Digite o segundo valor: ");
                int b = sc.nextInt();
                System.out.println(soma(a, b));
                break;
            case 2:
                System.out.println("Digite o primeiro valor: ");
                int c = sc.nextInt();
                System.out.println("Digite o segundo valor: ");
                int d = sc.nextInt();
                System.out.println(subtracao(c, d));
                break;
            case 3:
                System.out.println("Digite o primeiro valor: ");
                int e  = sc.nextInt();
                System.out.println("Digite o segundo valor: ");
                int f = sc.nextInt();
                System.out.println(multiplicacao(e, f));
                break;
            case 4:
                System.out.println("Digite o primeiro valor: ");
                int g = sc.nextInt();
                System.out.println("Digite o segundo valor: ");
                int h = sc.nextInt();
                System.out.println(divisao(g, h));
                break;
        }}}


