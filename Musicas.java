public class Musicas {

    String titulo;
    private String artista;
    private int duracao;
    private String genero;

    // Construtor padrão
    public Musicas() {
        this("Desconhecido", "Desconhecido", 0, "Desconhecido");
    }

    // Construtor com sobrecarga
    public Musicas(String titulo, String artista) {
        this(titulo, artista, 0, "Desconhecido");
    }

    // Construtor principal
    public Musicas(String titulo, String artista, int duracao, String genero) {
        setTitulo(titulo);
        setArtista(artista);
        setDuracao(duracao);
        setGenero(genero);
    }

    // GETTERS
    public String getTitulo() {
        return titulo;
    }

    public String getArtista() {
        return artista;
    }

    public int getDuracao() {
        return duracao;
    }

    public String getGenero() {
        return genero;
    }

    // SETTERS com validação
    public void setTitulo(String titulo) {
        if (titulo != null && !titulo.isEmpty()) {
            this.titulo = titulo;
        }
    }

    public void setArtista(String artista) {
        if (artista != null && !artista.isEmpty()) {
            this.artista = artista;
        }
    }

    public void setDuracao(int duracao) {
        if (duracao >= 0) {
            this.duracao = duracao;
        }
    }

    public void setGenero(String genero) {
        if (genero != null && !genero.isEmpty()) {
            this.genero = genero;
        }
    }

    @Override
    public String toString() {
        return "Título: " + titulo +
                "\nArtista: " + artista +
                "\nDuração: " + formatarDuracao(duracao) +
                "\nGênero: " + genero;
    }

    public static String formatarDuracao(int segundos) {
        int min = segundos / 60;
        int seg = segundos % 60;
        return String.format("%d:%02d", min, seg);
    }
}