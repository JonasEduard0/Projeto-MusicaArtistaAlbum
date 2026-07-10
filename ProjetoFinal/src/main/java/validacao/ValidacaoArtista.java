/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package validacao;

import entidades.Artista;
import exceptions.ArtistaException;
/**
 *
 * @author Richard
 */
public class ValidacaoArtista {

    public Artista validacao(String nome) throws ArtistaException {

        Artista artista = new Artista();

        if (nome.isEmpty()) {
            throw new ArtistaException("Erro - Campo vazio: 'Nome'.");
        }

        artista.setNome(nome);

        return artista;
    }
}
