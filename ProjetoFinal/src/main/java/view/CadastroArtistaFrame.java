package view;

import controller.ArtistaController;
import entidades.Artista;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.*;

public class CadastroArtistaFrame extends JFrame {

    private final ArtistaController controller;
    private final ArtistaTableModel tableModel;
    private final JTable tabela;
    private final JTextField txtNome = new JTextField(15);

    public CadastroArtistaFrame(ArtistaController controller) {
        this.controller = controller;
        this.tableModel = new ArtistaTableModel(controller.listar());
        this.tabela = new JTable(tableModel);

        setTitle("Cadastro de Artistas");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);

        JPanel painelForm = new JPanel(new FlowLayout());
        painelForm.add(new JLabel("Nome:"));
        painelForm.add(txtNome);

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
            controller.salvar(txtNome.getText());
            atualizarTabela();
            limparCampos();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void excluir() {
        int linha = tabela.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um artista.");
            return;
        }
        Artista a = tableModel.getArtistaNaLinha(linha);
        controller.excluir(a.getNome());
        atualizarTabela();
    }

    private void atualizarTabela() {
        List<Artista> lista = controller.listar();
        tableModel.setArtistas(lista);
    }

    private void limparCampos() {
        txtNome.setText("");
    }
}