import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Set<String> moedasPermitidas = new HashSet<>();
        moedasPermitidas.add("USD");
        moedasPermitidas.add("BRL");
        moedasPermitidas.add("EUR");
        moedasPermitidas.add("GBP");
        moedasPermitidas.add("JPY");
        moedasPermitidas.add("CAD");

        Consulta apiClient = new Consulta();

        boolean continuar = true;
        while (continuar) {
            System.out.println("\n=== Conversor de Moedas ===");
            System.out.println("Opções disponíveis:");
            for (String moeda : moedasPermitidas) {
                System.out.println("- " + moeda);
            }

            System.out.print("\nDigite a moeda de origem: ");
            String origem = sc.nextLine().toUpperCase();
            if (!moedasPermitidas.contains(origem)) {
                System.out.println("Moeda inválida!");
                continue;
            }

            System.out.print("Digite a moeda de destino: ");
            String destino = sc.nextLine().toUpperCase();
            if (!moedasPermitidas.contains(destino)) {
                System.out.println("Moeda inválida!");
                continue;
            }

            System.out.print("Digite o valor: ");
            double valor = sc.nextDouble();
            sc.nextLine();

            try {
                double convertido = apiClient.converterMoeda(origem, destino, valor);
                System.out.println(valor + " " + origem + " = " + convertido + " " + destino);
            } catch (Exception e) {
                System.out.println("Erro ao consultar API: " + e.getMessage());
            }

            System.out.print("\nDeseja fazer outra conversão? (s/n): ");
            String resposta = sc.nextLine().toLowerCase();
            if (!resposta.equals("s")) {
                continuar = false;
            }
        }

        System.out.println("Programa encerrado. Obrigado por usar o conversor!");
    }
}