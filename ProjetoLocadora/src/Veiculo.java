// Sistema de veiculos - 4 pilares da POO em java
// Uma locadora de veiculos precisa calcular o valor da diaria
// Diferentes tipos de veiculos(Carro e moto)

// Pilar 1 - Abstração
// Método calcularDiaria()
// Abstrato pois cada veiculo tera seu valor
abstract class Veiculo {
    //Atributos
    private String marca;
    private String modelo;
    private int ano;
    private String placa;
    private double precoBase;

    // Construtor da classe
    public Veiculo (String marca, String modelo, int ano, String placa, double precoBase){
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.placa = placa;
        this.precoBase = precoBase;

    }

    // Método abstrato - Cada
    public abstract double calcularDiaria();

    public String getMarca (){
        return marca;
    }
    public String getModelo (){
        return modelo;
    }
    public int getAno (){
        return ano;
    }
    public String getplaca (){
        return placa;
    }
    public double getPrecoBase () {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        if(precoBase < 0) {
            System.out.println("O preço não pode ser negativo.");
        }
        this.precoBase = precoBase;
    }
    public String toString (){
        return marca + "" + modelo + " (" + ano + ") ";
    }
    abstract class Carro extends Veiculo {
        private int quantidadePortas;

        public Carro (String marca, String modelo, int ano, String placa, double precoBase, int quantidadePortas){
            super(marca, modelo, ano, placa, precoBase);
            this.quantidadePortas = quantidadePortas;
        }

    }

}
