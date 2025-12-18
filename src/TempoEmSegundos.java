import java.util.Scanner;

public class TempoEmSegundos {

    public static int tempoEmHoras(int segundos){
        return segundos / 3600;
    }

    public static int tempoMinutos(int segundos){
        int minutos = (segundos % 3600) / 60; return minutos;
    }


    public static void main(String[] args) {

        System.out.println("digite o tempo em segundos");

        int segundos;
        Scanner sc = new Scanner(System.in);
        segundos = sc.nextInt();

        int minutos = tempoMinutos(segundos);
        int horas = tempoEmHoras(segundos);

        System.out.println("Minutos: " + minutos);
        System.out.println("Horas: " + horas);
    }
}





