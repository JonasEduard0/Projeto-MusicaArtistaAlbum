/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entidades.Musica;
import java.util.List;

/**
 *
 * @author Usuario
 */
public interface IDaoMusica {
    void save(Musica musica);
    
    void update(String titulo, Musica musica);
    
    void delete(String titulo);
    
    Musica find(String titulo);
    
    List<Musica> findAll();
}
