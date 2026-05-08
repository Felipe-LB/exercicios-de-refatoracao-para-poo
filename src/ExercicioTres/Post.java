package ExercicioTres;

public class Post {
    private Usuario autor;
    private String mensagem;

    public Post(Usuario autor, String mensagem) {
        this.autor = autor;
        this.mensagem = mensagem;
    }

    public Usuario getAutor() {
        return autor;
    }

    public void setAutor(Usuario autor) {
        this.autor = autor;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }
    public void exibirPost(){
        System.out.printf(autor.getNome() + ": " +  mensagem + "\n" );
    };

}
