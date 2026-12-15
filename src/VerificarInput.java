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

    public byte verificarHora(CLI cli, Scanner scan) {
        byte hora = -1;
        while (hora < 0 || hora > 23) {
            try {
                hora = scan.nextByte();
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
}
