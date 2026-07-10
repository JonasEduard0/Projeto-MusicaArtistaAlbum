package dao;

import entidades.Album;
import java.util.List;
/**
 *
 * @author Usuario
 */
public interface IDaoAlbum {

    void save(Album album);

    void update(String nome, Album album);

    void delete(String nome);

    Album find(String nome);

    List<Album> findAll();

}
