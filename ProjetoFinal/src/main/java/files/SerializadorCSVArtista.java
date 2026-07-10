package files;

import entidades.Artista;
import java.util.ArrayList;
import java.util.List;

public class SerializadorCSVArtista implements ISerializadorArtista {

    @Override
    public String toFile(List<Artista> artistas) {

        String csv = "Nome\n";

        for (Artista a : artistas) {

            csv += a.getNome() + "\n";
        }

        return csv;
    }

    @Override
    public List<Artista> fromFile(String data) {

        List<Artista> artistas = new ArrayList<>();

        String[] linhas = data.split("\n");

        for (int i = 1; i < linhas.length; i++) {

            if (linhas[i].trim().isEmpty())
                continue;

            String[] partes = linhas[i].split(";");

            Artista artista = new Artista();

            artista.setNome(partes[0]);

            artistas.add(artista);
        }

        return artistas;
    }

}