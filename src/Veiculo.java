public class Veiculo {
    // A primeira posição do vetor é o SAIR, isso foi feito para tornar automático
    // lá na Classe principal o IF que verifica o tipoVeiculo.
    String[] veiculos = { "S A I R", "Moto", "Carro", "Caminhonete" };
    protected byte modelo;
    protected String placa;
    protected short hora;
    protected short minuto;

    public Veiculo() {
    }

    public Veiculo(byte modelo, String placa, short hora) {
        this.modelo = modelo;
        this.placa = placa;
        this.hora = hora;
    }

    public static void mostraVagas(Veiculo[] veiculos){
        for (int i = 0; i < veiculos.length; i++) {
            if(veiculos[i].placa.equals("")){
                System.out.print(" 0");
            }
        }
    }

    public void mostrarVeiculos(){
        System.out.printf("%s | %s | %d:%d", veiculos[modelo], placa, hora, minuto);
    }

}
