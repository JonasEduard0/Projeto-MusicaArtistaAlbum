
package files;

import java.util.List;
import entidades.Musica;

    public interface ISerializadorMusica {
    String toFile(List<Musica> musica);
    
    List<Musica> fromFile(String data);
}
