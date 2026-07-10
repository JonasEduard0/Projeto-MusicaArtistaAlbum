package controller;

import entidades.Musica;
import java.util.List;
import java.util.ArrayList;
import dao.IDaoMusica;
import validacao.ValidacaoMusica;

/**
 *
 * @author Richard
 */
public class MusicaController {

    private IDaoMusica repositorio;
    private ValidacaoMusica validacao;

    public MusicaController(IDaoMusica repositorio) {
        this.repositorio = repositorio;
        this.validacao = new ValidacaoMusica();
    }

    public void salvar(String titulo, String duracao) {

        Musica musica = validacao.validacao(titulo, duracao);

        repositorio.save(musica);
    }

    public void atualizar(String tituloOriginal, String titulo, String duracao) {

        Musica musica = validacao.validacao(titulo, duracao);

        repositorio.update(tituloOriginal, musica);
    }

    public void excluir(String titulo) {

        repositorio.delete(titulo);
    }

    public Musica buscar(String titulo) {

        return repositorio.find(titulo);
    }

    public List<Musica> listar() {

        return repositorio.findAll();
    }

}
