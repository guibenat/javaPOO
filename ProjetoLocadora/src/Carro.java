public class Carro extends Veiculo {
    private int quantidadePortas;

    public Carro (String marca, String modelo, int ano, String placa, double precoBase, int quantidadePortas){
        super(marca, modelo, ano, placa, precoBase);
        this.quantidadePortas = quantidadePortas;
    }

    public int getQuantidadePortas() {
        return quantidadePortas;
    }

    @Override
    public double calcularDiaria(){
        //carro com 4 portas terá acréscimo de 20%
        if(quantidadePortas >= 4){
            return getPrecoBase() * 1.20;
        }

        return getPrecoBase();
}
    public String toString(){
        //Mano, tu acessa usando o SUPER, porque ele acessa também MÉTODOS
        return super.toString() + " QUANTIDADE PORTA: " + quantidadePortas;
    }

}
