package com.pi.view;

import com.pi.AppContext;
import javax.swing.JOptionPane;

/** Mesmo papel do projeto de referência: escolhe e inicializa a persistência. */
public final class EscolhaArmazenamento {
    public static final String BANCO = "Banco PostgreSQL";

    private EscolhaArmazenamento() {}

    public static String perguntarNaTela() {
        Object[] opcoes = {BANCO, "Cancelar"};
        int escolha = JOptionPane.showOptionDialog(null,
                "Este projeto está configurado para utilizar o PostgreSQL.",
                "Escolha do armazenamento", JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE, null, opcoes, opcoes[0]);
        return escolha == 0 ? BANCO : null;
    }

    public static AppContext criar(String escolha) throws Exception {
        if (!BANCO.equals(escolha)) {
            throw new IllegalArgumentException("Armazenamento não suportado: " + escolha);
        }
        AppContext contexto = new AppContext();
        // Força uma consulta simples antes de abrir a primeira tela.
        contexto.getCategoriaController().listar();
        return contexto;
    }
}
