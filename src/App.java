/*A Classe App representa a Classe Estacionamento do requisito*/

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        byte vagasEstacionamento = 10, opcao;
        Scanner scan = new Scanner(System.in);
        Veiculo[] veiculos = new Veiculo[vagasEstacionamento];
        CLI cli = new CLI();
        VerificarInput verificar = new VerificarInput();

        do {
            cli.menu();
            opcao = scan.nextByte();
            switch (opcao) {
                //Registrar Entrada
                case 1:
                    cli.entradaVeiculo();
                    byte modelo = verificar.verificarTipoVeiculo(cli, scan);

                    cli.entradaPlaca();
                    String placaVeiculo = verificar.verificarEntradaPlaca(cli, scan);

                    cli.horaEntradaSaida();
                    short horaVeiculo = verificar.verificarHora(cli, scan);

                    //cli.minutoEntradaSaida();
                    //short minutoVeiculo = verificar.verificarMinuto(cli, scan);

                    veiculos[0] = new Veiculo(modelo, placaVeiculo, horaVeiculo);
                    break;

                //Registrar Saída
                case 2:

                    break;
                
                //Listar Vagas
                case 3:

                    break;
                //Buscar por Placa
                case 4:
                    
                    break;
                //Relatório do Dia
                case 5:
                    
                    break;
                
                case 0:
                    return;

                default:
                    System.out.println("Opção inválida");
                    //cli.limparTela();
                    break;

            }
        } while (opcao != 0);
        scan.close();
    }
}
