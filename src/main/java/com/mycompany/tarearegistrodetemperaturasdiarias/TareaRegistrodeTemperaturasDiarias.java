
package com.mycompany.tarearegistrodetemperaturasdiarias;


public class TareaRegistrodeTemperaturasDiarias {

    public static void main(String[] args) {
       
    
        // Definimos ciudades, semanas y días
        String[] ciudades = {"Quito", "Loja"};
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        int semanas = 2;

        // Matriz 3D: [ciudades][semanas][días]
        double[][][] temperaturas = {
            { // Quito
                {15, 16, 14, 17, 18, 19, 20}, // Semana 1
                {14, 15, 16, 15, 17, 18, 19},  // Semana 2
                {38, 33, 12, 29, 17, 32, 22} // semana 3
            },
            { // Loja
                {20, 21, 22, 23, 22, 21, 20}, // Semana 1
                {19, 20, 21, 22, 23, 22, 21},  // Semana 2
                {33, 24, 26, 33, 29, 37, 26} // semana 3
            }
        };

        // Bucle anidado para calcular promedios
        for (int ciudad = 0; ciudad < ciudades.length; ciudad++) {
            System.out.println("\nTemperaturas promedio en " + ciudades[ciudad] + ":");

            for (int semana = 0; semana < semanas; semana++) {
                double suma = 0;
                for (int dia = 0; dia < dias.length; dia++) {
                    suma += temperaturas[ciudad][semana][dia];
                }
                double promedio = suma / dias.length;
                System.out.println("  Semana " + (semana + 1) + ": " + promedio + "°C");
            }
        }
    }
}

        
    

