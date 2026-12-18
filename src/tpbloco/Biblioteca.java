// Aluno: Anna Livia Tebaldi Borges
// Disciplina: 26E4_5 - TP2
package tpbloco;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**Classe coordenadora: guarda as colecoes do dominio e aplica as regras de negocio. */
public class Biblioteca {
    private final List<Livro> livros = new ArrayList<>();
    private final List<Exemplar> exemplares = new ArrayList<>();
    private final Map<Integer, Membro> membros = new HashMap<>(); // chave = matricula
    private final List<Emprestimo> emprestimos = new ArrayList<>();
    private final List<Reserva> reservas = new ArrayList<>();
    private final List<Multa> multas = new ArrayList<>();

    
    
    // ---------- cadastros (operacoes do bibliotecario) ----------
    public void cadastrarLivro(Livro livro) { livros.add(livro); }
    public void cadastrarExemplar(Exemplar exemplar) { exemplares.add(exemplar); }
    public void cadastrarMembro(Membro membro) { membros.put(membro.getMatricula(), membro); }

    
    // ---------- buscas ----------
    public Livro buscarLivro(String isbn) throws RegistroNaoEncontradoException {
        for (Livro l : livros) {
            if (l.getIsbn().equals(isbn)) return l;
        }
        throw new RegistroNaoEncontradoException("Livro com ISBN " + isbn + " nao encontrado no acervo.");
        
    }

    public Exemplar buscarExemplar(int patrimonio) throws RegistroNaoEncontradoException {
        for (Exemplar e : exemplares) {
            if (e.getPatrimonio() == patrimonio) return e;
        }
        
        throw new RegistroNaoEncontradoException("Exemplar " + patrimonio + " nao encontrado no acervo.");
    }

    public Membro buscarMembro(int matricula) throws RegistroNaoEncontradoException {
        Membro m = membros.get(matricula);
        if (m == null) {
            throw new RegistroNaoEncontradoException("Matricula " + matricula + " nao encontrada.");
        }
        return m;
    }

    
    /*RF16: membro precisa ter cadastro valido. */
    private Membro buscarMembroValido(int matricula) throws BibliotecaException {
        Membro m = buscarMembro(matricula);
        if (!m.isCadastroValido()) {
            throw new CadastroInvalidoException("Cadastro do membro " + m.getNome() + " invalido/inativo.");
        }
        return m;
    }

    
    // --------- UC: Realizar emprestimo ----------
    public Emprestimo realizarEmprestimo(int matricula, int patrimonio, LocalDate dataRetirada)
            throws BibliotecaException {
        Membro membro = buscarMembroValido(matricula);                      // <<include>> validar cadastro

        if (contarEmprestimosAtivos(membro) >= membro.getLimiteEmprestimos()) { // RF03
            throw new LimiteEmprestimosException("Limite de " + membro.getLimiteEmprestimos()
                    + " emprestimos ativos atingido.");
        }
        Exemplar exemplar = buscarExemplar(patrimonio);
        exemplar.emprestar();                                               // RF04, RF05 (lanca excecao)

        Emprestimo emp = new Emprestimo(exemplar, membro, dataRetirada);    // RF01
        emprestimos.add(emp);
        return emp;
    }

    // ---------- UC: Registrar devolucao (com multa) --------
    /** Retorna a Multa gerada, ou null se devolvido no prazo. */
    public Multa registrarDevolucao(int patrimonio, LocalDate dataDevolucao) throws BibliotecaException {
        Emprestimo emp = buscarEmprestimoAtivo(patrimonio);
        emp.encerrar(dataDevolucao);                                        // RF08
        emp.getExemplar().devolver();

        long diasAtraso = emp.calcularDiasAtraso(dataDevolucao);
        if (diasAtraso > 0) {                                               // <<extend>> calcular multa
            Multa multa = new Multa(emp.getMembro(), emp, diasAtraso);      // RF02, RF09
            multas.add(multa);
            return multa;
        }
        
        return null;
    }

    private Emprestimo buscarEmprestimoAtivo(int patrimonio) throws RegistroNaoEncontradoException {
        for (Emprestimo e : emprestimos) {
            if (e.isAtivo() && e.getExemplar().getPatrimonio() == patrimonio) return e;
        }
        throw new RegistroNaoEncontradoException("Exemplar " + patrimonio + " inexistente ou sem emprestimo ativo.");
    }
    

    // ------- UC: Realizar reserva ----------
    public Reserva realizarReserva(String isbn, int matricula, LocalDate data) throws BibliotecaException {
        Livro livro = buscarLivro(isbn);
        Membro membro = buscarMembroValido(matricula);                      // <<include>> validar cadastro

        boolean algumEmprestado = false;                                    // RF06
        for (Exemplar e : exemplares) {
            if (e.getLivro() == livro && e.isEmprestado()) {
                algumEmprestado = true;
                break;
            }
        }
        
        
        if (!algumEmprestado) {
            throw new ReservaNaoPermitidaException("Todos os exemplares estao disponiveis. Solicite o emprestimo.");
        }
        Reserva reserva = new Reserva(livro, membro, data);                 // RF07
        reservas.add(reserva);
        return reserva;
    }

    
    
    // --------- UC: Consultar acervo / gerenciar multas ----------
    public List<Exemplar> consultarExemplares() {
        return new ArrayList<>(exemplares);
    }

    public List<Multa> getMultas() { return new ArrayList<>(multas); }
    public List<Reserva> getReservas() { return new ArrayList<>(reservas); }
    public List<Emprestimo> getEmprestimos() { return new ArrayList<>(emprestimos); }

    /** RF17: registrar pagamento. */
    public void pagarMulta(int indice) throws RegistroNaoEncontradoException {
        if (indice < 0 || indice >= multas.size()) {
            throw new RegistroNaoEncontradoException("Multa " + (indice + 1) + " nao existe.");
        }
        multas.get(indice).pagar();
    }

    
    public int contarEmprestimosAtivos(Membro membro) {
        int total = 0;
        for (Emprestimo e : emprestimos) {
            if (e.isAtivo() && e.getMembro() == membro) total++;
        }
        return total;
        
    }
    
}
