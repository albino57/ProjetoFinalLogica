public class Veiculo {
    // A primeira posição do vetor é o SAIR, isso foi feito para tornar automático
    // lá na Classe principal o IF que verifica o tipoVeiculo.
    String[] veiculos = { "S A I R", "Moto", "Carro", "Caminhonete" };
    protected byte modelo;
    protected String placa;
    protected byte hora;

    public Veiculo() {
    }

    public Veiculo(byte modelo, String placa) {
        this.modelo = modelo;
        this.placa = placa;
    }

    public float calcularValor(int horas){
        return 0f;
    }

    public static void mostraVagas(Veiculo[] veiculos){
        for (int i = 0; i < veiculos.length; i++) {
            if(veiculos[i].placa.equals("")){
                System.out.print(" 0");
            }
        }
    }

    public static byte buscarVeiculo(Veiculo[] veiculos, String placa){
        for (byte i = 0; i < veiculos.length; i++) {
            if(veiculos[i] != null && veiculos[i].getPlaca().equalsIgnoreCase(placa)){
                System.out.println("ACHEI O I="+i);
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
    public String[] getVeiculos() {
        return veiculos;
    }

    public byte getModelo() {
        return modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public short getHora() {
        return hora;
    }
}
