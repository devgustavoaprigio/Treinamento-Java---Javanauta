public class DoWhile {
    public static void main (String[] args){

        // contador começando no 0
        int contador = 0;

        do {
            System.out.println("Contador do do-while: " + contador);
            //contador++ é contar e acrescentar mais 1
            contador++;

            //em do-while para funcionar foi colocado <=5 diferente do "while" que foi >=5
        }while (contador <= 5);
    }
}
