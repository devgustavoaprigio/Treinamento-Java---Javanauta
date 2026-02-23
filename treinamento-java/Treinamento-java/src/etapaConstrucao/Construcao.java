package etapaConstrucao;

public interface Construcao {

    //podemos ter metodos sem e com retorono
    void construir ();
    void pintar(String cor);

    //metodo para calcular custo de construcao
    int calcularCustoConstrucao(int custoPorMetro);
}

//em PlantaCasa escrevemos
//public class PlantaCasa implements Construcao {}
