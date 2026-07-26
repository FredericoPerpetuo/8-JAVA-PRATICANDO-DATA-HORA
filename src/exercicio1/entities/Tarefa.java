package exercicio1.entities;

import java.time.LocalDate;
import java.time.LocalTime;

public class Tarefa {
    private String descricao;
    private LocalDate data;
    private LocalTime hora;

    public Tarefa(String descricao) {
        this.descricao = descricao;
        this.data = LocalDate.now();
        this.hora = LocalTime.now();
    }

    @Override
    public String toString() {
        return  descricao + " - " + data + " - " + hora;
    }
}
