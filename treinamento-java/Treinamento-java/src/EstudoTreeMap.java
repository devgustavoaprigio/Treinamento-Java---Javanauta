import java.util.Map;
import java.util.TreeMap;

public class EstudoTreeMap {
    public static void main(String[] argsg) {
        TreeMap<String, Double> notasAlunos = new TreeMap<>();
        //veja que tem nome e double com virgula
        notasAlunos.put("Alice", 10.5);
        notasAlunos.put("Mateus", 8.0);
        notasAlunos.put("Maria", 9.0);


        //02 forma de fazer o FOR
        for (
                Map.Entry<String, Double> nota : notasAlunos.entrySet()) {
            String nome = nota.getKey();
            double valorNota = nota.getValue();
            System.out.println(nome + " : " + nota);
        }

        //Veja que todos os elementos anteriores, como notas e for é igual ao HashMap
        //Porém o notasAluno.firstKey() e lasKey tem somente no TreeMap
        System.out.println("primeira cahve: " + notasAlunos.firstKey());
        System.out.println("Ultima chave " + notasAlunos.lastKey());
    }
}
