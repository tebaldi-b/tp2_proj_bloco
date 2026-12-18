// Aluno: Anna Livia Tebaldi Borges
// Disciplina: 26E4_5 - TP2
package tpbloco;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;


/** Emprestimo de um Exemplar a um Membro. Fica ativo ate registrar a data efetiva de devolucao. */
public class Emprestimo {
    public static final int PRAZO_DIAS = 14; // RF01

    
    private final Exemplar exemplar;
    private final Membro membro;
    private final LocalDate dataRetirada;
    private final LocalDate prazoDevolucao;
    private LocalDate dataEfetivaDevolucao;

    public Emprestimo(Exemplar exemplar, Membro membro, LocalDate dataRetirada) {
        this.exemplar = exemplar;
        this.membro = membro;
        this.dataRetirada = dataRetirada;
        this.prazoDevolucao = dataRetirada.plusDays(PRAZO_DIAS);
    }

    
    public Exemplar getExemplar() { return exemplar; }
    public Membro getMembro() { return membro; }
    public LocalDate getDataRetirada() { return dataRetirada; }
    public LocalDate getPrazoDevolucao() { return prazoDevolucao; }
    public LocalDate getDataEfetivaDevolucao() { return dataEfetivaDevolucao; }

    public boolean isAtivo() {
        return dataEfetivaDevolucao == null;
    }

    
    /*Encerra o emprestimo e registra a data efetiva (RF08). */
    public void encerrar(LocalDate dataDevolucao) {
        this.dataEfetivaDevolucao = dataDevolucao;
    }

    
    /**Dias corridos de atraso ate a devolucao efetiva; 0 se no prazo (RF02). */
    public long calcularDiasAtraso(LocalDate dataDevolucao) {
        long dias = ChronoUnit.DAYS.between(prazoDevolucao, dataDevolucao);
        return Math.max(dias, 0);
    }

    @Override
    public String toString() {
        return "Emprestimo exemplar " + exemplar.getPatrimonio() + " -> " + membro.getNome()
                + " | retirada " + dataRetirada + " | prazo " + prazoDevolucao
                + (isAtivo() ? " | ATIVO" : " | devolvido em " + dataEfetivaDevolucao);
        
    }
    
    
}
