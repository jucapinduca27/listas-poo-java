import java.util.Scanner;

public class TesteDivisao{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o 1º número:");
        int n1 = sc.nextInt();
        System.out.println("Digite o 2º número:");
        int n2 = sc.nextInt();
        try{
            int n3 = n1/n2;
            System.out.println("Resultado: " + n3);
        }
        catch(ArithmeticException e){
            System.out.println("Não é possível dividir por 0!");
        }
        System.out.println("Programa Finalizado!");
        sc.close();
    }
}
