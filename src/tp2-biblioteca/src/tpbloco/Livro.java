// Aluno: Anna Livia Tebaldi Borges
// Disciplina: 26E4_5 - TP2
package tpbloco;

/**Obra do acervo. Um livro possui varios exemplares. */
public class Livro {
    private final String titulo;
    private final String autor;
    private final String isbn;

    public Livro(String titulo, String autor, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
    }
    

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getIsbn() { return isbn; }

    @Override
    public String toString() {
        return titulo + " (" + autor + ", ISBN " + isbn + ")";
    }
    
}

