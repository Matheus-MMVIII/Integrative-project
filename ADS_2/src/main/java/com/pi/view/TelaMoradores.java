package com.pi.view;

import com.pi.AppContext;
import com.pi.model.Morador;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/** Consulta e manutenção de moradores usando exclusivamente MoradorController. */
public class TelaMoradores extends javax.swing.JFrame {
    private final AppContext contexto;
    private final DefaultTableModel modelo = new DefaultTableModel(
            new Object[]{"Nome", "E-mail", "Telefone", "Bloco", "Unidade", "Ativo"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private List<Morador> exibidos = new ArrayList<>();
    private List<Morador> todos = new ArrayList<>();

    public TelaMoradores() { this(null); }

    public TelaMoradores(AppContext contexto) {
        this.contexto = contexto;
        initComponents();
        setSize(950, 650);
        setLocationRelativeTo(null);
        TableMorador.setModel(modelo);
        btnImportarMoradores.setText("Cadastrar Morador");
        btnAtivar.setText("Ativar/Desativar");
        btnImportarMoradores.addActionListener(e -> cadastrar());
        btnPesquisar.addActionListener(e -> aplicarFiltro());
        btnEditarMorador.addActionListener(e -> editarSelecionado());
        btnAtivar.addActionListener(e -> alternarStatus());
        btnVoltar2.addActionListener(e -> dispose());
        atualizarTabela();
    }

    private void cadastrar() {
        if (!contextoDisponivel()) return;
        JTextField nome = new JTextField();
        JTextField email = new JTextField();
        JTextField telefone = new JTextField();
        JTextField bloco = new JTextField();
        JTextField unidade = new JTextField();
        JPanel painel = formulario("Nome", nome, "E-mail", email, "Telefone", telefone,
                "Bloco", bloco, "Unidade", unidade);
        if (JOptionPane.showConfirmDialog(this, painel, "Cadastrar morador",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;
        try {
            contexto.getMoradorController().cadastrar(nome.getText(), email.getText(), telefone.getText(),
                    bloco.getText(), unidade.getText(), true);
            atualizarTabela();
        } catch (RuntimeException erro) { mostrarErro(erro); }
    }

    private void editarSelecionado() {
        Morador m = selecionado();
        if (m == null) return;
        JTextField nome = new JTextField(m.getNome());
        JTextField email = new JTextField(m.getEmail());
        JTextField telefone = new JTextField(m.getTelefone());
        JTextField bloco = new JTextField(m.getBloco());
        JTextField unidade = new JTextField(m.getUnidade());
        JPanel painel = formulario("Nome", nome, "E-mail", email, "Telefone", telefone,
                "Bloco", bloco, "Unidade", unidade);
        if (JOptionPane.showConfirmDialog(this, painel, "Editar morador",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;
        try {
            contexto.getMoradorController().alterar(m.getId(), nome.getText(), email.getText(),
                    telefone.getText(), bloco.getText(), unidade.getText(), m.isAtivo());
            atualizarTabela();
        } catch (RuntimeException erro) { mostrarErro(erro); }
    }

    private void alternarStatus() {
        Morador m = selecionado();
        if (m == null) return;
        try {
            contexto.getMoradorController().alterar(m.getId(), m.getNome(), m.getEmail(), m.getTelefone(),
                    m.getBloco(), m.getUnidade(), !m.isAtivo());
            atualizarTabela();
        } catch (RuntimeException erro) { mostrarErro(erro); }
    }

    private JPanel formulario(Object... campos) {
        JPanel painel = new JPanel(new GridLayout(campos.length / 2, 2, 8, 6));
        for (int i = 0; i < campos.length; i += 2) {
            painel.add(new JLabel(String.valueOf(campos[i]) + ":"));
            painel.add((java.awt.Component) campos[i + 1]);
        }
        return painel;
    }

    private Morador selecionado() {
        int linha = TableMorador.getSelectedRow();
        if (linha < 0 || linha >= exibidos.size()) {
            JOptionPane.showMessageDialog(this, "Selecione um morador na tabela.");
            return null;
        }
        return exibidos.get(linha);
    }

    private void atualizarTabela() {
        modelo.setRowCount(0);
        todos.clear();
        exibidos.clear();
        if (contexto == null) return;
        try {
            todos.addAll(contexto.getMoradorController().listar());
            Set<String> blocos = new LinkedHashSet<>();
            for (Morador m : todos) blocos.add(m.getBloco());
            cbBloco.removeAllItems();
            cbBloco.addItem("Todos");
            for (String bloco : blocos) cbBloco.addItem(bloco);
            aplicarFiltro();
        } catch (RuntimeException erro) { mostrarErro(erro); }
    }

    private void aplicarFiltro() {
        modelo.setRowCount(0);
        exibidos.clear();
        String nome = txtPesquisa.getText().trim().toLowerCase(Locale.ROOT);
        String unidade = txtUnidade.getText().trim().toLowerCase(Locale.ROOT);
        String bloco = cbBloco.getSelectedItem() == null ? "Todos" : cbBloco.getSelectedItem().toString();
        for (Morador m : todos) {
            if (!m.getNome().toLowerCase(Locale.ROOT).contains(nome)) continue;
            if (!m.getUnidade().toLowerCase(Locale.ROOT).contains(unidade)) continue;
            if (!"Todos".equals(bloco) && !m.getBloco().equalsIgnoreCase(bloco)) continue;
            exibidos.add(m);
            modelo.addRow(new Object[]{m.getNome(), m.getEmail(), m.getTelefone(),
                m.getBloco(), m.getUnidade(), m.isAtivo()});
        }
    }

    private boolean contextoDisponivel() {
        if (contexto != null) return true;
        JOptionPane.showMessageDialog(this, "Abra a aplicação pela classe com.pi.Main.");
        return false;
    }

    private void mostrarErro(Exception erro) {
        JOptionPane.showMessageDialog(this, erro.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnVoltar = new javax.swing.JButton();
        btnVoltar1 = new javax.swing.JButton();
        jPanel1 = new JPanel();
        jLabel1 = new JLabel();
        jLabel2 = new JLabel();
        jPanel2 = new JPanel();
        jLabel3 = new JLabel();
        jLabel4 = new JLabel();
        txtPesquisa = new JTextField();
        jLabel5 = new JLabel();
        cbBloco = new JComboBox<>();
        jLabel6 = new JLabel();
        txtUnidade = new JTextField();
        btnPesquisar = new javax.swing.JButton();
        btnImportarMoradores = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        TableMorador = new javax.swing.JTable();
        btnEditarMorador = new javax.swing.JButton();
        btnAtivar = new javax.swing.JButton();
        btnVoltar2 = new javax.swing.JButton();

        btnVoltar.setBackground(new java.awt.Color(255, 128, 0));
        btnVoltar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnVoltar.setForeground(new java.awt.Color(255, 255, 255));
        btnVoltar.setText("Voltar");

        btnVoltar1.setBackground(new java.awt.Color(255, 128, 0));
        btnVoltar1.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnVoltar1.setForeground(new java.awt.Color(255, 255, 255));
        btnVoltar1.setText("Voltar");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Indica Ai - Gerenciar Moradores");
        setBackground(new java.awt.Color(255, 255, 255));
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(27, 42, 65));
        jPanel1.setForeground(new java.awt.Color(27, 42, 65));
        jPanel1.setPreferredSize(new java.awt.Dimension(950, 90));

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("GERENCIAR MORADORES");

        jLabel2.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Consulte, importe e gerencie os moradores cadastrados.");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 650, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(71, 71, 71)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 541, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 334, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel3.setFont(new java.awt.Font("Arial", 1, 16)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(27, 42, 65));
        jLabel3.setText("Importação de Moradores");

        jLabel4.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel4.setText("Pesquisar por nome");

        jLabel5.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel5.setText("Bloco");

        cbBloco.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos" }));

        jLabel6.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel6.setText("Unidade");

        btnPesquisar.setBackground(new java.awt.Color(255, 128, 0));
        btnPesquisar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnPesquisar.setForeground(new java.awt.Color(255, 255, 255));
        btnPesquisar.setText("Pesquisar");

        btnImportarMoradores.setBackground(new java.awt.Color(255, 128, 0));
        btnImportarMoradores.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnImportarMoradores.setForeground(new java.awt.Color(255, 255, 255));
        btnImportarMoradores.setText("Importar Moradores");

        TableMorador.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        TableMorador.setModel(new DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Nome", "E-mail", "Telefone", "Bloco", "Unidade", "Ativo"
            }
        ) {
            Class[] types = new Class [] {
                String.class, String.class, String.class, String.class, String.class, Boolean.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(TableMorador);

        btnEditarMorador.setBackground(new java.awt.Color(255, 128, 0));
        btnEditarMorador.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnEditarMorador.setForeground(new java.awt.Color(255, 255, 255));
        btnEditarMorador.setText("Editar Morador");

        btnAtivar.setBackground(new java.awt.Color(255, 128, 0));
        btnAtivar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnAtivar.setForeground(new java.awt.Color(255, 255, 255));
        btnAtivar.setText("Ativar");

        btnVoltar2.setBackground(new java.awt.Color(27, 42, 65));
        btnVoltar2.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnVoltar2.setForeground(new java.awt.Color(255, 255, 255));
        btnVoltar2.setText("Voltar");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 942, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(61, 61, 61)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 315, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(txtPesquisa, javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(cbBloco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(91, 91, 91)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtUnidade, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                        .addGap(101, 101, 101)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnPesquisar, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnImportarMoradores, javax.swing.GroupLayout.PREFERRED_SIZE, 225, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                            .addGap(303, 303, 303)
                            .addComponent(btnEditarMorador, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(89, 89, 89)
                            .addComponent(btnAtivar, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                            .addGap(19, 19, 19)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 907, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnVoltar2, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(btnImportarMoradores))
                .addGap(41, 41, 41)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtPesquisa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cbBloco, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtUnidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(44, 44, 44)
                        .addComponent(btnPesquisar)))
                .addGap(40, 40, 40)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAtivar)
                    .addComponent(btnEditarMorador))
                .addGap(18, 18, 18)
                .addComponent(btnVoltar2)
                .addGap(0, 56, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable TableMorador;
    private javax.swing.JButton btnAtivar;
    private javax.swing.JButton btnEditarMorador;
    private javax.swing.JButton btnImportarMoradores;
    private javax.swing.JButton btnPesquisar;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JButton btnVoltar1;
    private javax.swing.JButton btnVoltar2;
    private JComboBox<String> cbBloco;
    private JLabel jLabel1;
    private JLabel jLabel2;
    private JLabel jLabel3;
    private JLabel jLabel4;
    private JLabel jLabel5;
    private JLabel jLabel6;
    private JPanel jPanel1;
    private JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private JTextField txtPesquisa;
    private JTextField txtUnidade;
    // End of variables declaration//GEN-END:variables
}
