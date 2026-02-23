import java.util.HashMap;
import java.util.Map;

public class EstudoHasMap {
    public static void main (String[] args){

        HashMap<String, Double> notasAlunos = new HashMap<>();

        //veja que tem nome e double com virgula
        notasAlunos.put("Alice", 10.5);
        notasAlunos.put("Mateus", 8.0);
        notasAlunos.put("Maria", 9.0);


        //01 forma de fazer o for
       /* //uma forma de fazer o for
        for(String nome: notasAlunos.keySet()){
            double nota = notasAlunos.get(nome);
            System.out.println(nome + " : " + nota);
        }*/

        //02 forma de fazer o FOR
        for(Map.Entry<String, Double> nota : notasAlunos.entrySet()){
            String nome = nota.getKey();
            double valorNota = nota.getValue();
            System.out.println(nome + " : " + nota);
        }

        //pra pegar a nota da alice
        double nota = notasAlunos.get("Alice");
        System.out.println("A nota da Alice é " + nota);

        //pra saber quantas posicoes que temos nosso hash
        int tamanhoHash = notasAlunos.size();

        //remove nome e notas da Maria
        notasAlunos.remove("Maria");

    }
}
