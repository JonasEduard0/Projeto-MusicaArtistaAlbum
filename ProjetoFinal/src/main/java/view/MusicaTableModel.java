package view;

import entidades.Musica;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class MusicaTableModel extends AbstractTableModel {

    private List<Musica> musicas;
    private final String[] colunas = {"Título", "Duração (s)"};

    public MusicaTableModel(List<Musica> musicas) {
        this.musicas = musicas;
    }

    public void setMusicas(List<Musica> musicas) {
        this.musicas = musicas;
        fireTableDataChanged();
    }

    public Musica getMusicaNaLinha(int linha) {
        return musicas.get(linha);
    }

    @Override
    public int getRowCount() {
        return musicas.size();
    }

    @Override
    public int getColumnCount() {
        return colunas.length;
    }

    @Override
    public String getColumnName(int column) {
        return colunas[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Musica m = musicas.get(rowIndex);
        switch (columnIndex) {
            case 0: return m.getTitulo();
            case 1: return m.getDuracao();
            default: return null;
        }
    }
}