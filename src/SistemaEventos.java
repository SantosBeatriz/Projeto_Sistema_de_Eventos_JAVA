import java.util.*;
import java.time.*;
import java.io.*;

public class SistemaEventos {
    private List<Evento> eventos = new ArrayList<>();
    private Usuario usuario;
    private final String ARQUIVO = "events.data";
    private Scanner scanner = new Scanner(System.in);

    public void iniciar() {
        carregarEventos();
        cadastrarUsuario();
        while (true) {
            mostrarMenu();
            int opcao = Integer.parseInt(scanner.nextLine());
            switch (opcao) {
                case 1: cadastrarEvento(); break;
                case 2: listarEventos(); break;
                case 3: participarEvento(); break;
                case 4: listarEventosParticipando(); break;
                case 5: cancelarParticipacao(); break;
                case 6: listarEventosPorHorario(); break;
                case 7: listarEventosOcorrendoAgora(); break;
                case 8: listarEventosJaOcorridos(); break;
                case 9: salvarEventos(); System.exit(0); break;
                default: break;
            }
        }
    }

    private void mostrarMenu() {
        System.out.println("1. Cadastrar evento");
        System.out.println("2. Listar eventos");
        System.out.println("3. Participar de evento");
        System.out.println("4. Listar eventos que estou participando");
        System.out.println("5. Cancelar participacao em evento");
        System.out.println("6. Listar eventos ordenados por horario");
        System.out.println("7. Listar eventos ocorrendo agora");
        System.out.println("8. Listar eventos ja ocorridos");
        System.out.println("9. Sair");
    }

    private void cadastrarUsuario() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Endereco: ");
        String endereco = scanner.nextLine();
        usuario = new Usuario(nome, email, endereco);
    }

    private void cadastrarEvento() {
        System.out.print("Nome do evento: ");
        String nome = scanner.nextLine();
        System.out.print("Endereco: ");
        String endereco = scanner.nextLine();
        System.out.println("Categorias: ");
        for (Categoria c : Categoria.values()) {
            System.out.println(c.ordinal() + ". " + c);
        }
        int catIdx = Integer.parseInt(scanner.nextLine());
        Categoria categoria = Categoria.values()[catIdx];
        System.out.print("Horario (yyyy-MM-dd HH:mm): ");
        LocalDateTime horario = LocalDateTime.parse(scanner.nextLine().replace(" ", "T"));
        System.out.print("Descricao: ");
        String descricao = scanner.nextLine();
        eventos.add(new Evento(nome, endereco, categoria, horario, descricao));
    }

    private void listarEventos() {
        for (int i = 0; i < eventos.size(); i++) {
            System.out.println(i + ". " + eventos.get(i));
        }
    }

    private void participarEvento() {
        listarEventos();
        System.out.print("Escolha o evento para participar: ");
        int idx = Integer.parseInt(scanner.nextLine());
        if (idx >= 0 && idx < eventos.size()) {
            usuario.participarEvento(eventos.get(idx));
        }
    }

    private void listarEventosParticipando() {
        List<Evento> lista = usuario.getEventosParticipando();
        for (int i = 0; i < lista.size(); i++) {
            System.out.println(i + ". " + lista.get(i));
        }
    }

    private void cancelarParticipacao() {
        listarEventosParticipando();
        System.out.print("Escolha o evento para cancelar participacao: ");
        int idx = Integer.parseInt(scanner.nextLine());
        List<Evento> lista = usuario.getEventosParticipando();
        if (idx >= 0 && idx < lista.size()) {
            usuario.cancelarParticipacao(lista.get(idx));
        }
    }

    private void listarEventosPorHorario() {
        eventos.stream()
            .sorted(Comparator.comparing(Evento::getHorario))
            .forEach(System.out::println);
    }

    private void listarEventosOcorrendoAgora() {
        LocalDateTime agora = LocalDateTime.now();
        eventos.stream()
            .filter(e -> e.getHorario().isEqual(agora))
            .forEach(System.out::println);
    }

    private void listarEventosJaOcorridos() {
        LocalDateTime agora = LocalDateTime.now();
        eventos.stream()
            .filter(e -> e.getHorario().isBefore(agora))
            .forEach(System.out::println);
    }

    private void salvarEventos() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO))) {
            for (Evento e : eventos) {
                bw.write(e.getNome() + ";" + e.getEndereco() + ";" + e.getCategoria() + ";" + e.getHorario() + ";" + e.getDescricao());
                bw.newLine();
            }
        } catch (IOException ex) {
        }
    }

    private void carregarEventos() {
        File file = new File(ARQUIVO);
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] partes = linha.split(";");
                if (partes.length == 5) {
                    String nome = partes[0];
                    String endereco = partes[1];
                    Categoria categoria = Categoria.valueOf(partes[2]);
                    LocalDateTime horario = LocalDateTime.parse(partes[3]);
                    String descricao = partes[4];
                    eventos.add(new Evento(nome, endereco, categoria, horario, descricao));
                }
            }
        } catch (IOException ex) {
        }
    }
}
