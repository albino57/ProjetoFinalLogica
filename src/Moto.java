public class Moto extends Veiculo {

    public Moto(byte tipo, String modelo, String placa) {
        super(tipo, modelo, placa);
    }

    @Override
    public float calcularValor(byte horas){
        return 6.0f + (horas -1) * 3.0f;
    }
}
