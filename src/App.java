/*A Classe App representa a Classe Estacionamento do requisito*/

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        byte vagasEstacionamento = 10, opcao, index, horaVeiculo;
        String placaVeiculo;
        Scanner scan = new Scanner(System.in);
        Veiculo[] veiculos = new Veiculo[vagasEstacionamento];
        CLI cli = new CLI();
        VerificarInput verificar = new VerificarInput();

        do {
            cli.menu();
            opcao = scan.nextByte();
            scan.nextLine();

            switch (opcao) {
                //Registrar Entrada
                case 1:
                    cli.entradaVeiculo();
                    byte modelo = verificar.verificarTipoVeiculo(cli, scan);

                    cli.entradaPlaca();
                    placaVeiculo = verificar.verificarEntradaPlaca(cli, scan);

                    index = Veiculo.posicaoLivre(veiculos);
                    veiculos[index] = new Moto(modelo, placaVeiculo);

                    cli.confirmarEntradaSaida(modelo, placaVeiculo);
                    cli.pausa(scan);
                    cli.limparTela();

                    break;

                //Registrar Saída
                case 2:
                    //Encontra a placa
                    cli.entradaPlaca();
                    placaVeiculo = verificar.verificarEntradaPlaca(cli, scan);
                    index = Veiculo.buscarVeiculo(veiculos, placaVeiculo);
                    
                    if(index == -1){
                        cli.imprimirSaidaERRO(placaVeiculo);
                    }else{
                        //Faz o calculo do estacionamento
                        cli.horaEntradaSaida();
                        horaVeiculo = verificar.verificarHora(cli, scan);
                        float valorPagar = veiculos[index].calcularValor(horaVeiculo);

                        cli.imprimirSaida(veiculos, index, horaVeiculo, valorPagar);
                    }
                    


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
