/**
 * CLASSE: TrabalhandoComStrings
 * OBJETIVO: Demonstrar operações básicas com Strings em Java
 */
public class TrabalhandoComStrings {

    /**
     * MÉTODO PRINCIPAL
     * Ponto de entrada da aplicação Java
     */
    public static void main(String[] args) {

        // DECLARAÇÃO E INICIALIZAÇÃO DE STRINGS
        // ====================================
        String nome = "Gustavo";          // String literal - criada no String Pool
        String nomeDois = "Jose";         // Outra String literal
        String sobrenome = " Aprigio";    // String com espaço no início
        String nomecompleto = nome.concat(sobrenome); // Concatenação usando método concat()

        // OPERAÇÕES COM STRINGS
        // =====================
        int tamanhoString = nome.length();        // Obtém o número de caracteres da String
        boolean saoIguais = nome.equals(nomeDois); // Compara o CONTEÚDO das Strings (case sensitive)

        // SAÍDA DE DADOS - OPERAÇÕES COMUNS
        // =================================
        // Converte para MAIÚSCULAS
        System.out.println("Olá " + nome.toUpperCase() + " seu nome em letra maiuscula");
        // Converte para minúsculas
        System.out.println("Olá " + nome.toLowerCase() + " seu nome em letra minuscula");
        // Exibe tamanho da String
        System.out.println("Olá " + nome + " seu nome tem " + tamanhoString + " caracteres");
        // Exibe resultado da comparação
        System.out.println("Os nomes são iguais: " + saoIguais);
        // Exibe nome concatenado
        System.out.println("O nome completo: " + nomecompleto);


    }
}