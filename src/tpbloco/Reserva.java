// Aluno: Anna Livia Tebaldi Borges
// Disciplina: 26E4_5 - TP2
package tpbloco;

import java.time.LocalDate;


/**Reserva vinculada ao LIVRO (nao a um exemplar especifico) -RF07.*/
public class Reserva {
    private final Livro livro;
    private final Membro membro;
    private final LocalDate dataReserva;

    public Reserva(Livro livro, Membro membro, LocalDate dataReserva) {
        this.livro = livro;
        this.membro = membro;
        this.dataReserva = dataReserva;
        
    }

    public Livro getLivro() { return livro; }
    public Membro getMembro() { return membro; }
    
    public LocalDate getDataReserva() { return dataReserva; }

    
    @Override
    public String toString() {
        return "Reserva de '" + livro.getTitulo() + "' por " + membro.getNome() + " em " + dataReserva;
        
    }
    
    
}
