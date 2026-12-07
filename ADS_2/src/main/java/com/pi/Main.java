package com.pi;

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

        try {
            AppContext contexto = criar();
            new TelaLogin(contexto).setVisible(true);
            return;
        } catch (Exception erro) {
            JOptionPane.showMessageDialog(null,
                    "Não foi possível conectar ao PostgreSQL.\n"
                    + erro.getMessage()
                    + "\n\nConfira o serviço, o banco indica_ai.",
                    "Falha de conexão", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static AppContext criar() throws Exception {
        AppContext contexto = new AppContext();
        // Força uma consulta simples antes de abrir a primeira tela.
        contexto.getCategoriaController().listar();
        return contexto;
    }
}
