package exercicio9;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class ConversorHorario {
    public static void main(String[] args) {
        ZonedDateTime horarioBrasil = ZonedDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        ZonedDateTime horarioAustralia = horarioBrasil.withZoneSameInstant(ZoneId.of("Australia/Sydney"));

        System.out.println("Horário Brasil: " + horarioBrasil.format(formatter));
        System.out.println("Horário Australia: " + horarioAustralia.format(formatter));
    }
}
