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

    public Veiculo(byte modelo, String placa, short hora, short minuto) {
        this.modelo = modelo;
        this.placa = placa;
        this.hora = hora;
        this.minuto = minuto;
    }

    public void salvarVeiculo(byte modelo, String placa, short hora, short minuto){
        this.modelo = modelo;
        this.placa = placa;
        this.hora = hora;
        this.minuto = minuto;
    }

    public void mostrarVeiculos(){
        System.out.println(modelo + " " + placa + " " + hora + " " + minuto);
    }

    public void setVeiculos(String[] veiculos) {
        this.veiculos = veiculos;
    }

    public void setModelo(byte modelo) {
        this.modelo = modelo;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public void setHora(short hora) {
        this.hora = hora;
    }

    public void setMinuto(short minuto) {
        this.minuto = minuto;
    }

    
}
