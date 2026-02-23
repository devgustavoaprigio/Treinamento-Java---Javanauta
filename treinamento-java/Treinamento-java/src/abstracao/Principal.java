package abstracao;

public class Principal {
    public static void main (String[] args){
        Funcionario joao = new Funcionario("Rua das flores", "São Paulo", "2538", "SP ",
                                           "45244-852", "Gustavo Aprigio", "400012254", "Vendedor");
        Cliente joana = new Cliente("Rua das rosas", "Rio de Janeiro", "RJ ", " 14403-333",
                                     "Joana Almeida");

        System.out.println(joao);
        joao.mostrarEndereco();
        System.out.println(joana);
        joana.mostrarEndereco();
    }
}
