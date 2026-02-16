package com.camila;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://v6.exchangerate-api.com/v6/54d91d827483b72bc8e99939/latest/USD"))
                .build();
        HttpResponse<String> response = client.send(request,
                HttpResponse.BodyHandlers.ofString());

        String body = response.body();
        Scanner scanner = new Scanner(System.in);

        String continuar;

        do {

            System.out.println("\n=== Conversor de Moedas ===");
            System.out.println("1 - USD para BRL");
            System.out.println("2 - USD para EUR");
            System.out.println("3 - USD para ARS");
            System.out.println("4 - BRL para USD");
            System.out.println("5 - EUR para USD");
            System.out.println("6 - ARS para USD");

            System.out.print("Escolha uma opção: ");
            int opcao = scanner.nextInt();

            System.out.print("Digite o valor: ");
            double valor = scanner.nextDouble();

            switch (opcao) {

                case 1:
                    double taxaBRL = pegarTaxa(body, "BRL");
                    System.out.printf("Convertido: %.2f BRL%n", valor * taxaBRL);
                    break;

                case 2:
                    double taxaEUR = pegarTaxa(body, "EUR");
                    System.out.printf("Convertido: %.2f EUR%n", valor * taxaEUR);
                    break;

                case 3:
                    double taxaARS = pegarTaxa(body, "ARS");
                    System.out.printf("Convertido: %.2f ARS%n", valor * taxaARS);
                    break;

                case 4:
                    double taxaBRL2 = pegarTaxa(body, "BRL");
                    System.out.printf("Convertido: %.2f USD%n", valor / taxaBRL2);
                    break;

                case 5:
                    double taxaEUR2 = pegarTaxa(body, "EUR");
                    System.out.printf("Convertido: %.2f USD%n", valor / taxaEUR2);
                    break;

                case 6:
                    double taxaARS2 = pegarTaxa(body, "ARS");
                    System.out.printf("Convertido: %.2f USD%n", valor / taxaARS2);
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

            System.out.print("\nDeseja fazer outra conversão? (s/n): ");
            continuar = scanner.next();
            System.out.println("\nPrograma encerrado. Obrigada por usar o conversor!");


        } while (continuar.equalsIgnoreCase("s"));

        scanner.close();
    }
    public static double pegarTaxa(String body, String moeda) {

        int index = body.indexOf(moeda);
        int inicio = body.indexOf(":", index) + 1;
        int fim = body.indexOf(",", inicio);

        String taxaString = body.substring(inicio, fim);

        return Double.parseDouble(taxaString);

    }

}
