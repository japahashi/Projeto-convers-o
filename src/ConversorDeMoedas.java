import java.util.Scanner;

public class ConversorDeMoedas {

    String nomeMoedaOrigem;
    String nomeMoedaDestino;
    double valorDaCotacao;
    double valorDeConvercao;

    public void calcularConvercaoDeMoedas(){
        valorDeConvercao = 1 / valorDaCotacao;
        exibirDados();
    }

    public void  exibirDados(){
        String valorConvercaoComDoisDecimais = String.format("%.2f", valorDeConvercao);
        System.out.println("1 " + nomeMoedaOrigem + " equivale a " + valorConvercaoComDoisDecimais + " " + nomeMoedaDestino);
    }
    public void obterDadosDoUsuario(){
        Scanner leitor = new Scanner(System.in);

        System.out.println("Qual é a moeda de origem? ");
        nomeMoedaOrigem = leitor.nextLine();
        System.out.println("************************");
        System.out.println("Qual a moeda de destino?");
        nomeMoedaDestino = leitor.nextLine();
        System.out.println("************************");
        System.out.println("Quanto custa 1 " + nomeMoedaDestino + " em " + nomeMoedaOrigem + "?");
        valorDaCotacao = leitor.nextDouble();

        calcularConvercaoDeMoedas();

    }

}
