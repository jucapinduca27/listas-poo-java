public class AlunoNota {
    private String nome;
    private double nota;
    public AlunoNota(String nome, double nota) throws NIE{
            if(nota < 0 || nota > 10){
                throw new NIE("Nota deve estar entre 0 e 10!");
            }
        this.nome = nome;
        this.nota = nota;
    }
    public void ExibirDados(){
        System.out.println("Aluno:" + nome);
        System.out.println("Nota:"+nota);
    }
}
