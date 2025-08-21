package app;

import modelo.Usuario;
import modelo.Evento;
import utilitario.EventoDAO;
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Main {

    //boolean valido = false;
    private static Usuario usuario;
    private static List<Evento> eventos = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); //para ler o que foi digitado
        eventos = EventoDAO.carregar();

        System.out.println("===> CADASTRO DE USUÁRIO <===");
        System.out.print("Nome: ");
        String nomeUsuario = sc.nextLine(); //pega tudo que foi digitado
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Telefone: ");
        String telefone = sc.nextLine();
        usuario = new Usuario(nomeUsuario, email, telefone);


        System.out.print("Show de bola! Agora sobre o evento:\n\n");
        System.out.println("===> CADASTRO DE EVENTO <===");
        System.out.print("Nome do evento: ");
        String nomeEvento = sc.nextLine();
        System.out.print("Endereco do evento: ");
        String endereco = sc.nextLine();
        System.out.print("Categorias do evento: \n");

        Evento.Categoria[] c = Evento.Categoria.values();
        for (int i = 0; i < c.length; i++) {
            System.out.println((i + 1) + ". " + c[i]);
        }
        //String categoria = sc.nextLine();
        // do { int opcao = sc.nextInt();} while (opcao >0 && opcao <4); ERRO
        int opcao;
        do {
            System.out.print("Digite o número da categoria do evento: ");
            opcao = sc.nextInt();
            sc.nextLine(); // ignora a quebra de linha
        } while (opcao < 1 || opcao > c.length);

        Evento.Categoria categoria = c[opcao - 1];
        System.out.print("Descrição do evento: ");
        String descricao = sc.nextLine();
        System.out.print("Digite a data do evento (dd/MM/yyyy): ");
        String dataStr = sc.nextLine();
        System.out.print("Digite a hora do evento (HH:mm): ");
        String horaStr = sc.nextLine();

        DateTimeFormatter fmtData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter fmtHora = DateTimeFormatter.ofPattern("HH:mm");

        LocalDateTime horario = LocalDateTime.parse(
                dataStr + " " + horaStr,
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
        );

        Evento evento = new Evento(nomeEvento, endereco, categoria, horario, descricao);
        eventos.add(evento);

        EventoDAO.salvar(eventos);

        System.out.println("\nEvento cadastrado com sucesso!\n");
        System.out.println(evento);
    }
    private static void listarEventos() {
        System.out.println("\n=== LISTA DE EVENTOS ===");
        if (eventos.isEmpty()) {
            System.out.println("Nenhum evento cadastrado.");
            return;
        }
        for (Evento evento : eventos) {
            System.out.println(evento);
        }
    }

}


