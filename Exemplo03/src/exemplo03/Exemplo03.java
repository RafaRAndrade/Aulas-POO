package exemplo03;
import java.util.Scanner;

public class Exemplo03 {
    public static void main(String[] args) {
        int n1, n2, n3;
        Scanner ler;
        ler = new Scanner(System.in);
        System.out.println("Digite N1:");
        n1 = ler.nextInt();
        System.out.println("Digite N2:");
        n2 = ler.nextInt();
        System.out.println("Digite n3:");
        n3 = ler.nextInt();
        if(n1 > n2 && n1 > n3){
            System.out.println("N1 é maior");
        }
        else{
            if(n2 > n3){
                System.out.println("N2 é maior");
            } else{
                System.out.println("N3 é maior");
            }
        }
                
    }
    
}
