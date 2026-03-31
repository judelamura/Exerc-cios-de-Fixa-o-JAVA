import java.util.Scanner;

public class fixacao {
    
    public static void main(String[]args){
        float c, l, h, v;
        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite o comprimento: ");
        c = entrada.nextFloat();
        System.out.print("Digite a largura: ");
        l = entrada.nextFloat();
        System.out.print("Digite a altura: ");
        h = entrada.nextFloat();
        v = c * l * h;
        System.out.println("Volume = "+ v);
        entrada.close();
    }
}
