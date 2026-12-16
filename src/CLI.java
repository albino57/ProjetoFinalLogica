import java.util.Scanner;

public class CLI extends Veiculo{
    Scanner scanner = new Scanner(System.in);
    protected Veiculo[] veiculos; // referência do vetor veiculos
    
    //Construtor.
    public CLI(Veiculo[] veiculos) {
        this.veiculos = veiculos;
    }

    // -------------- ↓ Métodos relacionados ao MENU ↓ -------------- //
    public void titulo() {
        System.out.println("--- E s t a c i o n a m e n t o   S E N A I ---");
        System.out.println();
    }

    public void digite(){
        System.out.print("\n | D i g i t e: ");
    }

    public void menu() {
        titulo();
        vagasLivres();
        System.out.println("1} Registrar Entrada");
        System.out.println("2} Registrar Saída");
        System.out.println("3} Listar Vagas");
        System.out.println("4} Buscar por Placa");
        System.out.println("5} Relatório do Dia");
        System.out.printf("\n0} %s", tipoVeiculos[0]);
        digite();
    }

    public void vagasLivres(){
        if(Veiculo.vagasLivres(veiculos) > 9){
            System.out.printf("\t\t\t\t     ║Vagas %d║\n", Veiculo.vagasLivres(veiculos));
        }else if(Veiculo.vagasLivres(veiculos) > 0){
            System.out.printf("\t\t\t\t     ║Vagas 0%d║\n", Veiculo.vagasLivres(veiculos));
        }else{
            System.out.print("\t\t\t\t   ║L o t a d o║\n");
        }
    }
// -------------- ↑ Métodos relacionados ao MENU ↑ -------------- //

// -------------- ↓ Métodos relacionados a ENTRADA/SAÍDA ↓ -------------- //
    public void entradaTipoVeiculo() {
        limparTela();
        titulo();
        System.out.println("Escolha o tipo de Veículo: ");
        System.out.printf("\n1} %s", tipoVeiculos[1]);
        System.out.printf("\n2} %s", tipoVeiculos[2]);
        System.out.printf("\n3} %s", tipoVeiculos[3]);
        digite();
    }
    public void entradaVeiculoERRO(String tipoVeiculo){
        System.out.printf("\nVeículo %s não existe. Digite o número correto do veículo existente.", tipoVeiculo);
    }

    public void entradaModelo(){
        limparTela();
        titulo();
        System.out.print("Digite o modelo do veículo (Palio): ");
    }
    public void entradaModeloERRO(String modelo){
        System.out.printf("\n Modelo %s é inválida. Digite o Modelo sem caracter especial e até 15 letras.", modelo);
    }

    public void entradaPlaca(){
        limparTela();
        titulo();
        System.out.print("Digite a placa do veículo (ABC1D23): ");
    }
    public void entradaPlacaERRO(String placa){
        System.out.printf("\n Placa %s é inválida. Digite a placa com 7 caracteres e sem espaço.", placa);
    }

    public void horaEntradaSaida(){
        limparTela();
        titulo();
        System.out.print("Digite a hora (0-23): ");
    }
    public void horaEntradaSaidaERRO(String hora){
        System.out.printf("\n Hora %s é inválida. A hora precisa ser de 0 até 23.", hora);
    }

    public void confirmarEntradaSaida(byte tipo, String modelo, String placa){
        System.out.printf("\n > %s %s de placa %s foi confirmada!", tipoVeiculos[tipo], modelo, placa);
    }

    public void pausa(Scanner scanner){
        System.out.print("\n\n > Precione ENTER para continuar.");
        scanner.nextLine();
    }

    public void semVagas(){
        limparTela();
        titulo();
        System.out.print(" > Estacionamento Lotado < ");
        pausa(scanner);
    }

    public void placaRepetida(String placa){
        limparTela();
        titulo();
        System.out.printf(" > Placa %s já está no estacionamento, digite outra placa. < ", placa);
        pausa(scanner);
    }

    public void estacionamentoVazio(){
        limparTela();
        titulo();
        System.out.print(" > Estacionamento está Vazio e NÃO é possível fazer buscas. < ");
        pausa(scanner);
    }
// -------------- ↑ Métodos relacionados a ENTRADA/SAÍDA ↑ -------------- //
// -------------- ↓ Métodos relacionados a SAÍDA ↓ -------------- //
    public void imprimirSaida(Veiculo[] veiculos, byte index, byte hora, float valor){
        limparTela();
        titulo();
        System.out.printf(" > %s %s | %d h | valor a pagar: R$ %.2f", veiculos[index].modelo, veiculos[index].placa, hora, valor);
        pausa(scanner);
    }
    public void imprimirSaidaERRO(String placa){
        limparTela();
        titulo();
        System.out.printf(" > Placa '%s' não foi encontrada", placa);
        pausa(scanner);
    }

    public void mostrarVeiculoPorPlaca(Veiculo[] veiculos, byte index){
        limparTela();
        titulo();
        System.out.printf("Veículo: %s", veiculos[index].modelo);
        System.out.printf("\nPlaca: %s", veiculos[index].placa);
        System.out.printf("\nVaga N: %s", index);
        pausa(scanner);
    }

    public void mostrarVeiculo(Veiculo[] veiculos, byte index){
        System.out.printf(" > Vaga %d | ", index);
        System.out.printf("%s | ", veiculos[index].getTipoNome());
        System.out.printf("%s | ", veiculos[index].getPlaca());
        System.out.printf("%s | ", veiculos[index].getModelo());
        System.out.println();
    }
    
    public void relatorioDia(float total, byte moto, byte carro, byte caminhonete, byte patio, byte livre){
        limparTela();
        titulo();
        System.out.println("=== Relatório do dia ===");
        System.out.printf("\nTotal arrecadado-----: R$ %.2f", total);
        System.out.printf("\nSaída de Motos-------: %d", moto);
        System.out.printf("\nSaída de Carros------: %d", carro);
        System.out.printf("\nSaída de Caminhonetes: %d", caminhonete);
        System.out.printf("\nVeículos no Pátio----: %d", patio);
        System.out.printf("\nVagas Livres---------: %d", livre);
        pausa(scanner);
    }
// -------------- ↑ Métodos relacionados a SAÍDA ↑ -------------- //


    public void limparTela() { //Método gerado por AI local Gemma 4 12B it qat
        try {
            // Verifica se o sistema operacional é Windows
            if (System.getProperty("os.name").toLowerCase().contains("win")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor(); // Comando para Windows
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor(); // Comando para Linux e macOS
            }
        } catch (Exception e) {
            System.out.println("Não foi possível limpar a tela: " + e.getMessage());
        }
    }
}
