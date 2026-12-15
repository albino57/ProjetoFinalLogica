public class Carro extends Veiculo{
    
    public Carro(byte tipo, String modelo, String placa, String tipoNome) {
        super(tipo, modelo, placa, tipoNome);
    }

    @Override
    public float calcularValor(byte horas){
        return 10f + (horas - 1) * 5f;
    }
}
