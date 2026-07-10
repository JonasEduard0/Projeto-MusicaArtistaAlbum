/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package validacao;

import entidades.Album;
import exceptions.AlbumException;
/**
 *
 * @author Richard
 */
public class ValidacaoAlbum {

    public Album validacao(String nome, String dataLancamento) throws AlbumException {

        Album album = new Album();

        if (nome.isEmpty()) {
            throw new AlbumException("Erro - Campo vazio: 'Nome'.");
        }
        album.setNome(nome);

        if (dataLancamento.isEmpty()) {
            throw new AlbumException("Erro - Campo vazio: 'Data de Lançamento'.");
        }

        try {
            album.setDataLancamento(Integer.parseInt(dataLancamento));
        } catch (NumberFormatException e) {
            throw new AlbumException("Erro - A data de lançamento deve ser um número inteiro.");
        }

        if (album.getDataLancamento() <= 0) {
            throw new AlbumException("Erro - Data de lançamento inválida.");
        }

        return album;
    }
}
