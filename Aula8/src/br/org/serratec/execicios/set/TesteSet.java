package br.org.serratec.execicios.set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class TesteSet {
    public static void main(String[] args) {
        Set<String> times = new TreeSet<>();

        times.add("flamengo");
        times.add("vasco");
        times.add("fluminense");
        times.add("botafogo");

        for (String time : times) {
            System.out.println(time);
        }
    }
}
