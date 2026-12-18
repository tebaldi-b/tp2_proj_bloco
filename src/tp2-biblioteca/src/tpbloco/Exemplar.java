// Aluno: Anna Livia Tebaldi Borges
// Disciplina: 26E4_5 - TP2
package tpbloco;

/** Copia fisica de um Livro, identificada pelo codigo de patrimonio. */
public class Exemplar {
    private final int patrimonio;
    private final Livro livro;
    private EstadoConservacao estado;
    private boolean emprestado;
    

    public Exemplar(int patrimonio, Livro livro, EstadoConservacao estado) {
        this.patrimonio = patrimonio;
        this.livro = livro;
        this.estado = estado;
        this.emprestado = false;
        
    }

    
    public int getPatrimonio() { return patrimonio; }
    public Livro getLivro() { return livro; }
    public EstadoConservacao getEstado() { return estado; }
    public boolean isEmprestado() { return emprestado; }

    
    /**Somente o bibliotecario regulariza a condicao do exemplar (RF14). */
    public void setEstado(EstadoConservacao estado) { this.estado = estado; }

    
    /** Exemplar so pode ser emprestado se estiver livre E em bom estado (RF04, RF05). */
    public boolean isDisponivel() {
        return !emprestado && estado == EstadoConservacao.BOM;
    }

    
    public void emprestar() throws ExemplarIndisponivelException {
        if (estado != EstadoConservacao.BOM) {
            throw new ExemplarIndisponivelException("Exemplar " + patrimonio + " danificado e fora de circulacao.");
        }
        if (emprestado) {
            throw new ExemplarIndisponivelException("Exemplar " + patrimonio + " ja possui emprestimo ativo.");
        }
        emprestado = true;
    }

    
    public void devolver() {
        emprestado = false;
    }
    

    @Override
    public String toString() {
        return "Exemplar " + patrimonio + " [" + livro.getTitulo() + "] estado=" + estado
                + ", emprestado=" + emprestado;
        
    }
    
}
