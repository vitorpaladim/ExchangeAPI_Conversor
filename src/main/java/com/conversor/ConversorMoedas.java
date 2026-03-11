package com.conversor;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ConversorMoedas {

    private static final String API_KEY = "d33b4434c6e12095f3cbd661";
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        exibirBoasVindas();

        boolean continuar = true;
        while (continuar) {
            exibirMenu();
            int opcao = lerOpcao();

            if (opcao == 0) {
                System.out.println("\n👋 Encerrando o Conversor de Moedas. Até logo!");
                break;
            }

            String[] moedas = obterMoedasDaOpcao(opcao);
            if (moedas == null) {
                System.out.println("❌ Opção inválida! Por favor, escolha uma opção entre 1 e 8.\n");
                continue;
            }

            String moedaOrigem = moedas[0];
            String moedaDestino = moedas[1];

            System.out.printf("\n💱 Conversão: %s → %s%n", moedaOrigem, moedaDestino);
            System.out.printf("Digite o valor em %s: ", moedaOrigem);

            double valor = lerValor();
            if (valor < 0) {
                System.out.println("❌ Valor inválido! Digite um número positivo.\n");
                continue;
            }

            System.out.println("\n⏳ Buscando cotação atualizada...");

            try {
                ExchangeRateService service = new ExchangeRateService(API_KEY);
                double taxa = service.obterTaxa(moedaOrigem, moedaDestino);
                double resultado = valor * taxa;

                exibirResultado(valor, moedaOrigem, resultado, moedaDestino, taxa);

            } catch (Exception e) {
                System.out.println("❌ Erro ao consultar a API: " + e.getMessage());
                System.out.println("   Verifique sua conexão com a internet e tente novamente.\n");
            }

            System.out.print("\nDeseja realizar outra conversão? (S/N): ");
            String resposta = scanner.next().trim().toUpperCase();
            continuar = resposta.equals("S");
        }

        scanner.close();
    }

    private static void exibirBoasVindas() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║      💰 CONVERSOR DE MOEDAS 💰         ║");
        System.out.println("║     Cotações em Tempo Real              ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println();
    }

    private static void exibirMenu() {
        System.out.println("┌────────────────────────────────────────┐");
        System.out.println("│          OPÇÕES DE CONVERSÃO           │");
        System.out.println("├────────────────────────────────────────┤");
        System.out.println("│  1. USD  →  BRL  (Dólar → Real)        │");
        System.out.println("│  2. BRL  →  USD  (Real → Dólar)        │");
        System.out.println("│  3. EUR  →  BRL  (Euro → Real)         │");
        System.out.println("│  4. BRL  →  EUR  (Real → Euro)         │");
        System.out.println("│  5. USD  →  EUR  (Dólar → Euro)        │");
        System.out.println("│  6. EUR  →  USD  (Euro → Dólar)        │");
        System.out.println("│  7. GBP  →  BRL  (Libra → Real)        │");
        System.out.println("│  8. BRL  →  GBP  (Real → Libra)        │");
        System.out.println("├────────────────────────────────────────┤");
        System.out.println("│  0. Sair                               │");
        System.out.println("└────────────────────────────────────────┘");
        System.out.print("Escolha uma opção: ");
    }

    private static int lerOpcao() {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine(); // limpar buffer
            return -1;
        }
    }

    private static double lerValor() {
        try {
            return scanner.nextDouble();
        } catch (InputMismatchException e) {
            scanner.nextLine();
            return -1;
        }
    }

    private static String[] obterMoedasDaOpcao(int opcao) {
        return switch (opcao) {
            case 1 -> new String[]{"USD", "BRL"};
            case 2 -> new String[]{"BRL", "USD"};
            case 3 -> new String[]{"EUR", "BRL"};
            case 4 -> new String[]{"BRL", "EUR"};
            case 5 -> new String[]{"USD", "EUR"};
            case 6 -> new String[]{"EUR", "USD"};
            case 7 -> new String[]{"GBP", "BRL"};
            case 8 -> new String[]{"BRL", "GBP"};
            default -> null;
        };
    }

    private static void exibirResultado(double valorOrigem, String moedaOrigem,
                                         double valorDestino, String moedaDestino,
                                         double taxa) {
        System.out.println();
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║            RESULTADO                   ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.printf("║  Valor original : %10.2f %-8s  ║%n", valorOrigem, moedaOrigem);
        System.out.printf("║  Taxa de câmbio : %10.6f          ║%n", taxa);
        System.out.printf("║  Valor convertido: %9.2f %-8s  ║%n", valorDestino, moedaDestino);
        System.out.println("╚════════════════════════════════════════╝");
    }
}
