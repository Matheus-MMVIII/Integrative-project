package com.pi.view;

import com.pi.AppContext;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/** Menu principal. Recebe o mesmo contexto de DAOs/controllers usado no login. */
public class TelaPrincipal extends JFrame {
    private final AppContext contexto;

    private final JButton btnMoradores = new JButton("Moradores");
    private final JButton btnPretadoresServicos = new JButton("Prestadores de Serviços");
    private final JButton btnCategorias = new JButton("Categorias");
    private final JButton btnRealizarIndicacao = new JButton("Realizar Indicação");
    private final JButton btnHistorico = new JButton("Histórico de Indicações");
    private final JButton btnSair = new JButton("Sair");

    public TelaPrincipal() {
        this(null);
    }

    public TelaPrincipal(AppContext contexto) {
        super("Indica AI - Menu Principal");
        this.contexto = contexto;
        initComponents();
        setSize(950, 650);
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel topo = new JPanel(new BorderLayout(10, 8));
        topo.setBackground(Color.WHITE);
        topo.setBorder(javax.swing.BorderFactory.createEmptyBorder(22, 30, 18, 30));
        JLabel titulo = new JLabel("Indica AI");
        titulo.setFont(new Font("Arial", Font.BOLD, 36));
        titulo.setForeground(new Color(16, 38, 68));
        JLabel subtitulo = new JLabel("Olá, Síndico!  Bem-vindo ao sistema Indica AI.");
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 15));
        JButton sair = estilizar(btnSair, new Color(255, 128, 0));
        JPanel cabecalho = new JPanel(new BorderLayout());
        cabecalho.setOpaque(false);
        cabecalho.add(titulo, BorderLayout.WEST);
        cabecalho.add(sair, BorderLayout.EAST);
        topo.add(cabecalho, BorderLayout.NORTH);
        topo.add(subtitulo, BorderLayout.SOUTH);

        JPanel menu = new JPanel(new GridLayout(3, 2, 24, 18));
        menu.setBackground(new Color(244, 246, 249));
        menu.setBorder(javax.swing.BorderFactory.createEmptyBorder(25, 55, 45, 55));
        menu.add(estilizar(btnMoradores, new Color(27, 42, 65)));
        menu.add(estilizar(btnPretadoresServicos, new Color(27, 42, 65)));
        menu.add(estilizar(btnCategorias, new Color(27, 42, 65)));
        menu.add(estilizar(btnRealizarIndicacao, new Color(27, 42, 65)));
        menu.add(estilizar(btnHistorico, new Color(27, 42, 65)));
        JLabel marca = new JLabel("Gestão de moradores, prestadores e indicações", SwingConstants.CENTER);
        marca.setForeground(new Color(27, 42, 65));
        menu.add(marca);

        add(topo, BorderLayout.NORTH);
        add(menu, BorderLayout.CENTER);

        btnMoradores.addActionListener(e -> abrirMoradores());
        btnPretadoresServicos.addActionListener(e -> abrirPrestadores());
        btnCategorias.addActionListener(e -> abrirCategorias());
        btnRealizarIndicacao.addActionListener(e -> abrirIndicacao());
        btnHistorico.addActionListener(e -> abrirHistorico());
        btnSair.addActionListener(e -> sair());
    }

    private JButton estilizar(JButton botao, Color cor) {
        botao.setBackground(cor);
        botao.setForeground(Color.WHITE);
        botao.setFont(new Font("Arial", Font.BOLD, 17));
        botao.setFocusPainted(false);
        return botao;
    }

    private boolean contextoDisponivel() {
        if (contexto != null) return true;
        JOptionPane.showMessageDialog(this, "Abra a aplicação pela classe com.pi.Main.",
                "Aplicação não inicializada", JOptionPane.WARNING_MESSAGE);
        return false;
    }

    private void abrirMoradores() {
        if (!contextoDisponivel()) return;
        new TelaMoradores(contexto).setVisible(true);
    }

    private void abrirPrestadores() {
        if (!contextoDisponivel()) return;
        new TelaPrestadores(contexto).setVisible(true);
    }

    private void abrirCategorias() {
        if (!contextoDisponivel()) return;
        new TelaCategoria(contexto).setVisible(true);
    }

    private void abrirIndicacao() {
        if (!contextoDisponivel()) return;
        new TelaRealizarIndicacao(contexto).setVisible(true);
    }

    private void abrirHistorico() {
        if (!contextoDisponivel()) return;
        new TelaHistoricoIndicacoes(contexto).setVisible(true);
    }

    private void sair() {
        int opcao = JOptionPane.showConfirmDialog(this, "Deseja encerrar o sistema?",
                "Sair", JOptionPane.YES_NO_OPTION);
        if (opcao == JOptionPane.YES_OPTION) {
            if (contexto != null) {
                try { contexto.close(); } catch (Exception erro) { erro.printStackTrace(); }
            }
            dispose();
            System.exit(0);
        }
    }
}
