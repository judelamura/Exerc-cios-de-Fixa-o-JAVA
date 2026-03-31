import java.util.Scanner;
public class fixacaoIII {
    public static void main(String[ ] args){
        float ht, paga, r;
        Scanner entrada = new Scanner(System.in);
        System.out.print("Horas trabalhadas: ");
        ht = entrada.nextFloat();
        System.out.print("Valor da hora: ");
        paga = entrada.nextFloat();
        r = ht * paga;
        System.out.print("Salário bruto: R$ " + r);
        entrada.close();
    }
}
