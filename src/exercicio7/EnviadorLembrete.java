package exercicio7;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class EnviadorLembrete {
    public static void main(String[] args) {
        LocalDate dtVencimento = LocalDate.of(2025, 3, 30);
        LocalDate dtLembrete = dtVencimento.minusDays(5);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        System.out.println("Data vencimento: " + dtVencimento.format(formatter));
        System.out.println("Data do lembrete: " + dtLembrete.format(formatter));
    }
}
