public class Carro extends Veiculo{

    public Carro(byte tipo, String modelo, String placa) {
        super(tipo, modelo, placa);
    }
    
    @Override
    public float calcularValor(byte horas){
        return 10f + (horas - 1) * 5f;
    }
}
