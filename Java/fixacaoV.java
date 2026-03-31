import java.util.Scanner;
public class fixacaoV {
    public static void main(String[] args){
        float P;
        Scanner entrada = new Scanner (System.in);
        System.out.print("Digite o preço do produto: ");
        P = entrada.nextFloat();
        P -= P * 0.05;
        System.out.print("O preço promocional do produto com 5% de desconto, equivale a:" + P);
        entrada.close();
    }
}
