package dao;

import entidades.Album;
import entidades.Artista;
import exceptions.ArtistaException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DaoArtistaSQLite implements IDaoArtista {

    private final DaoAlbumSQLite daoAlbum = new DaoAlbumSQLite();

    @Override
    public void save(Artista artista) {
        String sql = "INSERT INTO artista (nome) VALUES (?)";
        try (PreparedStatement ps = ConexaoSQLite.getConexao().prepareStatement(sql)) {
            ps.setString(1, artista.getNome());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new ArtistaException("Erro ao salvar artista: " + e.getMessage());
        }
    }

    @Override
    public void update(String nomeOriginal, Artista artista) {
        String sql = "UPDATE artista SET nome = ? WHERE nome = ?";
        try (PreparedStatement ps = ConexaoSQLite.getConexao().prepareStatement(sql)) {
            ps.setString(1, artista.getNome());
            ps.setString(2, nomeOriginal);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new ArtistaException("Erro ao atualizar artista: " + e.getMessage());
        }
    }

    @Override
    public void delete(String nome) {
        String sql = "DELETE FROM artista WHERE nome = ?";
        try (PreparedStatement ps = ConexaoSQLite.getConexao().prepareStatement(sql)) {
            ps.setString(1, nome);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new ArtistaException("Erro ao excluir artista: " + e.getMessage());
        }
    }

    @Override
    public Artista find(String nome) {
        String sql = "SELECT * FROM artista WHERE nome = ?";
        try (PreparedStatement ps = ConexaoSQLite.getConexao().prepareStatement(sql)) {
            ps.setString(1, nome);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Artista artista = new Artista();
                    artista.setNome(rs.getString("nome"));
                    artista.setAlbuns(buscarAlbunsDoArtista(nome));
                    return artista;
                }
            }
        } catch (SQLException e) {
            throw new ArtistaException("Erro ao buscar artista: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Artista> findAll() {
        List<Artista> lista = new ArrayList<>();
        String sql = "SELECT * FROM artista";
        try (PreparedStatement ps = ConexaoSQLite.getConexao().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Artista artista = new Artista();
                artista.setNome(rs.getString("nome"));
                artista.setAlbuns(buscarAlbunsDoArtista(artista.getNome()));
                lista.add(artista);
            }
        } catch (SQLException e) {
            throw new ArtistaException("Erro ao listar artistas: " + e.getMessage());
        }
        return lista;
    }

    private List<Album> buscarAlbunsDoArtista(String nomeArtista) {
        List<Album> albuns = new ArrayList<>();
        String sql = "SELECT nome FROM album WHERE artista = ?";
        try (PreparedStatement ps = ConexaoSQLite.getConexao().prepareStatement(sql)) {
            ps.setString(1, nomeArtista);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Album album = daoAlbum.find(rs.getString("nome"));
                    if (album != null) {
                        albuns.add(album);
                    }
                }
            }
        } catch (SQLException e) {
            throw new ArtistaException("Erro ao buscar álbuns do artista: " + e.getMessage());
        }
        return albuns;
    }
}