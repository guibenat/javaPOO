import java.util.ArrayList;
import java.util.List;

public class Locadora {
    private List<Veiculo> frota;
    Veiculo veiculo = new Carro();

    public Locadora() {
        this.frota = new ArrayList<>();
    }

    public void adicionarVeiculo(Veiculo veiculo){
        frota.add(veiculo);
    }

    public void listarVeiculo(){
        for (int i = 0; i < frota.size(); i++) {
            Veiculo v = frota.get(i);

            System.out.printf("[%d] %s / Diaria: %f", (i + 1), v.getMarca(), v.calcularDiaria());
        }
    }

    public void alugarVeiculo(String modelo){
        for(Veiculo v : frota){
            if (v.getModelo().equals(modelo)){
                System.out.println("ALUGADO");
            }
        }
    }

    public void aluguelVeiculo (int dias, int idVeiculos) {

        Veiculo v = frota.get(idVeiculos - 1);
        double total = v.calcularDiaria() * dias;

        System.out.println("*Resumo do aluguel de veiculo*");
        System.out.println("Veiculo: " + v.exibirDados);

        }
    }
}
