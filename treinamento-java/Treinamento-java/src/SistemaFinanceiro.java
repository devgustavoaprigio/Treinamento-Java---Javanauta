public class SistemaFinanceiro {
    public static void main (String[] args) {

        int quantidade_balas = 20;
        double precounitario = 3.98;

        double total = precounitario * quantidade_balas;

        double descontoAtacado = total * 0.9;

        int valorInteiro = (int) descontoAtacado;

        System.out.println("total de produtos: " + total);
        System.out.println("Total atacado com desconto: " + descontoAtacado);
        System.out.println("Valor inteiro: " + valorInteiro);


    }
}
