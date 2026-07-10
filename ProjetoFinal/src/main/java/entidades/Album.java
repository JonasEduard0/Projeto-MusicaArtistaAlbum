
package entidades;

import java.util.List;
import java.util.ArrayList;

public class Album {
    
    private String nome;
    private int dataLancamento;
    protected List <Musica> musicas;

    @Override
    public String toString() {
        return "Album{" + "nome=" + nome + ", dataLancamento=" + dataLancamento + ", musicas=" + musicas + '}';
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getDataLancamento() {
        return dataLancamento;
    }

    public void setDataLancamento(int dataLancamento) {
        this.dataLancamento = dataLancamento;
    }

    public List<Musica> getMusicas() {
        return musicas;
    }

    public void setMusicas(List<Musica> musicas) {
        this.musicas = musicas;
    }
    
    public Album(){
        this.nome = "";
        this.dataLancamento = 0;
        this.musicas = new ArrayList<>();
    }
    
    public Album(String nome, int dataLancamento, List<Musica> musicas){
        this.nome = nome;
        this.dataLancamento = dataLancamento;
        this.musicas = musicas;
    }
    
    public Album(Album outro){
        this.nome = outro.nome;
        this.dataLancamento = outro.dataLancamento;
        
        this.musicas = new ArrayList<>();
        
        for(Musica musica : outro.musicas){
            this.musicas.add(new Musica(musica));
        }
    }
    
    public void copiar(Album outro){
        this.nome = outro.nome;
        this.dataLancamento = outro.dataLancamento;
        
        this.musicas = new ArrayList<>();
        
        for(Musica musica : outro.musicas){
            this.musicas.add(new Musica(musica));
        }
    }
    
    public void addMusica(Musica m){
        musicas.add(m);
        System.out.println("Música adicionada com sucesso!");
    }
    
    public void removeMusica(Musica m){
        musicas.remove(m);
        System.out.println("Música removida com sucesso!");
    }
    
    public Musica buscarPorTitulo(String titulo){
        for(Musica musica : musicas){
            if(musica.getTitulo().equalsIgnoreCase(titulo)){
                return musica;
            }
        }
        return null;
    }
}
