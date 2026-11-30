public class TesteFinally {
    public static void main(String[] args) {
        try{
            int res = 5/2;
            System.out.println(res);
        }
        catch (ArithmeticException e){
            System.out.println("Div por 0");
        }
        finally{
            System.out.println("Bloco finally");
        }
        System.out.println("Prog kbou");
    }
}
