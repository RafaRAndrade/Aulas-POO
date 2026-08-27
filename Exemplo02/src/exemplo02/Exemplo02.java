package exemplo02;
import java.util.Scanner;

public class Exemplo02 {
    public static void main(String[] args) {
        double n1, n2, media;
        Scanner ler;
        ler = new Scanner(System.in);
        System.out.println("Digite N1:");
        n1 = ler.nextDouble();
        System.out.println("Digite N2:");
        n2 = ler.nextDouble();
        media = (n1 + n2)/2;
        System.out.println("Média: " + media);
        if (media >=6){
            System.out.println("Aprovado");
        }
        else{
            if (media <4){
                System.out.println("Reprovado");
            }
            else{
                System.out.println("Recuperação!");
            }
        }
        
    }
    
}
