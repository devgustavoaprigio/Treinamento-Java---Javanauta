package contabancaria;

public class ContaBancaria {
    //atrbutos privados

    private String titular;
    private double saldo;

    //Getter e Setter - Métodos padrões para acessar e modificar os atributos
    //metodo para obter o titular
    public String getTitular(){
        return titular;
    }

    //metodo para modificar o titular
    public void setTitular(String novotitular){
        this.titular=novotitular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    // construtor - com atributos
    public ContaBancaria(String titular, double saldo){
        this.titular = titular;
        this.saldo = saldo;
    }
    //Construtor que inicializa
    public ContaBancaria(String titular) {
        this.titular = titular;
        this.saldo = 0;
    }
}
