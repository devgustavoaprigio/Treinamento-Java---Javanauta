public class MinhaCNH {
    public static void main (String[] args){

        String nome1 = "Gustavo";
        String nome2 = "Pedro";
        int idade1 = 37;
        int idade2 = 17;

        boolean temCNH = true;

        if (idade1 >= 18 && temCNH){
            System.out.println("Pode dirigir");
        } else {
            System.out.println("Nao pode dirigir");
        }

    }

}
