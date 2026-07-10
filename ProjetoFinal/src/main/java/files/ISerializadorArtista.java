
package files;

import entidades.Artista;
import java.util.List;

public interface ISerializadorArtista {

    String toFile(List<Artista> artistas);

    List<Artista> fromFile(String data);

}
