/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.IDaoArtista;
import entidades.Artista;
import exceptions.ArtistaException;
import java.util.List;
import validacao.ValidacaoArtista;

/**
 *
 * @author Richard
 */
public class ArtistaController {

    private IDaoArtista repositorio;
    private ValidacaoArtista validacao;

    public ArtistaController(IDaoArtista repositorio) {
        this.repositorio = repositorio;
        this.validacao = new ValidacaoArtista();
    }

    public void salvar(String nome) throws ArtistaException {

        Artista artista = validacao.validacao(nome);

        repositorio.save(artista);
    }

    public void atualizar(String nomeOriginal, String nome) throws ArtistaException {

        Artista artista = validacao.validacao(nome);

        repositorio.update(nomeOriginal, artista);
    }

    public void excluir(String nome) {

        repositorio.delete(nome);
    }

    public Artista buscar(String nome) {

        return repositorio.find(nome);
    }

    public List<Artista> listar() {

        return repositorio.findAll();
    }

}