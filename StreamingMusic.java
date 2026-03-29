import java.util.ArrayList;
import java.util.Scanner;

/**
 * Sistema de Streaming de Música - CP2
 * Versão comentada
 */
public class StreamingMusic {


    // Lista que armazena todas as playlists do sistema.
    // Cada playlist representa um gênero musical.
    private static final ArrayList<Playlist> playlists = new ArrayList<>();

    private static final ArrayList<Usuario> usuarios = new ArrayList<>();

    // Array que armazena todas as músicas cadastradas.
    private static final Musicas[] colecao = new Musicas[100];

    // Variável que controla quantas músicas foram inseridas no array.
    private static int totalMusicas = 0;

    // Scanner utilizado para ler dados do usuário.
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int opcao;

        // Loop principal do sistema.
        // Continua executando até o usuário escolher sair (opção 0).
        do {
            exibirMenu();
            opcao = lerOpcao();
            processarOpcao(opcao);
        } while (opcao != 0);

        System.out.println("\nEncerrando o sistema.");
        scanner.close();
    }

    // Método responsável por exibir o menu de opções.
    public static void exibirMenu() {
        System.out.println("\n=== SISTEMA DE STREAMING ===");
        System.out.println("1. Cadastrar música");
        System.out.println("2. Listar Musica/Apagar Musica");
        System.out.println("3. Buscar por título");
        System.out.println("4. Listar músicas por gênero");
        System.out.println("5. Cadastrar usuario");
        System.out.println("6. Buscar usuario");
        System.out.println("0. Sair");
        System.out.print("Escolha: ");
    }

    // Método que lê a opção digitada pelo usuário.
    // Se o valor não for numérico, retorna -1.
    public static int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Método que busca uma playlist pelo nome do gênero.
    // Retorna a playlist se encontrar, ou null caso contrário.
    static Playlist BuscarPorGenero(String nome) {

        for (Playlist p : playlists) {
            if (p.nome.equalsIgnoreCase(nome)) {
                return p;
            }
        }

        return null;
    }

    // Método que decide qual ação executar com base na opção escolhida.
    public static void processarOpcao(int opcao) {

        switch (opcao) {

            case 1 -> cadastrarMusica();

            case 2 -> {listarMusicas();



                System.out.println("Deseja deletar alguma musica?S = 1, N = 0");
                int opc = Integer.parseInt(scanner.nextLine());
                if (opc == 1){

                    System.out.println("Escolha um indice para poder apagar uma musica da coleção: ");

                    int indice = Integer.parseInt(scanner.nextLine());
                    deletarMusica(indice);

                }


                break;


            }

            case 3 -> buscarPorTitulo();

            case 4 -> {
                System.out.println("Digite um gênero: ");
                String genero = scanner.nextLine();

                Playlist p = BuscarPorGenero(genero);

                // Verifica se a playlist existe antes de usar.
                if (p != null) {
                    p.getMusicas();
                } else {
                    System.out.println("Nenhuma música desse gênero.");
                }
            }
            case 5 -> cadastrarUsuarios();

            case 6 -> { System.out.println("Digite o nome do usuario: ");
                String nome = scanner.nextLine();

                Usuario u = buscarUsuario(nome);

                if(u == null){
                    System.out.println("Usuario nao encontrado.");
                    break;
                }

                // Se o usuário não tiver playlists
                if(u.playlists.isEmpty()){
                    System.out.println("Esse usuario nao possui musicas.");
                    break;
                }

                // Percorre playlists do usuário
                for (Playlist p : u.playlists){

                    System.out.println("\nGenero: " + p.nome);

                    // Se a playlist estiver vazia
                    if(p.musicas.isEmpty()){
                        System.out.println("Sem musicas nesse genero.");
                        continue;
                    }

                    // Percorre músicas da playlist
                    for (Musicas m : p.musicas){
                        System.out.println("------------------------");
                        System.out.println(m);
                    }
                }
            }


            case 0 -> {
            }

            default -> System.out.println("Opção inválida.");
        }
    }

    public static void cadastrarUsuarios(){
        System.out.println("Digite o nome do novo usuario: ");
        String  nomeUsuario = scanner.nextLine();
        Usuario usuario = buscarUsuario(nomeUsuario);

        if(usuario == null){
            usuario = new Usuario(nomeUsuario);
            usuarios.add(usuario);
            System.out.println("Usuario cadastrado com sucesso.");

        }
        else {
            System.out.println("Usuario ja existe.");
        }
    }



    public static Usuario buscarUsuario(String nome){
        for( Usuario u : usuarios){
            if (u.nome.equalsIgnoreCase(nome)){
                return u;

            }
        }
        return null;


    }


    // Método responsável por cadastrar uma nova música.
    public static void cadastrarMusica() {
        System.out.println("\n--- CADASTRAR MÚSICA ---");

        System.out.println("Digite o nome do usuário:");
        String nomeUsuario = scanner.nextLine();

        Usuario usuario = buscarUsuario(nomeUsuario);

        if(usuario == null){
            usuario = new Usuario(nomeUsuario);
            usuarios.add(usuario);
        }

        System.out.println("Título: ");
        String titulo = scanner.nextLine();
        if (titulo.isEmpty()) {
            System.out.println("Título inválido.");
            return;
        }

        System.out.println("Artista: ");
        String artista = scanner.nextLine();
        if (artista.isEmpty()) {
            System.out.println("Artista inválido.");
            return;
        }

        System.out.println("Duração (segundos): ");
        int duracao;

        try {
            duracao = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Duração inválida.");
            return;
        }

        System.out.println("Gênero: ");
        String genero = scanner.nextLine();
        if (genero.isEmpty()) {
            System.out.println("Gênero inválido.");
            return;
        }

        // Busca se já existe uma playlist com esse gênero.
        Playlist play = BuscarPorGenero(genero);

        // Cria o objeto música.
        Musicas musica = new Musicas(titulo, artista, duracao, genero);

        // Adiciona a música no array principal.
        if (totalMusicas < colecao.length) {
            colecao[totalMusicas] = musica;
            totalMusicas++;
            System.out.println("Música cadastrada com sucesso.");
        }

        // Se não existir playlist para esse gênero, cria uma nova.
        if (play == null) {
            play = new Playlist(genero);
            playlists.add(play);
        }

        // Adiciona a música dentro da playlist correspondente.
        play.adicionarMusicas(musica);

        Playlist playlistUsuario = null;

        for (Playlist p : usuario.playlists){
            if(p.nome.equalsIgnoreCase(genero)){
                playlistUsuario = p;
                break;
            }
        }

        if(playlistUsuario == null){
            playlistUsuario = new Playlist(genero);
            usuario.playlists.add(playlistUsuario);
        }

        playlistUsuario.adicionarMusicas(musica);







    }
    //Metodo para deletar uma musica por indice da coleção
    public static void deletarMusica (int indice){
        if (indice < 0 || indice > totalMusicas){
            System.out.println("Indice invalido, escolha um indice valido: ");
            return;
        }
        for (int i = indice; i < totalMusicas -1; i++){
            colecao[i] = colecao[i + 1];
        }
        colecao[totalMusicas - 1 ] = null;
        totalMusicas--;

        System.out.println("Musica deletada com sucesso da coleção de musicas.");

    }

    // Método que lista todas as músicas cadastradas.
    public static void listarMusicas() {
        System.out.println("\n--- MÚSICAS CADASTRADAS ---");

        if (totalMusicas == 0) {
            System.out.println("Nenhuma música cadastrada.");
            return;
        }

        for (int i = 0; i < totalMusicas; i++) {
            System.out.println("------------------------");
            System.out.println("Indice: " + i);
            System.out.println("Título: " + colecao[i].getTitulo());
            System.out.println("Artista: " + colecao[i].getArtista());
            System.out.println("Duração: " + formatarDuracao(colecao[i].getDuracao()));
            System.out.println("Gênero: " + colecao[i].getGenero());
        }
    }

    // Método que busca uma música pelo título.
    public static void buscarPorTitulo() {
        System.out.println("\n--- BUSCAR POR TÍTULO ---");

        System.out.print("Digite o título: ");
        String busca = scanner.nextLine();

        boolean encontrado = false;

        for (int i = 0; i < totalMusicas; i++) {
            if (colecao[i].titulo.equalsIgnoreCase(busca)) {
                System.out.println(colecao[i]);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Música não encontrada.");
        }
    }

    // Método que formata a duração de segundos para minutos:segundos.
    public static String formatarDuracao(int segundos) {
        int min = segundos / 60;
        int seg = segundos % 60;
        return String.format("%d:%02d", min, seg);
    }
}




