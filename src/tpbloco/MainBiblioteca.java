// Aluno: Anna Livia Tebaldi Borges
// Disciplina: 26E4_5 - TP2
package tpbloco;


import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;


/** Menu de console. Evolui o programa do TP1: agora delega as regras para a classe Biblioteca. */
public class MainBiblioteca {

	
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        carregarDadosIniciais(biblioteca);
        Scanner scanner = new Scanner(System.in);

        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== SISTEMA DE BIBLIOTECA UNIVERSITARIA (TP2) ===");
            System.out.println("1 - Realizar emprestimo");
            System.out.println("2 - Registrar devolucao");
            System.out.println("3 - Realizar reserva");
            System.out.println("4 - Consultar acervo e disponibilidade");
            System.out.println("5 - Listar multas / registrar pagamento");
            System.out.println("0 - Sair");

            try {
                opcao = lerInt(scanner, "Escolha uma opcao: ");
                switch (opcao) {
                    case 1: emprestar(biblioteca, scanner); break;
                    case 2: devolver(biblioteca, scanner); break;
                    case 3: reservar(biblioteca, scanner); break;
                    case 4: consultar(biblioteca); break;
                    case 5: multas(biblioteca, scanner); break;
                    case 0: System.out.println("Encerrando o sistema..."); break;
                    default: System.out.println("Opcao invalida.");
                }
            } catch (BibliotecaException e) {
                System.out.println("Recusado: " + e.getMessage());       // RNF02: motivo claro
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida: digite apenas numeros.");
            }
        }
        scanner.close();
    }

    private static void emprestar(Biblioteca b, Scanner sc) throws BibliotecaException {
        int mat = lerInt(sc, "Matricula do membro: ");
        int pat = lerInt(sc, "Codigo de patrimonio do exemplar: ");
        Emprestimo e = b.realizarEmprestimo(mat, pat, LocalDate.now());
        System.out.println("Emprestimo registrado! Prazo de devolucao: " + e.getPrazoDevolucao()
                + " (" + Emprestimo.PRAZO_DIAS + " dias corridos).");
    }

    
    private static void devolver(Biblioteca b, Scanner sc) throws BibliotecaException {
        int pat = lerInt(sc, "Codigo de patrimonio do exemplar: ");
        int dias = lerInt(sc, "Dias corridos desde a retirada ate a devolucao: ");
        // Simula a data de devolucao a partir da retirada, como no TP1
        Emprestimo ativo = null;
        for (Emprestimo e : b.getEmprestimos()) {
            if (e.isAtivo() && e.getExemplar().getPatrimonio() == pat) ativo = e;
        }
        if (ativo == null) {
            throw new RegistroNaoEncontradoException("Exemplar " + pat + " inexistente ou sem emprestimo ativo.");
        }
        Multa multa = b.registrarDevolucao(pat, ativo.getDataRetirada().plusDays(dias));
        if (multa == null) {
            System.out.println("Devolucao registrada dentro do prazo. Nenhuma multa gerada.");
        } else {
            System.out.println("Devolucao registrada com atraso. " + multa);
        }
    }

    private static void reservar(Biblioteca b, Scanner sc) throws BibliotecaException {
        System.out.print("ISBN do livro: ");
        String isbn = sc.nextLine().trim();
        int mat = lerInt(sc, "Matricula do membro: ");
        Reserva r = b.realizarReserva(isbn, mat, LocalDate.now());
        System.out.println("Reserva confirmada: " + r);
    }

    
    private static void consultar(Biblioteca b) {
        for (Exemplar e : b.consultarExemplares()) {
            System.out.println(e + (e.isDisponivel() ? " -> DISPONIVEL" : " -> INDISPONIVEL"));
        }
        
    }

    
    private static void multas(Biblioteca b, Scanner sc) throws BibliotecaException {
        List<Multa> lista = b.getMultas();
        if (lista.isEmpty()) {
            System.out.println("Nenhuma multa registrada.");
            return;
        }
        for (int i = 0; i < lista.size(); i++) {
            System.out.println((i + 1) + " - " + lista.get(i));
        }
        int n = lerInt(sc, "Numero da multa para pagar (0 = voltar): ");
        if (n != 0) {
            b.pagarMulta(n - 1);
            System.out.println("Pagamento registrado.");
        }
    }

    
    /**Le uma linha e converte para int. Lanca NumberFormatException se nao for numero. */
    private static int lerInt(Scanner sc, String mensagem) {
        System.out.print(mensagem);
        return Integer.parseInt(sc.nextLine().trim());
    }

    private static void carregarDadosIniciais(Biblioteca b) {
        Livro livro = new Livro("Algoritmos", "Fulano", "500");
        b.cadastrarLivro(livro);
        b.cadastrarExemplar(new Exemplar(1, livro, EstadoConservacao.BOM));
        b.cadastrarExemplar(new Exemplar(2, livro, EstadoConservacao.BOM));
        b.cadastrarExemplar(new Exemplar(3, livro, EstadoConservacao.DANIFICADO));

        b.cadastrarMembro(new Aluno("Ana", 1001, true));
        b.cadastrarMembro(new Funcionario("Bruno", 1002, false)); // cadastro invalido (fluxo alternativo)
        b.cadastrarMembro(new Professor("Carla", 1003, true));
        
    }
    
}
