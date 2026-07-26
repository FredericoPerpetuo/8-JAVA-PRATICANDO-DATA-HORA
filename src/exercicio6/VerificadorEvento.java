package exercicio6;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class VerificadorEvento {
    public static void main(String[] args) {
        LocalDate dataEvento = LocalDate.of(2025, 3, 10);
        LocalDate dataAtual = LocalDate.now();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        boolean eventoJaOcorreu = dataEvento.isBefore(dataAtual);

        System.out.println("Data evento: " + dataEvento.format(formatter));
        System.out.println("Data atual: " + dataAtual.format(formatter));

        if(eventoJaOcorreu){
            System.out.println("O evento já ocorreu!");
        }else{
            System.out.println("O evento ainda não ocorreu");
        }
    }
}
