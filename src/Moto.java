public class Moto extends Veiculo {

    public Moto(byte modelo, String placa) {
        super(modelo, placa);
    }

    @Override
    public float calcularValor(int horas){
        return 6.0f + (horas -1) * 3.0f;
    }
}
