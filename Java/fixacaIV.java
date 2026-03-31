import java.util.Scanner;

public class fixacaIV {
    public static void main(String[] args) {
        int l, h, a, qtd;
        Scanner entrada = new Scanner(System.in);
        System.out.print("Insira a largura da parede: ");
        l = entrada.nextInt();
        System.out.print("Insira a altura da parede: ");
        h = entrada.nextInt();
        a = l * h;
        qtd = a/2;
        System.out.println("A área a ser pintada vale: " + a + "metros.");
        System.out.println("Será necessário "+ qtd + "L de tinta para pintar a área.");
        entrada.close();
    }
}
