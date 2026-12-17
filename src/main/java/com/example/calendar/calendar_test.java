package com.example.calendar;

import java.text.SimpleDateFormat;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class calendar_test {


    public static void main(String[] args) {

       int an  = 2026;
        int luna = 12;

        YearMonth yearMonth = YearMonth.of(an,luna).plusMonths(0);
        an = yearMonth.getYear();
        luna = yearMonth.getMonthValue();

        int zile_in_luna = yearMonth.lengthOfMonth();
        int incepe_luna = yearMonth.atDay(1).getDayOfWeek().getValue();

        List<String> list = new ArrayList<>();

        for(int a = 1 ; a <incepe_luna; a++){
            list.add("");
        }
        for (int a =  1 ; a <= zile_in_luna ; a++){
            list.add(String.valueOf(a));
        }

        System.out.println(list);

        YearMonth luna_trecut = YearMonth.of(an,luna).minusMonths(1);
        YearMonth luna_viitoare = YearMonth.of(an,luna).plusMonths(1);



    }

    public ArrayList<String> genereaza_vizual_luna(){
        YearMonth yearMonth1 = YearMonth.now();

        int an  = yearMonth1.getYear();
        int luna = yearMonth1.getMonthValue();

        YearMonth yearMonth = YearMonth.of(an,luna).plusMonths(0);

        int zile_in_luna = yearMonth.lengthOfMonth();
        int incepe_luna = yearMonth.atDay(1).getDayOfWeek().getValue();

        ArrayList<String> list = new ArrayList<>();

        for(int a = 1 ; a <incepe_luna; a++){
            list.add("");
        }
        for (int a =  1 ; a <= zile_in_luna ; a++){
            list.add(String.valueOf(a));
        }

        return list;
    }

}
