package br.org.serratec;

import java.util.Arrays;
import java.util.List;

public class TesteLista {
    public static void main(String[] args) {
        String[] carros = {"sandero","hb20","versa","ka","corsa"};
        List<String> ListaCarros = List.of(carros);

        //ListaCarros.set(0, "Fusca");
        carros[1] = "Fox";

        for (String carro : ListaCarros) {
            System.out.println(carro);
        }
    }
}
