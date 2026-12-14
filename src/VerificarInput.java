import java.util.Scanner;

public class VerificarInput {

    // Bloco de try catch construído com ajuda de modelo de AI de nuvem Google.
    public byte verificarTipoVeiculo(CLI cli, Scanner scan) {
        byte tipoVeiculo = -1;
        while (tipoVeiculo < 0 || tipoVeiculo > cli.veiculos.length) {
            try {
                tipoVeiculo = scan.nextByte();
                scan.nextLine();
                if (tipoVeiculo < 0 || tipoVeiculo > cli.veiculos.length) {
                    cli.entradaVeiculoERRO(String.valueOf(tipoVeiculo));
                    cli.digite();
                }
            } catch (java.util.InputMismatchException exception) {
                String entradaInvalida = scan.nextLine().trim();
                cli.entradaVeiculoERRO(entradaInvalida);
                cli.digite();
            }
        }
        return tipoVeiculo;
    }

    public String verificarEntradaPlaca(CLI cli, Scanner scan) {
        String placa = scan.nextLine().trim(); // trim remove espaços no inicio e no fim, caso digitado por acidente.
        while (placa.length() != 7 || placa.contains(" ")) {
            cli.entradaPlacaERRO(placa);
            cli.digite();
            placa = scan.nextLine().trim();
        }
        return placa;
    }

    public short verificarHora(CLI cli, Scanner scan) {
        Short hora = -1;
        while (hora < 0 || hora > 23) {
            try {
                hora = scan.nextShort();
                scan.nextLine();
                if (hora < 0 || hora > 23) { // Entra aqui se digitar o range numérico errado.
                    cli.horaEntradaSaidaERRO(String.valueOf(hora));
                    cli.digite();
                }
                // Entra aqui se digitar qualquer coisa diferente de números.
            } catch (java.util.InputMismatchException exception) {
                String entradaInvalida = scan.nextLine().trim();
                cli.horaEntradaSaidaERRO(entradaInvalida);
                cli.digite();
            }
        }
        return hora;
    }

/*    public short verificarMinuto(CLI cli, Scanner scan) {
        short minuto = -1;
        while (minuto < 0 || minuto > 59) {
            try {
                minuto = scan.nextShort();
                scan.nextLine();
                if (minuto < 0 || minuto > 59) {
                    cli.minutoEntradaSaidaERRO(String.valueOf(minuto));
                    cli.digite();
                }
            } catch (java.util.InputMismatchException exception) {
                String entradaInvalida = scan.nextLine().trim();
                cli.minutoEntradaSaidaERRO(entradaInvalida);
                cli.digite();
            }
        }
        return minuto;
        
    }*/
}
