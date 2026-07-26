package exemplos;

import java.time.*;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {
        //Data de hoje
        LocalDate dataHoje = LocalDate.now();
        System.out.println("Data de hoje: " + dataHoje);

        //Data definida manualmente
        LocalDate dataDefinida = LocalDate.of(2026, 3, 10);
        System.out.println("Data definida: " + dataDefinida);

        //Adicinando dias
        LocalDate dataMaisTrintaDias = dataDefinida.plusDays(30);
        System.out.println("Data definida mais 30 dias: " + dataMaisTrintaDias);

        System.out.println("--------------------------------------------------------------");

        //Formatando datas
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("\nEXIBINDO DATAS FORMATADAS");
        System.out.println("Data de hoje formatada: " + dataHoje.format(formato));
        System.out.println("Data definida formatada: " + dataDefinida.format(formato));
        System.out.println("Data definida mais 30 dias formatada: " + dataMaisTrintaDias.format(formato));

        System.out.println("--------------------------------------------------------------");

        //Fuso horário
        ZonedDateTime hoje = ZonedDateTime.now();
        System.out.println("Data hoje Brasil: " + hoje);
        ZonedDateTime hojeNy = hoje.withZoneSameInstant(ZoneId.of("America/New_York"));
        System.out.println("Data hoje New York: " + hojeNy);

        System.out.println("--------------------------------------------------------------");

        //Diferença entre datas e horas
        LocalTime inicio = LocalTime.of(9, 0);
        LocalTime fim = LocalTime.of(17, 30);
        Duration duracao = Duration.between(inicio, fim);
        System.out.println("Duração: " + duracao.toHours() + " horas e " + duracao.toMinutesPart() + " minutos");

        System.out.println("--------------------------------------------------------------");

        LocalDate dataPgto = LocalDate.parse("2025-10-30");
        LocalDate dataCompra = LocalDate.parse("2025-05-30");
        Period periodo = Period.between(dataPgto, dataPgto);
        System.out.println("Quantidade de dias: " + periodo.getDays());

    }
}
