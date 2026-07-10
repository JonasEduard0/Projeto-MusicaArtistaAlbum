package validacao;

import entidades.Musica;
import exceptions.MusicaException;

/**
 *
 * @author Richard
 */
public class ValidacaoMusica {

    public Musica validacao(String titulo, String duracao) {

        Musica m = new Musica();

        if (titulo.isEmpty()) {
            throw new MusicaException("Erro - Campo vazio: 'Título'.");
        }
        m.setTitulo(titulo);

        if (duracao.isEmpty()) {
            throw new MusicaException("Erro - Campo vazio: 'Duração'.");
        }

        try {
            m.setDuracao(Integer.parseInt(duracao));
        } catch (NumberFormatException e) {
            throw new MusicaException("Erro - A duração deve ser um número inteiro.");
        }

        if (m.getDuracao() <= 0) {
            throw new MusicaException("Erro - A duração deve ser maior que zero.");
        }

        return m;
    }
}
