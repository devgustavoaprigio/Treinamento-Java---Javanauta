public class CondicionaiTernario {
    public static void main (String[] args){

        boolean temDinheiro = true;
        boolean temCartao = false;

        //esse é o forma if e else simplicado  Se (if ?) tem dinheiro pede um ifood
        //                                     , Senao (else :) "não pede nada, está duro!"
        String mensagem = (temDinheiro) ? "Pede um ifood" : "Não pede nada, está duro!";

        //ano esquecça de colocar a linha abaixo para aparecer msg
        System.out.println(mensagem);
    }
}

//resumo em doc :https://docs.google.com/document/d/1wQzWthSi07iTLfy9wb3DUqOiLV0XM01w2tC6hJEsTpo/edit?tab=t.0
