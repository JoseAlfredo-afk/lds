package br.fai.collections.exercicio1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static void main() {
        Main app = new Main();
        app.start();
    }

    private void start() {
        Scanner scanner = new Scanner(System.in);
        List<String> lista = new ArrayList<>();

        int contador = 0;

        while (contador < 5) {

            String valor = obterDados(scanner);

            if (valor.equals("INVALIDO")) {
                System.out.println("Entrada inválida.");
            } else if (valor.isEmpty()) {
                System.out.println("Valor vazio. Digite novamente.");
            } else {
                lista.add(valor);
                contador++;
            }
        }

        System.out.println("\nItens digitados:");
        for (String item : lista) {
            System.out.println(item);
        }


        lista.add("item adicionado automaticamente 01");
        lista.add("item adicionado automaticamente 02");


        if (lista.size() > 1) {
            lista.remove(1);
        }

        if (lista.size() > 1) {
            lista.remove(1);
        }

        System.out.println("\nLista final:");
        for (String item : lista) {
            System.out.println(item);
        }

        scanner.close();
    }

    private String obterDados(Scanner scanner) {

        try {
            System.out.print("Digite um item: ");
            String valor = scanner.nextLine();
            return valor;
        } catch (Exception e) {
            return "INVALIDO";
        }
    }
}
