class Caminhao extends Veiculo {
    private double capacidadeCarga;
    Caminhao(String id, String marca, int ano, double capacidadeCarga){
        super(id,marca,ano);
        this.capacidadeCarga = capacidadeCarga;
    }
    public double getCapacidadeCarga(){
        return capacidadeCarga;
    }
    public void setCapacidadeCarga(double capacidadeCarga){
        this.capacidadeCarga = capacidadeCarga;
    }
    @Override 
    public double calcCustoManunt(){
        return 100.0 * capacidadeCarga;
    }
    @Override 
    public String exibirDados(){
        return "Caminhão | " + super.exibirDados() + " | Capacidade de carga: " + capacidadeCarga;
    }
}
