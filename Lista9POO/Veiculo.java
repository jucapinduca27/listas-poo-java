public abstract class Veiculo implements Manuntencao{
    private String id;
    private String marca;
    private int ano;

    protected Veiculo(String id, String marca, int ano){
        this.id = id;
        this.marca = marca;
        this.ano = ano;
    }
    public String getId(){
        return id;
    }
    public String getMarca(){
        return marca;
    }
    public int getAno(){
        return ano;
    }
    public void setId(String id){
        this.id = id;
    }
    public void setMarca(String marca){
        this.marca = marca;
    }
    public void setAno(int ano){
        this.ano = ano;
    }
    public String exibirDados(){
        return "ID: " + id + " | Marca: " + marca + " | Ano: " + ano;
    }
}