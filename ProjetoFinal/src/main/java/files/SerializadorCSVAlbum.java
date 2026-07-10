package files;

import entidades.Album;
import java.util.ArrayList;
import java.util.List;

public class SerializadorCSVAlbum implements ISerializadorAlbum {

    @Override
    public String toFile(List<Album> albuns) {

        String csv = "Nome;AnoLancamento\n";

        for (Album a : albuns) {

            csv += a.getNome() + ";"
                    + a.getDataLancamento()
                    + "\n";
        }

        return csv;
    }

    @Override
    public List<Album> fromFile(String data) {

        List<Album> albuns = new ArrayList<>();

        String[] linhas = data.split("\n");

        for (int i = 1; i < linhas.length; i++) {

            if (linhas[i].trim().isEmpty())
                continue;

            String[] partes = linhas[i].split(";");

            Album album = new Album();

            album.setNome(partes[0]);
            album.setDataLancamento(Integer.parseInt(partes[1]));

            albuns.add(album);
        }

        return albuns;
    }

}