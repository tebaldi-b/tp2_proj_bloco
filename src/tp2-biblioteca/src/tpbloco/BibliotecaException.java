// Aluno: Anna Livia Tebaldi Borges
// Disciplina: 26E4_5 - TP2
package tpbloco;


/** Excecao base do sistema. Todas as recusas de regra de negocio herdam dela. */
public class BibliotecaException extends Exception {
    public BibliotecaException(String mensagem) {
        super(mensagem);
    }
    
}
