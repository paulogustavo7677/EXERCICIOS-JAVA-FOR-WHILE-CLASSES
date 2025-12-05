package XADREZ;
import java.util.Scanner;

public class PGSB03 {
    static void main(String[] ignoredArgs) {
        System.out.println("************************************************");
        System.out.println("* Aluno: Paulo Gustavo Santos Barros - RA:0025756 *");
        System.out.println("* Classe: PGSB03 -  XADREZ                     *");
        Scanner sc = new Scanner(System.in);

        Peca rei = new Peca("Rei", "uma casa em qualquer direção");
        Peca dama = new Peca("Dama", "em qualquer direção e quantas casas quiser");
        Peca bispo = new Peca("Bispo", "em diagonal, quantas casas quiser");
        Peca cavalo = new Peca("Cavalo", "em forma de 'L'");
        Peca torre = new Peca("Torre", "em linha reta, na horizontal ou vertical");
        Peca peao = new Peca("Peão", "uma casa para frente, ou duas no primeiro movimento");

        System.out.println(" Xadrez da UNICEPLAC! ");
        System.out.println("Escolha uma peça para ver seu movimento:");
        System.out.println("1 - Rei");
        System.out.println("2 - Dama");
        System.out.println("3 - Bispo");
        System.out.println("4 - Cavalo");
        System.out.println("5 - Torre");
        System.out.println("6 - Peão");
        System.out.print("Digite o número da peça: ");

        int opcao = sc.nextInt();
        System.out.println();

        switch (opcao) {
            case 1:
                rei.mostrarMovimento();
                rei.descrever();
                break;
            case 2:
                dama.mostrarMovimento();
                dama.descrever();
                break;
            case 3:
                bispo.mostrarMovimento();
                bispo.descrever();
                break;
            case 4:
                cavalo.mostrarMovimento();
                cavalo.descrever();
                break;
            case 5:
                torre.mostrarMovimento();
                torre.descrever();
                break;
            case 6:
                peao.mostrarMovimento();
                peao.descrever();
                break;

        }
    }
}
class Peca {
    String nome;
    String movimento;

    public Peca(String nome, String movimento) {
        this.nome = nome;
        this.movimento = movimento;
    }

    public void mostrarMovimento() {
        System.out.println("A peça " + nome + " se move " + movimento);
    }

    public void descrever() {
        switch (nome.toLowerCase()) {
            case "rei":
                System.out.println(" O Rei é a peça mais importante, se ele for capturado, o jogo acaba!");
                break;
            case "dama":
                System.out.println(" A Dama é a peça mais poderosa, se move em qualquer direção e distância.");
                break;
            case "bispo":
                System.out.println(" O Bispo se move apenas nas diagonais, podendo avançar quantas casas quiser sem pular outras peças.");
                break;
            case "cavalo":
                System.out.println(" O Cavalo se move em forma de L e pode pular outras peças!");
                break;
            case "torre":
                System.out.println(" A Torre se move em linhas retas: para frente, para trás e para os lados.");
                break;
            case "peão":
                System.out.println(" O Peão só se move para frente, mas captura nas diagonais.");
                break;

        }
    }
}