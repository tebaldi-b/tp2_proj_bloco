// Aluno: Anna Livia Tebaldi Borges
// Disciplina: 26E4_5 - TP2
package tpbloco;

/**
 * Membro da comunidade academica. Classe abstrata: so existem Aluno, Professor e Funcionario.
 *Polimorfismo: getTipo() e getLimiteEmprestimos() sao definidos em cada subclasse.
 */

public abstract class Membro {
    private final String nome;
    private final int matricula;
    private boolean cadastroValido;
    

    protected Membro(String nome, int matricula, boolean cadastroValido) {
        this.nome = nome;
        this.matricula = matricula;
        this.cadastroValido = cadastroValido;
    }

    
    public String getNome() { return nome; }
    public int getMatricula() { return matricula; }
    public boolean isCadastroValido() { return cadastroValido; }
    public void setCadastroValido(boolean cadastroValido) { this.cadastroValido = cadastroValido; }

    
    /**Tipo do membro (aluno, professor ou funcionario). */
    public abstract String getTipo();

    /**Limite de emprestimos simultaneos. Pela especificacao e 3 para todos (RF03). */
    public int getLimiteEmprestimos() {
        return 3;
    }

    
    @Override
    public String toString() {
        return getTipo() + " " + nome + " (matricula " + matricula + ")";
    }
    
}
