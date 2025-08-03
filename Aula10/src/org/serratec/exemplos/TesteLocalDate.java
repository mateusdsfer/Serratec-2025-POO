package org.serratec.exemplos;

import java.time.LocalDate;
import java.time.Period;
import java.util.Locale;

public class TesteLocalDate {
    public static void main(String[] args) {
        LocalDate hoje = LocalDate.now();
        LocalDate dataManual = LocalDate.of(2025, 4, 15);
        LocalDate dataNacimento = LocalDate.of(2006, 6, 12);
        Locale locale = new Locale("pt", "BR");

        System.out.println(dataManual.plusDays(100));
        System.out.println(dataManual.getDayOfWeek());
        Period period = Period.between(dataNacimento, hoje);
        System.out.println("Sua idade é:"+period.getYears()+" meses "+period.getMonths()+" dias"+period.getDays());
    }
}
