package exercicio10;

import java.sql.SQLOutput;
import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ControladorDePonto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

        System.out.print("Hora de entrada (HH:mm): ");
        LocalTime entrada = LocalTime.parse(sc.nextLine(), formatter);
        System.out.print("Carga horária (em horas): ");
        int horas = sc.nextInt();
        sc.nextLine();//limpeza de buffer
        Duration cargaHoraria = Duration.ofHours(horas);
        System.out.print("Hora saida (HH:mm): ");
        LocalTime saida = LocalTime.parse(sc.nextLine(), formatter);
        LocalTime saidaPrevista = entrada.plusHours(horas);
        Duration horasTrabalhadas = Duration.between(entrada, saida);
        Duration saldoHoras = horasTrabalhadas.minus(cargaHoraria);


        System.out.println("Entrada: " + entrada.format(formatter));
        System.out.println("Saida prevista: " + saidaPrevista.format(formatter));
        System.out.println("Saída real: " + saida.format(formatter));
        System.out.println("Horas trabalhadas: "
                + (horasTrabalhadas.toHoursPart() == 1 ? horasTrabalhadas.toHoursPart() + " hora " : horasTrabalhadas.toHoursPart() + " horas ")
                + (horasTrabalhadas.toMinutesPart() == 1 ? horasTrabalhadas.toMinutesPart() + " minuto " : horasTrabalhadas.toMinutesPart() + " minutos " ));
        System.out.println("Saldo horas: "
                + (saldoHoras.toHoursPart() == 1 ? saldoHoras.toHoursPart() + " hora " : saldoHoras.toHoursPart() + " horas ")
                + (saldoHoras.toMinutesPart() == 1 ? saldoHoras.toMinutesPart() + " minuto " : saldoHoras.toMinutesPart() + " minutos " ));


        sc.close();
    }
}
