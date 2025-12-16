import java.util.Scanner;

public class PedraPapelTesoura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Boolean resp = true;

        while (resp){

        System.out.println("=Jokenpo=\nescolha uma opção:\n1-pedra\n1-papel\n3-tesoura");

        int opcaoDoJogador = sc.nextInt();
        int opcaoMaquina = (int)(Math.random() * 4) + 1;

        switch (opcaoDoJogador) {
            case 1:
                System.out.println("Você escolheu pedra");
                break;
            case 2:
                System.out.println("Você escolheu papel");
                break;
            case 3:
                System.out.println("Você escolheu tesoura");
        }
        if  (opcaoDoJogador == 1 && opcaoMaquina == 3 || opcaoDoJogador == 2 && opcaoMaquina == 1 || opcaoDoJogador == 3 && opcaoMaquina == 2) {
            System.out.println("Ganhou!");}
            else {
            System.out.println("Perdeu!");
        }
            System.out.println("quer jogar denovo?\nresponda com true ou false");
            resp = sc.nextBoolean();
            if (resp == false){
                System.out.println("FIM");
            }



    }
}}
