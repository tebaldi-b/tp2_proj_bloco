// Aluno: Anna Livia Tebaldi Borges
// Disciplina: 26E4_5 - TP2
package tpbloco;


public class Funcionario extends Membro {
    public Funcionario(String nome, int matricula, boolean cadastroValido) {
        super(nome, matricula, cadastroValido);
    }

    @Override
    public String getTipo() { return "Funcionario"; }
    
}
