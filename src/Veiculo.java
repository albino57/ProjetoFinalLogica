public class Veiculo {
    // A primeira posição do vetor é o SAIR, isso foi feito para tornar automático
    // lá na Classe principal o IF que verifica o tipoVeiculo.
    String[] tipoVeiculos = { "S A I R", "Moto", "Carro", "Caminhonete" };
    protected byte tipo;
    protected String tipoNome;
    protected String modelo;
    protected String placa;
    protected byte hora;

    public Veiculo() {
    }

    public Veiculo(byte tipo, String modelo, String placa, String tipoNome) {
        this.tipo = tipo;
        this.modelo = modelo;
        this.placa = placa;
        this.tipoNome = tipoNome;
    }

    public float calcularValor(byte horas){
        return 0f;
    }

    public static byte vagasLivres(Veiculo[] veiculos){
        byte vagas = 0;
        for (int i = 0; i < veiculos.length; i++) {
            if(veiculos[i] == null){
                vagas++;
            }
        }
        return vagas;
    }

    public static byte buscarVeiculo(Veiculo[] veiculos, String placa){
        for (byte i = 0; i < veiculos.length; i++) {
            if(veiculos[i] != null && veiculos[i].getPlaca().equalsIgnoreCase(placa)){
                return i;
            }
        }
        return -1;
    }

    public static byte posicaoLivre(Veiculo[] vaga){
        for (byte i = 0; i < vaga.length; i++) {
            if(vaga[i] == null){
                return i;
            }
        }
        return -1;
    }

    // ↓ G E T T E R S ↓
    public String[] getTipoVeiculos(byte i) {
        return tipoVeiculos;
    }

    public byte getTipo() {
        return tipo;
    }

    public String getPlaca() {
        return placa;
    }

    public short getHora() {
        return hora;
    }

    public String getModelo() {
        return modelo;
    }

    public String getTipoNome() {
        return tipoNome;
    }
    
}
