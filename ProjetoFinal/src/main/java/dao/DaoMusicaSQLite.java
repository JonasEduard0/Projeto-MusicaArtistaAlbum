package dao;

import entidades.Musica;
import exceptions.MusicaException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DaoMusicaSQLite implements IDaoMusica {

    @Override
    public void save(Musica musica) {
        String sql = "INSERT INTO musica (titulo, duracao) VALUES (?, ?)";
        try (PreparedStatement ps = ConexaoSQLite.getConexao().prepareStatement(sql)) {
            ps.setString(1, musica.getTitulo());
            ps.setInt(2, musica.getDuracao());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new MusicaException("Erro ao salvar música: " + e.getMessage());
        }
    }

    @Override
    public void update(String tituloOriginal, Musica musica) {
        String sql = "UPDATE musica SET titulo = ?, duracao = ? WHERE titulo = ?";
        try (PreparedStatement ps = ConexaoSQLite.getConexao().prepareStatement(sql)) {
            ps.setString(1, musica.getTitulo());
            ps.setInt(2, musica.getDuracao());
            ps.setString(3, tituloOriginal);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new MusicaException("Erro ao atualizar música: " + e.getMessage());
        }
    }

    @Override
    public void delete(String titulo) {
        String sql = "DELETE FROM musica WHERE titulo = ?";
        try (PreparedStatement ps = ConexaoSQLite.getConexao().prepareStatement(sql)) {
            ps.setString(1, titulo);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new MusicaException("Erro ao excluir música: " + e.getMessage());
        }
    }

    @Override
    public Musica find(String titulo) {
        String sql = "SELECT * FROM musica WHERE titulo = ?";
        try (PreparedStatement ps = ConexaoSQLite.getConexao().prepareStatement(sql)) {
            ps.setString(1, titulo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Musica(rs.getString("titulo"), rs.getInt("duracao"));
                }
            }
        } catch (SQLException e) {
            throw new MusicaException("Erro ao buscar música: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Musica> findAll() {
        List<Musica> lista = new ArrayList<>();
        String sql = "SELECT * FROM musica";
        try (PreparedStatement ps = ConexaoSQLite.getConexao().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Musica(rs.getString("titulo"), rs.getInt("duracao")));
            }
        } catch (SQLException e) {
            throw new MusicaException("Erro ao listar músicas: " + e.getMessage());
        }
        return lista;
    }
}