// Declara uma classe pública chamada ConversaoTipos
public class ConversaoTipos {

    //Método principal - ponto de entrada do programa Java
    public static void main (String[] args) {

        // --- CONVERSÃO IMPLÍCITA (AUTOMÁTICA) ---
        // O Java permite converter automaticamente um tipo menor (int)
        // para um tipo maior (double), sem precisar de casting.
        int numero = 10;
        double d = numero; // int → double (ex: 10 vira 10.0)

        // --- CONVERSÃO EXPLÍCITA (MANUAL) ---
        // Aqui é o contrário: converter de double para int pode causar perda de dados.
        // Por isso, precisamos usar o casting (int) antes da variável.
        double d2 = 10.5;
        int int2 = (int) d2; // double → int (resultado: 10)

        // --- CONVERSÃO DE NÚMERO PARA STRING ---
        // O método toString() converte o número para texto.
        Integer numeroInteger = 10;
        String numeroString = numeroInteger.toString(); // "10"

        Double numeroDouble = 10.50;
        String numeroString2 = numeroDouble.toString(); // "10.5"

        // --- CONVERSÃO DE STRING PARA NÚMERO ---
        // Aqui, o texto "1234" é convertido para número inteiro.
        String numeroStringDois = "1234";
        Integer numeroConvertido = Integer.parseInt(numeroStringDois); // 1234

        // --- SAÍDAS NO CONSOLE ---
        System.out.println(d); // Exibe 10.0
        System.out.println(d2); // Exibe 10.5
        System.out.println(numeroInteger + " " + numeroInteger); // Exibe "10 10"
        System.out.println(numeroStringDois + " " + numeroInteger); // Exibe "1234 10"
        System.out.println(numeroDouble); // Exibe 10.5
    }
}
