public class Main {
    public static void main(String[] args) {


        Carro carro1 = new Carro("Porshe", "Cayenne", 2025, "ssk-2222", 2350, 2);
        System.out.println(carro1);

        Moto moto1 = new Moto("Yamaha", "Shineray", 2010, "csk-3029", 450.0, 400);
        System.out.println(moto1);

        Locadora locadora = new Locadora();

        locadora.adicionarVeiculo(carro1);

        locadora.listarVeiculo();

        int tamanho =

    }
}