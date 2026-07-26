package exercicio4;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class SomadorDias {
    public static void main(String[] args) {
        LocalDate dtInicio = LocalDate.of(2025, 3, 15);
        LocalDate dtEntrega = dtInicio.plusDays(15);
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        System.out.println("Data de início: " + dtInicio.format(formatador));
        System.out.println("Data de entrega: " + dtEntrega.format(formatador));

    }
}
