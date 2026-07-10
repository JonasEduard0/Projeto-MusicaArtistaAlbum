package view;

import controller.AlbumController;
import controller.ArtistaController;
import controller.MusicaController;
import dao.DaoAlbumSQLite;
import dao.DaoArtistaSQLite;
import dao.DaoMusicaSQLite;
import java.awt.GridLayout;
import javax.swing.*;

public class MenuPrincipalFrame extends JFrame {

    public MenuPrincipalFrame() {

        setTitle("Sistema de Gerenciamento Musical");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 1, 10, 10));

        JButton btnMusica = new JButton("Cadastro de Músicas");
        JButton btnAlbum = new JButton("Cadastro de Álbuns");
        JButton btnArtista = new JButton("Cadastro de Artistas");

        btnMusica.addActionListener(e -> {
            MusicaController controller = new MusicaController(new DaoMusicaSQLite());
            new CadastroMusicaFrame(controller).setVisible(true);
        });

        btnAlbum.addActionListener(e -> {
            AlbumController controller = new AlbumController(new DaoAlbumSQLite());
            new CadastroAlbumFrame(controller).setVisible(true);
        });

        btnArtista.addActionListener(e -> {
            ArtistaController controller = new ArtistaController(new DaoArtistaSQLite());
            new CadastroArtistaFrame(controller).setVisible(true);
        });

        add(btnMusica);
        add(btnAlbum);
        add(btnArtista);
    }
}