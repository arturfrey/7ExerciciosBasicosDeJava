import java.util.Arrays;

public class DoisVetoresOrdenados {
    public static void main(String[] args) {

        int[] vetor1 = new int[50];
        int[] vetor2 = new int[50];
        int[] vetor3 = new int[100];

        for (int i = 0; i < vetor1.length; i++) {
            int a = (int) (Math.random() * 100);
            vetor1[i] = a;
        }

        for  (int i = 0; i < vetor1.length - 1; i++)
            for (int j = 0; j < vetor1.length - 1 - i; j++)
            if (vetor1[j] > vetor1[j + 1]){
                int aux = vetor1[j];
                vetor1[j] = vetor1[j + 1];
                vetor1[j + 1] = aux;
            }

        System.out.println("Vetor 1: ");

        for (int i = 0; i < vetor1.length; i++) {
            System.out.println(vetor1[i]);
        }

        for (int i = 0; i < vetor2.length; i++) {
            int a = (int) (Math.random() * 100);
            vetor2[i] = a;
        }

        for  (int i = 0; i < vetor2.length - 1; i++)
            for (int j = 0; j < vetor2.length - 1 - i; j++)
            if (vetor2[j] > vetor2[j + 1]){
                int aux = vetor2[j];
                vetor2[j] = vetor2[j + 1];
                vetor2[j + 1] = aux;
            }

        System.out.println("\nVetor 2: ");

        for (int i = 0; i < vetor2.length; i++) {
            System.out.println(vetor2[i]);
        }

        for (int i = 0; i < vetor1.length; i++) {
            vetor3[i] = vetor1[i];
        }

        for (int i = 0; i < vetor2.length; i++){
            vetor3[i + 50] = vetor2[i];
        }

        for (int i = 0; i < vetor3.length - 1; i++){
            for (int j = 0; j < vetor3.length - 1 - i; j++){
            if (vetor3[j] > vetor3[j + 1]) {
                int aux = vetor3[j];
                vetor3[j] = vetor3[j + 1];
                vetor3[j + 1] = aux;
            }
            }
        }

        System.out.println("\nVetor 3: ");

        for  (int i = 0; i < vetor3.length; i++) {
            System.out.println(vetor3[i]);
        }

    }
}