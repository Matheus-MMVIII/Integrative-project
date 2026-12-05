package com.pi.view;

import com.pi.AppContext;
import com.pi.model.Categoria;
import com.pi.model.Morador;
import com.pi.model.Prestador;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/** Primeira etapa da indicação: escolha do morador, categoria e prestador. */
public class TelaRealizarIndicacao extends javax.swing.JFrame {
    private final AppContext contexto;
    private final List<Morador> moradores = new ArrayList<>();
    private final List<Categoria> categorias = new ArrayList<>();
    private List<Prestador> prestadoresExibidos = new ArrayList<>();
    private final DefaultTableModel modelo = new DefaultTableModel(
            new Object[]{"Nome", "Telefone", "E-mail", "Descrição"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };

    public TelaRealizarIndicacao() { this(null); }

    public TelaRealizarIndicacao(AppContext contexto) {
        this.contexto = contexto;
        initComponents();
        setSize(950, 650);
        setLocationRelativeTo(null);
        TablePrestador.setModel(modelo);
        cbFiltroCategoria.removeAllItems();
        cbFiltroMorador.removeAllItems();
        btnPesquisarPrestadores.addActionListener(e -> pesquisarPrestadores());
        btnAtivar.addActionListener(e -> continuar());
        btnVoltar.addActionListener(e -> dispose());
        carregarCombos();
    }

    private void carregarCombos() {
        if (contexto == null) return;
        try {
            moradores.clear();
            for (Morador m : contexto.getMoradorController().listar()) {
                if (m.isAtivo()) moradores.add(m);
            }
            cbFiltroMorador.removeAllItems();
            for (Morador m : moradores) {
                cbFiltroMorador.addItem(m.getNome() + " | Bloco " + m.getBloco() + " | Unidade " + m.getUnidade());
            }
            categorias.clear();
            categorias.addAll(contexto.getCategoriaController().listar());
            cbFiltroCategoria.removeAllItems();
            for (Categoria c : categorias) cbFiltroCategoria.addItem(c.getNome());
        } catch (RuntimeException erro) { mostrarErro(erro); }
    }

    private void pesquisarPrestadores() {
        modelo.setRowCount(0);
        prestadoresExibidos.clear();
        if (!contextoDisponivel()) return;
        Categoria categoria = categoriaSelecionada();
        if (categoria == null || cbFiltroMorador.getSelectedIndex() < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um morador e uma categoria.");
            return;
        }
        try {
            for (Prestador p : contexto.getPrestadorController().listar()) {
                if (!p.isAtivo() || p.getCategoria().getId() != categoria.getId()) continue;
                prestadoresExibidos.add(p);
                modelo.addRow(new Object[]{p.getNome(), p.getTelefone(), p.getEmail(), p.getDescricao()});
            }
            if (prestadoresExibidos.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Não existem prestadores ativos nesta categoria.");
            }
        } catch (RuntimeException erro) { mostrarErro(erro); }
    }

    private void continuar() {
        if (cbFiltroMorador.getSelectedIndex() < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um morador.");
            return;
        }
        int linha = TablePrestador.getSelectedRow();
        if (linha < 0 || linha >= prestadoresExibidos.size()) {
            JOptionPane.showMessageDialog(this, "Selecione um prestador na tabela.");
            return;
        }
        Morador morador = moradores.get(cbFiltroMorador.getSelectedIndex());
        Prestador prestador = prestadoresExibidos.get(linha);
        new TelaRegistrarIndicacao(contexto, morador, prestador).setVisible(true);
    }

    private Categoria categoriaSelecionada() {
        int indice = cbFiltroCategoria.getSelectedIndex();
        return indice >= 0 && indice < categorias.size() ? categorias.get(indice) : null;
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
        btnAtivar = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        cbFiltroCategoria = new javax.swing.JComboBox<>();
        btnPesquisarPrestadores = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TablePrestador = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        cbFiltroMorador = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Indica AI - Realizar Indicação");

        btnVoltar.setBackground(new java.awt.Color(27, 42, 65));
        btnVoltar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnVoltar.setForeground(new java.awt.Color(255, 255, 255));
        btnVoltar.setText("Voltar");

        btnAtivar.setBackground(new java.awt.Color(27, 42, 65));
        btnAtivar.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnAtivar.setForeground(new java.awt.Color(255, 255, 255));
        btnAtivar.setText("Continuar");

        jPanel1.setBackground(new java.awt.Color(27, 42, 65));
        jPanel1.setPreferredSize(new java.awt.Dimension(950, 90));

        jLabel1.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("REALIZAR INDICAÇÃO");

        jLabel2.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Selecione o morador e a categoria para consultar serviços.");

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
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(59, 59, 59)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 478, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 554, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel7.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel7.setText("Categoria de Serviço");

        jLabel9.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel9.setText("Prestadores Disponíveis");

        cbFiltroCategoria.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { }));

        btnPesquisarPrestadores.setBackground(new java.awt.Color(255, 128, 0));
        btnPesquisarPrestadores.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        btnPesquisarPrestadores.setForeground(new java.awt.Color(255, 255, 255));
        btnPesquisarPrestadores.setText("Pesquisar Prestadores");

        jLabel3.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel3.setText("Dados da Indicação");

        TablePrestador.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        TablePrestador.setModel(new DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Nome", "Telefone", "E-mail", "Descrição", "Selecionar"
            }
        ) {
            Class[] types = new Class [] {
                String.class, String.class, String.class, String.class, Boolean.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(TablePrestador);

        jLabel4.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel4.setText("Selecionar Morador");

        cbFiltroMorador.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { }));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 911, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(59, 59, 59)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbFiltroCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 246, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnPesquisarPrestadores, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(cbFiltroMorador, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 59, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 831, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(148, 148, 148)
                .addComponent(btnVoltar, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnAtivar, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(77, 77, 77))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbFiltroMorador, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(btnPesquisarPrestadores))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbFiltroCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39)
                .addComponent(jLabel9)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAtivar)
                    .addComponent(btnVoltar))
                .addContainerGap(83, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable TablePrestador;
    private javax.swing.JButton btnAtivar;
    private javax.swing.JButton btnPesquisarPrestadores;
    private javax.swing.JButton btnVoltar;
    private javax.swing.JComboBox<String> cbFiltroCategoria;
    private javax.swing.JComboBox<String> cbFiltroMorador;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
