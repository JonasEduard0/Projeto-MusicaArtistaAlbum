package view;

import controller.MusicaController;
import entidades.Musica;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.*;

public class CadastroMusicaFrame extends JFrame {

    private final MusicaController controller;
    private final MusicaTableModel tableModel;
    private final JTable tabela;
    private final JTextField txtTitulo = new JTextField(15);
    private final JTextField txtDuracao = new JTextField(5);

    public CadastroMusicaFrame(MusicaController controller) {
        this.controller = controller;
        this.tableModel = new MusicaTableModel(controller.listar());
        this.tabela = new JTable(tableModel);

        setTitle("Cadastro de Músicas");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);

        JPanel painelForm = new JPanel(new FlowLayout());
        painelForm.add(new JLabel("Título:"));
        painelForm.add(txtTitulo);
        painelForm.add(new JLabel("Duração (s):"));
        painelForm.add(txtDuracao);

        JButton btnSalvar = new JButton("Salvar");
        JButton btnExcluir = new JButton("Excluir");
        painelForm.add(btnSalvar);
        painelForm.add(btnExcluir);

        btnSalvar.addActionListener(e -> salvar());
        btnExcluir.addActionListener(e -> excluir());

        add(painelForm, BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER);
    }

    private void salvar() {
        try {
            controller.salvar(txtTitulo.getText(), txtDuracao.getText());
            atualizarTabela();
            limparCampos();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void excluir() {
        int linha = tabela.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione uma música.");
            return;
        }
        Musica m = tableModel.getMusicaNaLinha(linha);
        controller.excluir(m.getTitulo());
        atualizarTabela();
    }

    private void atualizarTabela() {
        List<Musica> lista = controller.listar();
        tableModel.setMusicas(lista);
    }

    private void limparCampos() {
        txtTitulo.setText("");
        txtDuracao.setText("");
    }
}