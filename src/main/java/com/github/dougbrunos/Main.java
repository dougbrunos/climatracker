package com.github.dougbrunos;

import com.github.dougbrunos.config.DatabaseConfig;
import com.github.dougbrunos.dao.CidadeDAO;
import com.github.dougbrunos.dao.CidadeDAOImpl;
import com.github.dougbrunos.dao.RegistroClimaDAO;
import com.github.dougbrunos.dao.RegistroClimaDAOImpl;
import com.github.dougbrunos.model.Cidade;
import com.github.dougbrunos.model.RegistroClima;
import com.github.dougbrunos.service.ApiService;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException, InterruptedException {
        ApiService service = new ApiService();

        RegistroClimaDAO registroClimaDAO = new RegistroClimaDAOImpl();
        CidadeDAO cidadeDAO = new CidadeDAOImpl();

        Scanner scanner = new Scanner(System.in);

        int op = 0;
        do {
            System.out.println("-- Menu --\n" +
                    "1 - Consultar clima\n" +
                    "2 - Ver histórico\n" +
                    "3 - Sair\n");
            System.out.print("Escolha a opção desejada: ");
            op = scanner.nextInt();

            scanner.nextLine();
            if (op == 1) {
                System.out.println("-- Consulta de clima --");

                System.out.print("Digite o nome da cidade: ");
                String nomeCidade = scanner.nextLine();

                System.out.print("Digite a UF da cidade: ");
                String uf = scanner.nextLine();

                RegistroClima rc = service.getClima(nomeCidade, uf);
                System.out.println("Temperatura: " + rc.getTemperatura());
                System.out.println("Umidade: " + rc.getUmidade());
            } else if (op == 2) {
                List<RegistroClima> registros = registroClimaDAO.listarTodos();
                for (RegistroClima registro : registros) {
                    Cidade cidade = cidadeDAO.buscarPorId(registro.getCidadeId());
                    System.out.println("-- " + registro.getId() + " --");
                    System.out.println("Cidade: " + cidade.getNome());
                    System.out.println("Temperatura: " + registro.getTemperatura());
                    System.out.println("Umidade: " + registro.getUmidade());
                    System.out.println("Descrição: " + registro.getDescricaoClima());
                    System.out.println("Data da Consulta: " + registro.getDataConsulta());
                    System.out.println("------");
                }
            } else if (op < 1 || op > 3) {
                System.out.println("Opção inválida!");
            }
        } while (op != 3);

        System.out.println("Saindo...");

    }

}