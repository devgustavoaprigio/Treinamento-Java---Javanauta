public class EstruturaIfElse {
    public static void main (String[] args) {

        /*int idade = 30;

        // If (se) idade for mairo de 18
        if (idade >= 18){
            System.out.println("Você é maior de idade");
        } //Else (senão) você é menor de idade
        else {
            System.out.println(("Você é menor de idade"));
        }
    */


        //pra comentar tudo selecione e  use o atalho Ctrl + Shift + / (para Windows/Linux)

        /*boolean estaChovendo = true;

        // se não está chovendo - ! significa "nao está"
        if (!estaChovendo) {
            System.out.println("vamos sair para passear");
        } else {
            System.out.println("Vamos ficar em casa");
        }*/

        //teste usando true e false para ver as condicionais diferentes
        boolean temDinheiro = true;
        boolean temCartao = false;

        if (temDinheiro && temCartao){
            System.out.println("Pede um Ifood e um Zé deliveri");
        }
        else if (temDinheiro || temCartao){
            System.out.println("Pede um ifood");
        }
        else {
            System.out.println("Não pede nada, tá duro!");
        }

    }
}

// anotações está em doc: https://docs.google.com/document/d/1mKCSq8e7__4cuDIywlnNFyNlPCHxRjN1sYVkAnCgwMI/edit?tab=t.0
