package files;

import entidades.Musica;
import java.util.ArrayList;
import java.util.List;

public class SerializadorCSVMusica implements ISerializadorMusica {

    @Override
    public String toFile(List<Musica> musicas) {

        String csv = "Titulo;Duracao\n";

        for (Musica m : musicas) {
            csv += m.getTitulo() + ";"
                    + m.getDuracao()
                    + "\n";
        }

        return csv;
    }

    @Override
    public List<Musica> fromFile(String data) {

        List<Musica> musicas = new ArrayList<>();

        String[] linhas = data.split("\n");

        for (int i = 1; i < linhas.length; i++) {

            if (linhas[i].trim().isEmpty())
                continue;

            String[] partes = linhas[i].split(";");

            Musica musica = new Musica();

            musica.setTitulo(partes[0]);
            musica.setDuracao(Integer.parseInt(partes[1]));

            musicas.add(musica);
        }

        return musicas;
    }

}