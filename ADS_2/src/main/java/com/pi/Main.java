package com.pi;

import com.pi.view.EscolhaArmazenamento;
import com.pi.view.TelaLogin;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public final class Main {
    private Main() {}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> iniciar());
    }

    private static void iniciar() {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) { }

        while (true) {
            String escolha = EscolhaArmazenamento.perguntarNaTela();
            if (escolha == null) return;
            try {
                AppContext contexto = EscolhaArmazenamento.criar(escolha);
                new TelaLogin(contexto).setVisible(true);
                return;
            } catch (Exception erro) {
                JOptionPane.showMessageDialog(null,
                        "Não foi possível conectar ao PostgreSQL.\n"
                        + erro.getMessage()
                        + "\n\nConfira o serviço, o banco indica_ai e as variáveis DB_URL, DB_USER e DB_PASSWORD.",
                        "Falha de conexão", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
