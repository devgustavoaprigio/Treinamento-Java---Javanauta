package etapaConstrucao;

public class PlantaCasa implements Construcao{
        public int metragem;
        public int numeroQuartos;
        public int numeroBanheiros;
        public String cor;
        public String material;

        public void construir () {

            System.out.println(("A casa foi contruida, as caracteristicas são: "));
            System.out.println("Metragem " + metragem);
            System.out.println("Numero de Quartos " + numeroQuartos);
            System.out.println("Numero de banheiros " + numeroBanheiros);
            System.out.println("Material " + material);
        }

        //@verride = é um metodo de anotação falando que vem de uma interface
    //torna o codigo mais legivel
    @Override
    public void pintar(String cor) {

    }

    //aparece o metodo para implemntar calcularCustoConstrucao
    //mas aqui abaixo estava em return 0 e tivemos que escreve o que fazer.
    @Override
    public int calcularCustoConstrucao(int custoPorMetro) {
        return metragem + custoPorMetro;
    }

    public void pintar(){
            System.out.println("A casa foi pintada de: " + cor);
        }

        public int somarMetragem(){
            return metragem * numeroBanheiros + numeroQuartos;
        }

        public void alterarCarateristicas(int metros, int quartos, int banheiro, String mat){
            metragem = metros;
            numeroQuartos = quartos;
            numeroBanheiros = banheiro;
            material= mat;
            construir();
        }

        public void mudarCorParede(String novaCor){
            cor = novaCor;
            pintar();
        }
        public static void main (String[] args) {
            // Criando o objeto (criando nossa casa)
            PlantaCasa casa = new PlantaCasa();

            //Iniciando os atributos (variaveis) (caracteristicas)
            casa.numeroBanheiros = 2;
            casa.numeroQuartos = 3;
            casa.metragem = 70;
            casa.material = "Tijolo";
            casa.cor = "Cinza";


            //Chamada da função metodo (uma ordem)
            casa.construir();
            casa.pintar();

            casa.mudarCorParede("Branco");

            //veio daqui a mudança = public void alterarCarateristicas(String metros, int quartos, int banheiro, String mat)
            casa.alterarCarateristicas(100, 2, 2, "Madeira");

            int resultado = casa.somarMetragem();
            System.out.println(resultado);


            //criando objeto da casa do vizinho
            PlantaCasa casaVizinho = new PlantaCasa();
            casaVizinho.metragem = 200;
            casaVizinho.material = "Alvenaria";
            casaVizinho.numeroBanheiros = 1;
            casaVizinho.numeroQuartos = 1;
            casaVizinho.cor = "Amarela";

            //output - amarelo
            casaVizinho.construir();
            casaVizinho.pintar();
        }
}
