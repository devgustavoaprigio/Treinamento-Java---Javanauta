public class OperadoresAritmedicos {
    public static void main (String[] args){
        double arroz = 17.80;
        double pao = 10.50;
        double queijo = 7.00;
        double acucar = 5.00;
        double desconto = 5.00;
        int totalDeDias = 30;

        double valorTotal = pao + queijo + acucar + arroz;

        double valorTotalComDesconto = valorTotal - desconto;
        double valorTotalDivido = valorTotalComDesconto / 2;
        double valorTotalMensal = valorTotalComDesconto * totalDeDias;

        System.out.println("Valor total é: R$ " + valorTotal);
        System.out.println("Valor total com desconto: R$ " + valorTotalComDesconto);
        System.out.println("Valor total dividdo: R$ " + valorTotalDivido);
        System.out.println("Valor total Mensal: R$ " + valorTotalMensal);
    }
}
