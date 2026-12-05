package com.pi.view;

import com.pi.AppContext;
import java.util.Scanner;

/** Entrada opcional em console, seguindo o padrão de composição do projeto de referência. */
public final class MenuConsole {
    private MenuConsole() {}

    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            AppContext contexto = null;
            while (contexto == null) {
                System.out.println("=== INDICA AI ===");
                System.out.println("1 - Conectar ao PostgreSQL");
                System.out.println("0 - Sair");
                System.out.print("Opção: ");
                String opcao = teclado.nextLine().trim();
                if ("0".equals(opcao)) return;
                if (!"1".equals(opcao)) {
                    System.out.println("Opção inválida.");
                    continue;
                }
                try {
                    contexto = new AppContext();
                    System.out.println("Conexão realizada.");
                } catch (Exception erro) {
                    System.out.println("Falha ao conectar: " + erro.getMessage());
                }
            }
            AppContext conectado = contexto;
            try (conectado) {
                boolean sair = false;
                while (!sair) {
                    System.out.println("\n1 - Listar categorias");
                    System.out.println("2 - Listar moradores");
                    System.out.println("3 - Listar prestadores");
                    System.out.println("0 - Sair");
                    System.out.print("Opção: ");
                    switch (teclado.nextLine().trim()) {
                        case "1": conectado.getCategoriaController().listar().forEach(c ->
                                System.out.println(c.getId() + " | " + c.getNome() + " | " + c.getDescricao())); break;
                        case "2": conectado.getMoradorController().listar().forEach(m ->
                                System.out.println(m.getId() + " | " + m.getNome() + " | " + m.getBloco() + "/" + m.getUnidade())); break;
                        case "3": conectado.getPrestadorController().listar().forEach(p ->
                                System.out.println(p.getId() + " | " + p.getNome() + " | " + p.getCategoria().getNome())); break;
                        case "0": sair = true; break;
                        default: System.out.println("Opção inválida.");
                    }
                }
            } catch (Exception erro) {
                System.out.println("Erro: " + erro.getMessage());
            }
        }
    }
}
