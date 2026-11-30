public class PrincipalNota {
    public static void main(String[] args) {
    try{
        AlunoNota aluno1 = new AlunoNota("Job", 8.5);
        aluno1.ExibirDados();
        AlunoNota aluno2 = new AlunoNota("Pedaer", 12);
        aluno2.ExibirDados();
    }
    catch (NIE e){
        System.out.println("Erro:" + e.getMessage());
    }
    System.out.println("Programa finalizado!");
}
}
