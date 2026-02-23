package etapaConstrucao;

public class Casa {
    protected static void main (String[] args) {

        // Criando o objeto (criando nossa casa)
        PlantaCasa casa = new PlantaCasa();

        //Iniciando os atributos (variaveis) (caracteristicas)
        casa.numeroBanheiros = 2;
        casa.numeroQuartos = 3;
        casa.metragem = 70;
        casa.material = "Tijolo";
        casa.cor = "Cinza";



        casa.construir();
        casa.pintar();

    }
}
