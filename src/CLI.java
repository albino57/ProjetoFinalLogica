public class CLI extends Veiculo{
    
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
        System.out.println("1} Registrar Entrada");
        System.out.println("2} Registrar Saída");
        System.out.println("3} Listar Vagas");
        System.out.println("4} Buscar por Placa");
        System.out.println("5} Relatório do Dia");
        System.out.printf("\n0} %s", veiculos[0]);
        digite();
    }
// -------------- ↑ Métodos relacionados ao MENU ↑ -------------- //

// -------------- ↓ Métodos relacionados a ENTRADA/SAÍDA ↓ -------------- //
    public void entradaVeiculo() {
        limparTela();
        titulo();
        System.out.println("Escolha o tipo de Veículo: ");
        System.out.printf("\n1} %s", veiculos[1]);
        System.out.printf("\n2} %s", veiculos[2]);
        System.out.printf("\n3} %s", veiculos[3]);
        digite();
    }
    public void entradaVeiculoERRO(String tipoVeiculo){
        System.out.printf("\nVeículo %s não existe. Digite o número correto do veículo existente.", tipoVeiculo);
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

    public void minutoEntradaSaida(){
        limparTela();
        titulo();
        System.out.print("Digite o minuto (0-59): ");
    }
    public void minutoEntradaSaidaERRO(String minuto){
        System.out.printf("\n Minuto %s é inválido. O minuto precisa ser de 0 até 59.", minuto);
    }

    public void confirmarEntradaSaida(String palavra, String veiculo, short hora, short minuto){
        System.out.printf("%s do veículo %s Confirmada às %d:%d", palavra, veiculo, hora, minuto);
    }
// -------------- ↑ Métodos relacionados a ENTRADA/SAÍDA ↑ -------------- //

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
