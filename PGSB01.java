package ROBOS;

import java.util.Scanner;

public class PGSB01 {
    static void main() {
        System.out.println("*************************************************");
        System.out.println("* Aluno:Paulo Gustavo Santos Barros - RA:0025756 *");
        System.out.println("* Classe: PGSB01 -  A Corrida dos Robôs          *");
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome do robo: ");
        String nome = sc.nextLine();

        System.out.print("Digite o numero de voltas: ");
        int voltas = sc.nextInt();

        for (int i = 1; i <= voltas; i++) {
            System.out.println(nome + " completou a volta " + i + "!");
        }

        System.out.println("Corrida finalizada! " + nome + " completou todas as voltas!");

        sc.close();
    }
}

