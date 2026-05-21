package enpresa;

import java.util.Scanner;

public class Empresa {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingrese la cantidad total de registros: ");
        int cantidad = scanner.nextInt();
        
        int[] datos = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingrese registro " + (i+1) + ": ");
            datos[i] = scanner.nextInt();
        }
        
        int inicioActual = 0;
        int finActual = -1;
        int longitudActual = 0;
        int sumaActual = 0;
        
        int inicioMejor = 0;
        int finMejor = -1;
        int longitudMejor = 0;
        int sumaMejor = 0;
        
        for (int i = 0; i < datos.length; i++) {
            if (datos[i] >= 0) {
                if (longitudActual == 0) {
                    inicioActual = i;
                }
                longitudActual++;
                sumaActual += datos[i];
                finActual = i;
            } else {
                if (longitudActual > 0) {
                    if (longitudActual > longitudMejor) {
                        longitudMejor = longitudActual;
                        sumaMejor = sumaActual;
                        inicioMejor = inicioActual;
                        finMejor = finActual;
                    } else if (longitudActual == longitudMejor) {
                        double promActual = (double) sumaActual / longitudActual;
                        double promMejor = (double) sumaMejor / longitudMejor;
                        if (promActual < promMejor) {
                            sumaMejor = sumaActual;
                            inicioMejor = inicioActual;
                            finMejor = finActual;
                        }
                    }
                    longitudActual = 0;
                    sumaActual = 0;
                }
            }
        }
        
        if (longitudActual > 0) {
            if (longitudActual > longitudMejor) {
                longitudMejor = longitudActual;
                sumaMejor = sumaActual;
                inicioMejor = inicioActual;
                finMejor = finActual;
            } else if (longitudActual == longitudMejor) {
                double promActual = (double) sumaActual / longitudActual;
                double promMejor = (double) sumaMejor / longitudMejor;
                if (promActual < promMejor) {
                    sumaMejor = sumaActual;
                    inicioMejor = inicioActual;
                    finMejor = finActual;
                }
            }
        }
        
        if (longitudMejor > 0) {
            double promedio = (double) sumaMejor / longitudMejor;
            System.out.println("La racha mas extensa comienza en la posicion: " + (inicioMejor + 1));
            System.out.println("Termina en la posicion: " + (finMejor + 1));
            System.out.println("El promedio correspondiente es: " + promedio);
        } else {
            System.out.println("No hay registros validos.");
        }
        
        scanner.close();

	}

}
