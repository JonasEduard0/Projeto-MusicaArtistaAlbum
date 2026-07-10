package view;

import entidades.Album;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class AlbumTableModel extends AbstractTableModel {

    private List<Album> albuns;
    private final String[] colunas = {"Nome", "Ano de Lançamento"};

    public AlbumTableModel(List<Album> albuns) {
        this.albuns = albuns;
    }

    public void setAlbuns(List<Album> albuns) {
        this.albuns = albuns;
        fireTableDataChanged();
    }

    public Album getAlbumNaLinha(int linha) {
        return albuns.get(linha);
    }

    @Override
    public int getRowCount() {
        return albuns.size();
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
        Album a = albuns.get(rowIndex);
        switch (columnIndex) {
            case 0: return a.getNome();
            case 1: return a.getDataLancamento();
            default: return null;
        }
    }
}