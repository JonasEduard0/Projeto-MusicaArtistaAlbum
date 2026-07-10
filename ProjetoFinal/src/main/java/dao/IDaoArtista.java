package dao;

import entidades.Artista;
import java.util.List;
/**
 *
 * @author Usuario
 */
public interface IDaoArtista {

    void save(Artista artista);

    void update(String nome, Artista artista);

    void delete(String nome);

    Artista find(String nome);

    List<Artista> findAll();

}
