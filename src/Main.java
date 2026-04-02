import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);

        double notaUm = 0;
        double notaDios = 0;
        double media = (notaUm + notaDios) / 2;

        System.out.println("para dar inicio digite (1): ");
        int home = scanner.nextInt();
        scanner.nextLine();

        if (home == 1) {
            System.out.println("nome do aluno:");
            String name = scanner.nextLine();

            System.out.println("qual a primeira nota do aluno: ");
            notaUm = scanner.nextDouble();
            scanner.nextLine();

            System.out.println("qual a segunda nota do aluno: ");
            notaDios = scanner.nextDouble();
            scanner.nextLine();

            media = (notaUm + notaDios) / 2;

            System.out.println("O aluno " + name + " com a primeira nota " + notaUm + " e nota segunda nota " + notaDios  + " com media " + media);

        } else{System.out.println("volse ao inicio");}
    }
}