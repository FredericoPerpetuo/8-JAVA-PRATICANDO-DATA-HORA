package exercicio2;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class FormatadorDataHora {
    public static void main(String[] args) {
        LocalDate data = LocalDate.now();
        LocalTime hora = LocalTime.now();

        DateTimeFormatter formatadorData = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        DateTimeFormatter formatadorHora = DateTimeFormatter.ofPattern("HH:mm");

        System.out.println("Data formatada: " + data.format(formatadorData));
        System.out.println("Hora formatada: " + hora.format(formatadorHora) );
    }
}
