import java.util.ArrayList;
import java.util.List;

public class EstudoArrayList {
    public static void main (String[] args){
        //para importar classe nativa use alt + enterm (javautil)
        List<String> listaDeCompras = new ArrayList<>();

        //isso adiciona algo a noss alista
        listaDeCompras.add("Mamao");
        listaDeCompras.add("Sabão em po");
        listaDeCompras.add("Macarraão");

        //adicionando mais um elemento depois de já feito a lista
        listaDeCompras.add(1, "Banana");



        // vamos agora iterar sobre nossa lista
        //for do tipo string que são as listas
        for(String item : listaDeCompras) {
            //nome da nossa lista "item"
            System.out.println(item);
        }

        //pra saber o que tem na lista de posicao 3
        String item = listaDeCompras.get(3);
        System.out.println("Na posiçaõ 3 eu tenho: " + item);
        System.out.println("########");


        //remover algo da lista
        listaDeCompras.remove("Sabão em po");

        //nova iteracao de array
        for(String item2 : listaDeCompras){
            System.out.println(item2);
        }

        //ver se a lista está vazia
        boolean eVazia = listaDeCompras.isEmpty();
        System.out.println("A lista está vazia? " + eVazia);
        System.out.println("#######");

        //taamnaho da nossa lista
        int tamanho = listaDeCompras.size();
        System.out.println("Qual o tamanho da lista? " + tamanho);
        System.out.println("#######");

        //verificar se um elemneto existe na lista
        boolean comtem = listaDeCompras.contains("Arroz");
        System.out.println("Contem arroz na lista? " + comtem);

        //limpar nossa lista - veja que é diferente e nao consegui colocar variavel
        //listaDeCompras.clear();
        System.out.println("a lista de compras está vazia agora? " + listaDeCompras.isEmpty());

        //para iterar podemos usar o forEach90
        // pega cada um dos produtos e imprime eles para mim
        //o listaDecompras.clear() deve estar com comnts para não apagar a lista
        listaDeCompras.forEach(produto -> System.out.println(produto));

    }




}
