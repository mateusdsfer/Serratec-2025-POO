package org.serratec.exemplos.leituraArquivo;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LeituraArquivo {
    public static void main(String[] args) {
    File arquivo = new File("C:/urso/LeituraArquivo.txt.txt");

        try {
            Scanner sc = new Scanner(arquivo);
            System.err.println("Arquivo encontrado!");
        } catch (FileNotFoundException e) {
            System.err.println("Arquivo não encontrado!");
            e.printStackTrace();
        }
}
}
