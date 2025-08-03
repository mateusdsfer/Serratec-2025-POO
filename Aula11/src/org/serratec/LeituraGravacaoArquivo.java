package org.serratec;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LeituraGravacaoArquivo {

    public static void main(String[] args) {

        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("Digite o nome do arquivo:");

            String nomeArquivo = sc.next();
            FileReader file = new FileReader(nomeArquivo);

            Scanner sc2 = new Scanner(file);
            List<Empregado> empregados = new ArrayList<>();

            while (sc2.hasNext()) {
                String linha = sc2.nextLine();
                if (!linha.isEmpty()) {
                    String[] dados = linha.split(";");
                    empregados.add(new Empregado(dados[0], dados[1], Double.parseDouble(dados[2])));
                }
            }
            sc2.close();
            sc.close();
            System.out.println("*******Dados importados do Arquivo******* ");
//			for (Empregado empregado : empregados) {
//				System.out.println(empregado);
//			}
            empregados.forEach(empregado -> {
                System.out.println(empregado);
                System.out.println("teste");
            });

            //Gravação dos dados da lista em um outro arquivo

        } catch (Exception e) {
            System.err.println("Arquivo não encontrado!");
        }
    }
}
