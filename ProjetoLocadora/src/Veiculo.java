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

}
