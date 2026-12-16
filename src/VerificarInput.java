import java.util.Scanner;

public class VerificarInput {

    // Bloco de try catch construído com ajuda de modelo de AI de nuvem Google.
    public byte verificarTipo(CLI cli, Scanner scan) {
        byte tipo = -1;
        while (tipo < 0 || tipo > cli.veiculos.length) {
            try {
                tipo = scan.nextByte();
                scan.nextLine();
                if (tipo < 0 || tipo > cli.veiculos.length) {
                    cli.entradaVeiculoERRO(String.valueOf(tipo));
                    cli.digite();
                }
            } catch (java.util.InputMismatchException exception) {
                String entradaInvalida = scan.nextLine().trim();
                cli.entradaVeiculoERRO(entradaInvalida);
                cli.digite();
            }
        }
        return tipo;
    }

    public String verificarModelo(CLI cli, Scanner scan) {
        String modelo = scan.nextLine().trim().replaceAll("\\s+", " "); //Sugestão (replaceAll) de modelo AI de nuvem Google.
        while (!modelo.matches("[a-zA-ZÀ-ÿ0-9 ]{1,15}")) {
            cli.entradaModeloERRO(modelo);
            cli.digite();
            modelo = scan.nextLine().trim();
        }
        return modelo;
    }

    public String verificarPlaca(CLI cli, Scanner scan) {
        String placa = scan.nextLine().trim(); // trim remove espaços no inicio e no fim, caso digitado por acidente.
        while (placa.length() != 7 || placa.contains(" ")) {
            cli.entradaPlacaERRO(placa);
            cli.digite();
            placa = scan.nextLine().trim();
        }
        return placa.toUpperCase();
    }

    public boolean verificarPlacaRepetida(CLI cli, String placa, Veiculo[] veiculos){
        for (int i = 0; i < veiculos.length; i++) {
            if(veiculos[i] != null && veiculos[i].placa.equals(placa)){
                cli.placaRepetida(placa);
                return true;
            }
        }
        return false;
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
