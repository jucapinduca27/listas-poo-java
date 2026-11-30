public class Carro extends Veiculo{
    private int numPortas;
    Carro(String id, String marca, int ano, int numPortas){
        super(id,marca,ano);
        this.numPortas = numPortas;
    }
    public int getNumPortas(){
        return numPortas;
    }
    public void setNumPortas(int numPortas){
        this.numPortas = numPortas;
    }
    @Override 
    public double calcCustoManunt(){
        return 50.0 * numPortas;
    }
    @Override 
    public String exibirDados(){
        return "Carro | " + super.exibirDados() + " | Portas: " + numPortas;
    }
}
