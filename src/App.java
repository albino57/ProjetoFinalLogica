/*A Classe App representa a Classe Estacionamento do requisito*/

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        byte vagasEstacionamento = 10, opcao, index, horaVeiculo, tipo, saidaMoto=0, saidaCarro=0, saidaCaminhonete=0;
        float totalArrecadado=0f;
        String placaVeiculo, modelo, tipoNome="";
        Scanner scan = new Scanner(System.in);
        Veiculo[] veiculos = new Veiculo[vagasEstacionamento];
        CLI cli = new CLI(veiculos);
        VerificarInput verificar = new VerificarInput();

        do {
            cli.menu();
            opcao = scan.nextByte();
            scan.nextLine();
            
            switch (opcao) {
                //Registrar Entrada
                case 1:
                    
                    index = Veiculo.posicaoLivre(veiculos);
                    if(index == -1){
                        cli.semVagas();
                    }else{
                        cli.entradaTipoVeiculo();
                        tipo = verificar.verificarTipo(cli, scan);
                        if(tipo == 1) tipoNome = "Moto";
                        else if(tipo == 2) tipoNome = "Carro";
                        else if(tipo == 3) tipoNome = "Caminhonete";

                        cli.entradaModelo();
                        modelo = verificar.verificarModelo(cli, scan);

                        cli.entradaPlaca();
                        placaVeiculo = verificar.verificarPlaca(cli, scan);

                        boolean repetida = verificar.verificarPlacaRepetida(cli, placaVeiculo, veiculos);

                        if(repetida == false){
                            //Um tipo de seletor para criador o objeto da classe certa.
                            if(tipo == 1){
                                veiculos[index] = new Moto(tipo, modelo, placaVeiculo, tipoNome);
                            }else if(tipo == 2){
                                veiculos[index] = new Carro(tipo, modelo, placaVeiculo, tipoNome);
                            }else if(tipo == 3){
                                veiculos[index] = new Caminhonete(tipo, modelo, placaVeiculo, tipoNome);
                            }

                            cli.confirmarEntradaSaida(tipo, modelo, placaVeiculo);
                            cli.pausa(scan);
                            cli.limparTela();
                        }
                    }
                    break;

                //Registrar Saída
                case 2:
                    //Encontra a placa
                    if(Veiculo.vagasLivres(veiculos) == veiculos.length){
                        cli.estacionamentoVazio();
                    }else{
                        cli.entradaPlaca();
                        placaVeiculo = verificar.verificarPlaca(cli, scan);
                        index = Veiculo.buscarVeiculo(veiculos, placaVeiculo);
                        
                        if(index == -1){
                            cli.imprimirSaidaERRO(placaVeiculo);
                        }else{
                            //Faz o calculo do estacionamento
                            cli.horaEntradaSaida();
                            horaVeiculo = verificar.verificarHora(cli, scan);
                            float valorPagar = veiculos[index].calcularValor(horaVeiculo);
                            
                            //Bloco de lógica do acumulo do dia, usa muito no case 5 de 'Relatório do Dia'
                            totalArrecadado += valorPagar;
                            
                            if(veiculos[index].getTipoNome().equals("Moto")){
                                saidaMoto++;
                            }else if(veiculos[index].getTipoNome().equals("Carro")){
                                saidaCarro++;
                            }else if(veiculos[index].getTipoNome().equals("Caminhonete")){
                                saidaCaminhonete++;
                            }
                            
                            cli.imprimirSaida(veiculos, index, horaVeiculo, valorPagar);
                            
                            veiculos[index] = null;
                        }
                    }

                    break;
                
                //Listar Vagas
                case 3:
                    if(Veiculo.vagasLivres(veiculos) == veiculos.length){
                        cli.estacionamentoVazio();
                    }else{
                        cli.limparTela();
                        cli.titulo();
                        for (byte i = 0; i < veiculos.length; i++) {
                            if(veiculos[i] != null){
                                cli.mostrarVeiculo(veiculos, i);
                            }
                        }
                        cli.pausa(scan);
                    }
                    break;

                //Buscar por Placa
                case 4:
                    if(Veiculo.vagasLivres(veiculos) == veiculos.length){
                        cli.estacionamentoVazio();
                    }else{
                        cli.entradaPlaca();
                        placaVeiculo = verificar.verificarPlaca(cli, scan);
                        index = Veiculo.buscarVeiculo(veiculos, placaVeiculo);

                        cli.mostrarVeiculoPorPlaca(veiculos, index);
                    }
                    break;
                //Relatório do Dia
                case 5:
                        byte patioQTD = 0, livreQTD = 0;
                        patioQTD = (byte) veiculos.length;
                        //Aqui faz a conta do tamanho do vetor - vagas livres.
                        patioQTD -= Veiculo.vagasLivres(veiculos); 
                        livreQTD = Veiculo.vagasLivres(veiculos);
                        cli.relatorioDia(totalArrecadado, saidaMoto, saidaCarro, saidaCaminhonete, patioQTD, livreQTD);
                    break;
                
                case 0:
                    break;

                default:
                    System.out.println("Opção inválida");
                    //cli.limparTela();
                    break;

            }
        } while (opcao != 0);
        scan.close();
    }
}
