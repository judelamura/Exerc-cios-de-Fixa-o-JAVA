import java.util.Scanner;

public class fixacaoII {
    public static void main(String[] args){
        float s;
        Scanner entrada = new Scanner(System.in);
        System.out.print("Insira seu salário: ");
        s = entrada.nextFloat();
        s += s * 0.15;
        System.out.println("Salário reajustado: " + s);
        entrada.close();
    }
    
}
