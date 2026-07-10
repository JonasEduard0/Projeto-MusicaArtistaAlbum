
package entidades;

import java.util.List;
import java.util.ArrayList;

public class Artista{
    
    private String nome;
    private List<Album> albuns;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Album> getAlbuns() {
        return albuns;
    }

    public void setAlbuns(List<Album> albuns) {
        this.albuns = albuns;
    }
    
    public Artista(){
        this.nome = "";
        this.albuns = new ArrayList<>();
    }
    
    public Artista(String nome, List<Album> albuns){
        this.nome = nome;
        this.albuns = albuns;
    }
    
    public Artista(Artista outro){
        this.nome = outro.nome;
        this.albuns = new ArrayList<>();
        
        for(Album album : albuns){
            this.albuns.add(new Album(album));
        }
    }
    
    public void copiar(Artista outro){
        this.nome = outro.nome;
        this.albuns = new ArrayList<>();
        
        for(Album album : outro.albuns){
            this.albuns.add(new Album(album));
        }
    }
    
    public void addAlbum(Album a){
        albuns.add(a);
    }
    
    public void remove(Album a){
        albuns.remove(a);
    }
    
    public Album pesquisarAlbum(String nome){
        for(Album album : albuns){
            if(album.getNome().equalsIgnoreCase(nome)){
                return album;
            }
        }
        return null;
    }
    
    public Musica pesquisarMusica(String titulo){
        for(Album album : albuns){
            Musica musica = album.buscarPorTitulo(titulo);
            if(musica != null){
                return musica;
            }
        }
    return null;
    }
}
