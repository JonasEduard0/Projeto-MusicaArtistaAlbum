package controller;

import dao.IDaoAlbum;
import entidades.Album;
import exceptions.AlbumException;
import java.util.List;
import validacao.ValidacaoAlbum;

public class AlbumController {

    private IDaoAlbum repositorio;
    private ValidacaoAlbum validacao;

    public AlbumController(IDaoAlbum repositorio) {
        this.repositorio = repositorio;
        this.validacao = new ValidacaoAlbum();
    }

    public void salvar(String nome, String dataLancamento) throws AlbumException {

        Album album = validacao.validacao(nome, dataLancamento);

        repositorio.save(album);
    }

    public void atualizar(String nomeOriginal, String nome, String dataLancamento) throws AlbumException {

        Album album = validacao.validacao(nome, dataLancamento);

        repositorio.update(nomeOriginal, album);
    }

    public void excluir(String nome) {

        repositorio.delete(nome);
    }

    public Album buscar(String nome) {

        return repositorio.find(nome);
    }

    public List<Album> listar() {

        return repositorio.findAll();
    }

}
