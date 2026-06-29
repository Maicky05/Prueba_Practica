package com.jativa_landazuri;

import com.Miembro;

public class Main {
  public static void main(String[] args) {

System.out.println("--- 1. Carga de Clases e Instanciación con Herencia ---");
Miembro miembro1 = new Miembro("Carlos Mendoza");
System.out.println("\n--- Creación de un Segundo Objeto (Lo estático no se repite) ---");
Miembro miembro2 = new Miembro("Ana Gómez");
System.out.println();

System.out.println("--- 2. Configuración de Arreglo Asimétrico Semanal ---");
int[] planCarlos = {2, 3, 1}; 
miembro1.definirPlanSemanal(planCarlos);
int[][] datosMinutos = miembro1.getMinutosporEjercicio();
datosMinutos[0][0] = 15; datosMinutos[0][1] = 20; 
datosMinutos[1][0] = 10; datosMinutos[1][1] = 12; datosMinutos[1][2] = 25; // Día 1
datosMinutos[2][0] = 40; 

System.out.println("Miembro: " + miembro1.getNombre() + " (ID: " + miembro1.getId() + ")");
System.out.println("Total minutos entrenados: " + miembro1.calcularTotalMinutos() + " min.");
System.out.println("Minutos entrenados en el Día 1: " + miembro1.calcularTotalMinutos(1) + " min.");
System.out.println();

System.out.println("--- 3. Procesamiento de Pagos Polimórficos ---");
double mensualidad = 45.50;
MetodoPago pasarela;
pasarela = new PagoConTarjeta();
pasarela.procesarPago(mensualidad);
pasarela = new PagoconTransferencia();
pasarela.procesarPago(mensualidad);
}
}