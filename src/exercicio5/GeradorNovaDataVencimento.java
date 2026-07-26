package exercicio5;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class GeradorNovaDataVencimento {
    public static void main(String[] args) {
        LocalDate dtVencimento = LocalDate.of(2025, 3, 20);
        LocalDate novaDtVencimento = dtVencimento.plusMonths(1);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        System.out.println("Data de vencimento original = " + dtVencimento.format(formatter));
        System.out.println("Nova data de vencimento = " + novaDtVencimento.format(formatter));
    }
}
