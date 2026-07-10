package dao;

import entidades.Album;
import entidades.Musica;
import exceptions.AlbumException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DaoAlbumSQLite implements IDaoAlbum {

    @Override
    public void save(Album album) {
        String sql = "INSERT INTO album (nome, dataLancamento) VALUES (?, ?)";
        try (PreparedStatement ps = ConexaoSQLite.getConexao().prepareStatement(sql)) {
            ps.setString(1, album.getNome());
            ps.setInt(2, album.getDataLancamento());
            ps.executeUpdate();
        } catch (SQLException e) {
            try {
                throw new AlbumException("Erro ao salvar álbum: " + e.getMessage());
            } catch (AlbumException ex) {
                System.getLogger(DaoAlbumSQLite.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }

    @Override
    public void update(String nomeOriginal, Album album) {
        String sql = "UPDATE album SET nome = ?, dataLancamento = ? WHERE nome = ?";
        try (PreparedStatement ps = ConexaoSQLite.getConexao().prepareStatement(sql)) {
            ps.setString(1, album.getNome());
            ps.setInt(2, album.getDataLancamento());
            ps.setString(3, nomeOriginal);
            ps.executeUpdate();
        } catch (SQLException e) {
            try {
                throw new AlbumException("Erro ao atualizar álbum: " + e.getMessage());
            } catch (AlbumException ex) {
                System.getLogger(DaoAlbumSQLite.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }

    @Override
    public void delete(String nome) {
        String sql = "DELETE FROM album WHERE nome = ?";
        try (PreparedStatement ps = ConexaoSQLite.getConexao().prepareStatement(sql)) {
            ps.setString(1, nome);
            ps.executeUpdate();
        } catch (SQLException e) {
            try {
                throw new AlbumException("Erro ao excluir álbum: " + e.getMessage());
            } catch (AlbumException ex) {
                System.getLogger(DaoAlbumSQLite.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }

    @Override
    public Album find(String nome) {
        String sql = "SELECT * FROM album WHERE nome = ?";
        try (PreparedStatement ps = ConexaoSQLite.getConexao().prepareStatement(sql)) {
            ps.setString(1, nome);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Album album = new Album();
                    album.setNome(rs.getString("nome"));
                    album.setDataLancamento(rs.getInt("dataLancamento"));
                    album.setMusicas(new ArrayList<Musica>());
                    return album;
                }
            }
        } catch (SQLException e) {
            try {
                throw new AlbumException("Erro ao buscar álbum: " + e.getMessage());
            } catch (AlbumException ex) {
                System.getLogger(DaoAlbumSQLite.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
        return null;
    }

    @Override
    public List<Album> findAll() {
        List<Album> lista = new ArrayList<>();
        String sql = "SELECT * FROM album";
        try (PreparedStatement ps = ConexaoSQLite.getConexao().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Album album = new Album();
                album.setNome(rs.getString("nome"));
                album.setDataLancamento(rs.getInt("dataLancamento"));
                album.setMusicas(new ArrayList<Musica>());
                lista.add(album);
            }
        } catch (SQLException e) {
            try {
                throw new AlbumException("Erro ao listar álbuns: " + e.getMessage());
            } catch (AlbumException ex) {
                System.getLogger(DaoAlbumSQLite.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
        return lista;
    }
}