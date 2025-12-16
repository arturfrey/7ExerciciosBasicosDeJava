import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

        System.out.println("Digite até qual número quer fazer a série de fibonacci");
        int limite = sc.nextInt();
        int proximo = 0;
        int atual = 1;
        int anterior = 0;

        System.out.println("0" + atual);

        while (proximo <= limite){
            proximo = atual + anterior;
            anterior = atual;
            atual = proximo;
            if (proximo <= limite){System.out.println(proximo);}
        }


}}
