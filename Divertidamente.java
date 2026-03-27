import java.util.Scanner;

public class Divertidamente {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int alegria = 0;
        int tristeza = 0;

        // Amizades
        System.out.println(
                "Riley acabou de se mudar para uma nova cidade. \nRiley fez novas amizades na cidade? (true ou false)");
        boolean amizades = sc.nextBoolean();

        int numAmizades;

        if (amizades) {
            System.out.println("Quantas amizades Riley fez?");
            numAmizades = sc.nextInt();

            alegria += numAmizades * 10;
        } else {
            numAmizades = 0;
            tristeza += 30;
        }

        // Provas
        System.out.println("Riley precisou realizar três provas(A1, A2 e A3).\nQual a nota da prova A1?");
        double provaA1 = sc.nextDouble();

        System.out.println("Qual a nota da prova A2?");
        double provaA2 = sc.nextDouble();

        System.out.println("Qual a nota da prova A3?");
        double provaA3 = sc.nextDouble();

        double mediaProvas = (provaA1 + provaA2 + provaA3) / 3;

        if (mediaProvas >= 7) {
            alegria += 50;
        } else {
            tristeza += 50;
        }

        // Exercícios
        System.out.println("Riley tem 10 exercícios.\nQuantos ela fez?");
        int exercicios = sc.nextInt();

        alegria += exercicios * 10;

        int naoFeitos = 10 - exercicios;
        tristeza += naoFeitos * 10;

        // Resultado final
        if (alegria > tristeza) {
            System.out.println("A mudança para a nova cidade foi uma experiência incrível para a Riley.");
        } else {
            System.out.println("A mudança para a nova cidade foi uma experiência desagradável para a Riley.");
        }

        sc.close();
    }
}