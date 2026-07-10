package view;

import controller.AlbumController;
import entidades.Album;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.*;

public class CadastroAlbumFrame extends JFrame {

    private final AlbumController controller;
    private final AlbumTableModel tableModel;
    private final JTable tabela;
    private final JTextField txtNome = new JTextField(15);
    private final JTextField txtAno = new JTextField(5);

    public CadastroAlbumFrame(AlbumController controller) {
        this.controller = controller;
        this.tableModel = new AlbumTableModel(controller.listar());
        this.tabela = new JTable(tableModel);

        setTitle("Cadastro de Álbuns");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);

        JPanel painelForm = new JPanel(new FlowLayout());
        painelForm.add(new JLabel("Nome:"));
        painelForm.add(txtNome);
        painelForm.add(new JLabel("Ano:"));
        painelForm.add(txtAno);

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
            controller.salvar(txtNome.getText(), txtAno.getText());
            atualizarTabela();
            limparCampos();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void excluir() {
        int linha = tabela.getSelectedRow();
        if (linha == -1) {
            JOptionPane.showMessageDialog(this, "Selecione um álbum.");
            return;
        }
        Album a = tableModel.getAlbumNaLinha(linha);
        controller.excluir(a.getNome());
        atualizarTabela();
    }

    private void atualizarTabela() {
        List<Album> lista = controller.listar();
        tableModel.setAlbuns(lista);
    }

    private void limparCampos() {
        txtNome.setText("");
        txtAno.setText("");
    }
}