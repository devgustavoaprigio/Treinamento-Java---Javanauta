public class Array {
    public static void main (String[] args){

        //Declaração de array forma 01
        int [] numeros = {10, 20, 30, 50, 1};

        //Declaração de array forma 02
        String [] frutas;
        frutas = new String[] {"Maca", "Morango", "abacaxi"};

        //declando com double
        double [] salarios = new double[5];
        salarios[4] = 500.00;
        salarios[1] = 200.00;
        salarios[0] = 150.00;
        salarios[2] = 25.00;
        salarios[3] = 100.00;

   /*     //podemos usar um loop para iterar sobre o array (iterar - passar sobre elementos)
        //salarios.length - significa iterar sobre o tamanho do nosso array
        for(int posicao = 0; posicao<salarios.length; posicao++){
            System.out.println(salarios[posicao]);

        }*/

        //outra forma que faz a mesma coisa
        for (double salario : salarios){
            System.out.println(salario);
        }

        //aqui você pode reescrever o valor - o salarios[2] estava com 25.00
        salarios[2] = 250.00;
        System.out.println(salarios[2]);

    }
}
