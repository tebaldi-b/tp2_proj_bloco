// Aluno: Anna Livia Tebaldi Borges
// Disciplina: 26E4_5 - TP2
package tpbloco;


/*Multa por atraso, vinculada ao membro e ao emprestimo que a originou (RF09). */
public class Multa {
    public static final double VALOR_DIARIO = 3.00; // suposicao registrada no TP1

    private final Membro membro;
    private final Emprestimo emprestimo;
    private final double valor;
    private boolean paga;

    public Multa(Membro membro, Emprestimo emprestimo, long diasAtraso) {
        this.membro = membro;
        this.emprestimo = emprestimo;
        this.valor = diasAtraso * VALOR_DIARIO;
        this.paga = false;
    }
    

    public Membro getMembro() { return membro; }
    public Emprestimo getEmprestimo() { return emprestimo; }
    public double getValor() { return valor; }
    public boolean isPaga() { return paga; }

    /** Registra o pagamento (RF17). */
    public void pagar() { this.paga = true; }

    
    @Override
    public String toString() {
        return String.format("Multa de R$ %.2f | %s | exemplar %d | %s", valor, membro.getNome(),
                emprestimo.getExemplar().getPatrimonio(), paga ? "PAGA" : "PENDENTE");
    }
    
    
}
