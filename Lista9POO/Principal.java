public class Principal {
    public static void main(String[] args){
        Frota frota = new Frota();

        Veiculo carro = new Carro("1234", "Volkswagen", 2022, 4);
        Veiculo caminhao = new Caminhao("5678", "Scania", 2005, 17.5);
        Veiculo invalido = new Carro("1111", "Mercedez", 1899, 3);

        try {
            frota.adicionarVeiculo(carro);
            frota.adicionarVeiculo(caminhao);
            frota.adicionarVeiculo(invalido);
        } catch (VeiculoInvalidoException e){
            System.out.println("ERRO: " + e.getMessage());
        }
        System.out.println("=========MINHA FROTA========");
        System.out.println(frota.listarVeiculos());

    }
}
