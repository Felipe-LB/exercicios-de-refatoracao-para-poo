package ExercicioTres;

import java.util.ArrayList;
import java.util.List;
public class RedeSocial {
    private static List<Usuario> usuarios = new ArrayList<>(); // Apenas nomes
    private static List<Post> posts = new ArrayList<>(); // Formato: "Autor: Mensagem"
    public static void main(String[] args) {
        //cria os objetos usuarios e dispensa o uso do metodo cadastrarUsuario
        Usuario alice = new Usuario("Alice");
        Usuario bob = new Usuario("Bob");

        // adiciona na lista
        usuarios.add(alice);
        usuarios.add(bob);

        criarPost(alice, "Hoje o dia está lindo!");
        criarPost(bob, "Estudando POO com Java.");
        criarPost(alice, "Refatoração é vida.");

        exibirFeed();
    }

    public static void criarPost(Usuario autor, String mensagem) {
        // cria o objeto post com autor e mensagem e adiciona na lista
        // dispensando o uso do if e postFormatado
        Post post = new Post(autor, mensagem);
        posts.add(post);
    }
    public static void exibirFeed() {
        System.out.println("\n--- FEED DE NOTÍCIAS ---");
        for (Post p : posts) {
            p.exibirPost();
        }
    }
}