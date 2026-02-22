package br.fai.collections.exercicio2;

import java.util.HashMap;
import java.util.Map;

public class Main {
    static void main() {
        Main app = new Main();
        app.start();
    }

    private void start() {
        try {
            Map<String, String> mapa = criarMapa();

            iterarMapa(mapa);

            mostrarValor(mapa, "ZORO");
            mostrarValor(mapa, "MG");

            alterarValor(mapa);

            iterarMapa(mapa);

        } catch (Exception e) {
            System.out.println("Erro no start");
        } finally {
            System.out.println();
        }
    }

    private Map<String, String> criarMapa() {
        Map<String, String> mapa = new HashMap<>();

        try {
            mapa.put("SRS", "Santa Rita do Sapucai");
            mapa.put("PA", "Pouso Alegre");
            mapa.put("ITA", "Itajubá");
            mapa.put("ZORO", "Conceição dos Ouros");
            mapa.put("CAXU", "Cachoeira de Minas");
        } catch (Exception e) {
            System.out.println("Erro ao criar mapa");
        } finally {
            System.out.println();
        }

        return mapa;
    }

    private void iterarMapa(Map<String, String> mapa) {
        try {
            System.out.println("Mapa:");
            for (String chave : mapa.keySet()) {
                System.out.println("Chave: " + chave +
                        " | Valor: " + mapa.get(chave));
            }
        } catch (Exception e) {
            System.out.println("Erro ao iterar mapa");
        } finally {
            System.out.println();
        }
    }

    private void mostrarValor(Map<String, String> mapa, String chave) {
        try {
            if (mapa.containsKey(chave)) {
                System.out.println("Valor da chave " + chave + ": " + mapa.get(chave));
            } else {
                System.out.println("Chave " + chave + " não existe");
            }
        } catch (Exception e) {
            System.out.println("Erro ao buscar chave");
        } finally {
            System.out.println();
        }
    }

    private void alterarValor(Map<String, String> mapa) {
        try {
            mapa.put("SRS", "Santa Rita");
            System.out.println("Valor da chave SRS alterado.");
        } catch (Exception e) {
            System.out.println("Erro ao alterar valor");
        } finally {
            System.out.println();
        }
    }
}