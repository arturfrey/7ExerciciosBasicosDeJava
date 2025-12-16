import java.util.Scanner;

public class MediaDoAluno {
    public static double media(double a, double b, double c, double d) {
    return (a + b + c + d) / 4;
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Calcule sua média escolar");
        System.out.println("para ser aprovado a média deve ser maior que 5,9.\nCaso a média esteja entre 4 e 5,9 o aluno entra em verificação suplementar.\nAbaixo de 4, o aluno foi reprovado.");
        System.out.println("\nDigite as suas quatro notas do trimestre");

        double nota1 = sc.nextDouble();
        double nota2 = sc.nextDouble();
        double nota3 = sc.nextDouble();
        double nota4 = sc.nextDouble();

        if (media(nota1, nota2, nota3, nota4) <= 5.9 && (media(nota1, nota2, nota3, nota4) >= 4.0)){
            System.out.println("O aluno está em verificação suplementar."); return;
        }

        if (media(nota1, nota2, nota3, nota4) < 4.0){
            System.out.println("O aluno foi reprovado."); return;
        }

        else{
            System.out.println("O aluno foi aprovado.");
        }
        }
    }
