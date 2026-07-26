package exercicio3;

import java.time.Duration;
import java.time.LocalTime;

public class CalculadorDuracaoHoras {
    public static void main(String[] args) {
        LocalTime inicio = LocalTime.of(14, 30, 0);
        LocalTime fim = LocalTime.of(16, 45, 0);

        Duration duration = Duration.between(inicio, fim);

        System.out.println("Duração = " + duration);
        System.out.println(String.format("Diferença de tempo: %d horas e %d minutos", duration.toHoursPart(), duration.toMinutesPart()));
    }
}
