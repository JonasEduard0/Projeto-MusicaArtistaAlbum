package view;

import entidades.Artista;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ArtistaTableModel extends AbstractTableModel {

    private List<Artista> artistas;
    private final String[] colunas = {"Nome", "Qtd. Álbuns"};

    public ArtistaTableModel(List<Artista> artistas) {
        this.artistas = artistas;
    }

    public void setArtistas(List<Artista> artistas) {
        this.artistas = artistas;
        fireTableDataChanged();
    }

    public Artista getArtistaNaLinha(int linha) {
        return artistas.get(linha);
    }

    @Override
    public int getRowCount() {
        return artistas.size();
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
        Artista a = artistas.get(rowIndex);
        switch (columnIndex) {
            case 0: return a.getNome();
            case 1: return a.getAlbuns() != null ? a.getAlbuns().size() : 0;
            default: return null;
        }
    }
}