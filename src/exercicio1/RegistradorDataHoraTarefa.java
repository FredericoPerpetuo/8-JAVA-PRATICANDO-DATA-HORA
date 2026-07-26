package exercicio1;

import exercicio1.entities.Tarefa;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RegistradorDataHoraTarefa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Tarefa> tarefas = new ArrayList<>();

        while(true){
            System.out.print("Digite a tarefa ou fim para sair: ");
            String descricao = sc.nextLine();
            if(descricao.equalsIgnoreCase("fim")){
                break;
            }
            Tarefa tarefa = new Tarefa(descricao);
            tarefas.add(tarefa);
        }

        for(Tarefa tarefa : tarefas){
            System.out.println(tarefa);
        }
    }
}
