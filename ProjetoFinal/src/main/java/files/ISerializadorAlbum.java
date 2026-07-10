
package files;

import entidades.Album;
import java.util.List;

public interface ISerializadorAlbum {
    
    String toFile(List<Album> albuns);
    
    List<Album> fromFile(String data);
}
