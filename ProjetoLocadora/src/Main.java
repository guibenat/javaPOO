import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Carro carro1 = new Carro("Porshe", "Cayenne", 2025, "ssk-2222", 2350, 2);
        System.out.println(carro1);

        Moto moto1 = new Moto("Yamaha", "Shineray", 2010, "csk-3029", 450.0, 400);
        System.out.println(moto1);

        Locadora locadora = new Locadora();
        locadora.adicionarVeiculo(carro1);

        locadora.listarVeiculo();

        int tamanho = locadora.getFrota().size();

        Scanner sc = new Scanner(System.in);

        System.out.printf("Escolha o veiculo (1 a" + tamanho + "): ");
        int veiculoSelecionado = sc.nextInt();

        System.out.println("Quantos dias você deseja ficar com o veiculo?");
        int dias = sc.nextInt();

        locadora.aluguelVeiculo(dias, veiculoSelecionado);

    }
}