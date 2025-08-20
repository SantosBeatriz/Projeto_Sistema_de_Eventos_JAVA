import java.util.*;

public class Usuario {
    private String nome;
    private String email;
    private String endereco;
    private List<Evento> eventosParticipando = new ArrayList<>();

    public Usuario(String nome, String email, String endereco) {
        this.nome = nome;
        this.email = email;
        this.endereco = endereco;
    }

    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getEndereco() { return endereco; }
    public List<Evento> getEventosParticipando() { return eventosParticipando; }

    public void participarEvento(Evento evento) {
        if (!eventosParticipando.contains(evento)) {
            eventosParticipando.add(evento);
        }
    }

    public void cancelarParticipacao(Evento evento) {
        eventosParticipando.remove(evento);
    }
}
