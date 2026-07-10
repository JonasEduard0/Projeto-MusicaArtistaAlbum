package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexaoSQLite {

    private static final String URL = "jdbc:sqlite:musicas.db";
    private static Connection conexao;

    private ConexaoSQLite() {}

    public static Connection getConexao() {
        try {
            if (conexao == null || conexao.isClosed()) {
                conexao = DriverManager.getConnection(URL);
                criarTabelas();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar ao banco: " + e.getMessage());
        }
        return conexao;
    }

    private static void criarTabelas() throws SQLException {
        String sqlArtista = "CREATE TABLE IF NOT EXISTS artista ("
                + "nome TEXT PRIMARY KEY)";

        String sqlAlbum = "CREATE TABLE IF NOT EXISTS album ("
                + "nome TEXT PRIMARY KEY, "
                + "dataLancamento INTEGER, "
                + "artista TEXT, "
                + "FOREIGN KEY(artista) REFERENCES artista(nome))";

        String sqlMusica = "CREATE TABLE IF NOT EXISTS musica ("
                + "titulo TEXT PRIMARY KEY, "
                + "duracao INTEGER, "
                + "album TEXT, "
                + "FOREIGN KEY(album) REFERENCES album(nome))";

        try (Statement stmt = conexao.createStatement()) {
            stmt.execute(sqlArtista);
            stmt.execute(sqlAlbum);
            stmt.execute(sqlMusica);
        }
    }
}