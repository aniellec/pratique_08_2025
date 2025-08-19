package modelo;

//deve ter no minimo nome, endereço, categoria, horário e descrição de cada evento

import utilitario.EventoDAO;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public class Evento {
    private String nome;
    private String endereco;
    //private String categoria;
    private LocalDateTime horario;
    private String descricao;
    //private String[] categorias = {"Festa", "Show", "Teatro"};
    private Categoria categoria;
    public enum Categoria {
        FESTA,
        SHOW,
        TEATRO
    }
    //public Integer Categorias;
    private List<Usuario> participantes = new ArrayList<>();
    public boolean jaOcorreu() {
        return LocalDateTime.now().isAfter(horario);
    }
    List<Evento> eventos = EventoDAO.carregar();

    public Evento (String nome, String endereco, Categoria categoria, LocalDateTime horario, String descricao) {
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.horario = horario;
        this.descricao = descricao;
        //this.categorias = categorias;
    }

    public String getNome() { return nome; }
    public String getEndereco() { return endereco; }
    //public String getCategoria() { return categoria; }
    public LocalDateTime getHorario() { return horario; }
    public String getDescricao() { return descricao; }
    public Categoria getCategoria() { return categoria; }

    //public String getCategoriasAsString() {
    //    return String.join(", ", categorias);
    //}

    public String toString() {
        return categoria + " ~" + nome + "~" + " em " + endereco + " em " + horario + "\nMais infos: " + descricao;
    }
}

//private final String endereco;
