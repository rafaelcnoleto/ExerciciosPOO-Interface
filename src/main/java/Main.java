import ex4.Veiculo;
import ex4.Carro;
import ex4.Moto;
import ex4.Bicicleta;

public class Main {

    public static void main(String[] args) {
        // Cria o vetor de veículos
        Veiculo[] veiculos = { new Carro(), new Moto(), new Bicicleta() };

        // Percorre o vetor chamando mover() de cada veículo
        for (Veiculo v : veiculos) {
            v.mover();
        }
    }
}
