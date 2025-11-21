
package com.mycompany.cuantosdias;

import java.util.*;
public class CuantosDias {

    public static void main(String[] args) {
        //Conversion del String a INT de la fecha inicial
        String fechainicial = "16/5/2020";
        String[] partesinicial = fechainicial.split("/");
        //Conversion del String a Int de la fecha final
        String fechafinal = "15/6/2025";
        String[] partesfinal = fechafinal.split("/");
        
        //Codigo que pasa el Año String al año Int de la fecha inicial 
        String Añofinicial = partesinicial[2]; 
        int AñoNumericoinicial = Integer.parseInt(Añofinicial);
        //codigo que pasa el Año String al año int de la fecha final
        String Añoffinal = partesfinal[2];
        int AñoNumericofinal = Integer.parseInt(Añoffinal);
        
        //Codigo que pasa el Mes String al mes Int de ambas fechas
        String mesinicial = partesinicial[1];
        int mesinicialnumerico = Integer.parseInt(mesinicial);
        String mesfinal = partesfinal[1];
        int mesfinalnumerico = Integer.parseInt(mesfinal);
        
        //Codigo que pasa el dia String al dia Int de ambas fechas
        String diainicial = partesinicial[0];
        int diainicialnumerico = Integer.parseInt(diainicial);
        String diafinal = partesfinal[0];
        int diafinalnumerico = Integer.parseInt(diafinal);
        
        //Codigo que establece la diferencia en dias entre años
        int diasaño = (365*(AñoNumericofinal-AñoNumericoinicial));
        
        //Codigo que establece la diferencia en dias entre meses        
        int diasmeses = 0;
        if (mesinicialnumerico == mesfinalnumerico){
            diasmeses = 0;
        } 
        else if (mesinicialnumerico < mesfinalnumerico){
            for (int i = (mesinicialnumerico+1); i <= mesfinalnumerico ; i++) {
                if (i == 4 || i == 6 || i == 9 || i == 11){
                    diasmeses += 30;
                }
                else if (i == 2){
                    diasmeses += 28;
                }
                else {
                    diasmeses += 31;
                }
            }
        }
        else if (mesinicialnumerico > mesfinalnumerico){
            for (int i = (mesfinalnumerico+1); i <= mesinicialnumerico; i++) {
                if (i == 4 || i == 6 || i == 9 || i == 11){
                    diasmeses -= 30;
                }
                else if (i == 2){
                    diasmeses -= 28;
                }
                else {
                    diasmeses -= 31;
                }
            }
        }

        //Codigo que establece el numero de dias
        int dias = 0;
        if (diainicialnumerico == diafinalnumerico){
            dias = 0;
        }
        else if (diainicialnumerico < diafinalnumerico){
            for (int i = diainicialnumerico; i < diafinalnumerico ; i++) {
                dias++;
            }
        }
        else if (diainicialnumerico > diafinalnumerico){
            for (int i = diafinalnumerico; i < diainicialnumerico; i++) {
                dias--;
            }
        }
        
        //Calculo de dias
        diasmeses += dias;
        diasaño += diasmeses;
        System.out.println(diasaño+"");
    }
}
