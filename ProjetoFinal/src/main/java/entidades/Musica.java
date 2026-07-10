package entidades;

public class Musica {
    private String titulo;
    private int duracao;

    @Override
    public String toString() {
        return "Musica{" + "titulo=" + titulo + ", duracao=" + duracao + '}';
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getDuracao() {
        return duracao;
    }
    
    public Musica(){
        this.titulo = "";
        this.duracao = 0;
    }
    
    public Musica(String titulo, int duracao){
        this.titulo = titulo;
        this.duracao = duracao;
    }
    
    public Musica(Musica outro){
        this.titulo = outro.titulo;
        this.duracao = outro.duracao;
    }
    
    public void copiar(Musica outro){
        this.titulo = outro.titulo;
        this.duracao = outro.duracao;
    }
    
}