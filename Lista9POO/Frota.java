import java.util.ArrayList;
public class Frota {
    private final ArrayList<Veiculo> veiculos = new ArrayList<>();

    public void adicionarVeiculo(Veiculo veiculo) throws VeiculoInvalidoException{
        validar(veiculo);
        veiculos.add(veiculo);
    }
    private void validar(Veiculo veiculo) throws VeiculoInvalidoException {
        if (veiculo == null) {
            throw new VeiculoInvalidoException("Veículo não informado.");
        }
        if (veiculo.getId() == null || veiculo.getId().trim().isEmpty()) {
            throw new VeiculoInvalidoException("O id do veículo está vazio ou nulo.");
        }
        if (veiculo.getAno() < 1900) {
            throw new VeiculoInvalidoException("O ano do veículo é menor que 1900.");
        }
        if (veiculo instanceof Carro && ((Carro) veiculo).getNumPortas() <= 0) {
            throw new VeiculoInvalidoException("O número de portas deve ser maior que zero.");
        }
        if (veiculo instanceof Caminhao && ((Caminhao) veiculo).getCapacidadeCarga() <= 0) {
            throw new VeiculoInvalidoException("A capacidade de carga deve ser maior que zero.");
        }
    }
    public String listarVeiculos() {
        if (veiculos.isEmpty()) {
            return "Nenhum veículo cadastrado.";
        }
        StringBuilder texto = new StringBuilder();
        for (Veiculo v : veiculos) {
            texto.append(v.exibirDados())
                 .append(String.format(" | Custo de manutenção: R$ %.2f", v.calcCustoManunt()))
                 .append(System.lineSeparator());
        }
        return texto.toString();
    }

}
