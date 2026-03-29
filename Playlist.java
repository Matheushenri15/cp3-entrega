import java.util.ArrayList;

public class Playlist {

    ArrayList<Musicas> musicas = new ArrayList<>();
    String nome;

    public Playlist(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public ArrayList<Musicas> getMusicas() {
        return musicas;
    }

    public void adicionarMusicas(Musicas m) {
        musicas.add(m);
    }
}