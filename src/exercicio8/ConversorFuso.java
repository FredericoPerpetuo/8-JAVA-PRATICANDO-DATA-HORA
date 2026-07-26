package exercicio8;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class ConversorFuso {
    public static void main(String[] args) {
        ZonedDateTime agoraBrasil = ZonedDateTime.now();
        DateTimeFormatter formatterHorario = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        ZonedDateTime agoraTokyo = ZonedDateTime.now(ZoneId.of("Asia/Tokyo"));


        System.out.println("Agora no Brasil: " + agoraBrasil.format(formatterHorario));
        System.out.println("Agora no Tokyo: " + agoraTokyo.format(formatterHorario));
    }
}
