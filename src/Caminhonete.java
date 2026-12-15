public class Caminhonete extends Veiculo{

    public Caminhonete(byte tipo, String modelo, String placa, String tipoNome) {
        super(tipo, modelo, placa, tipoNome);
    }

    @Override
    public float calcularValor(byte horas){
        return 15 + (horas -1) * 7;
    }
}
