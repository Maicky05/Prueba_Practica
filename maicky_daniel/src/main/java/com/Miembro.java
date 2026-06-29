package com;
import com.jativa_landazuri.Persona;

public class Miembro extends Persona {

    private  int contadorid = 0 ;
    private int id ;
    private int[][] minutosporEjercicio ;

    static{
        System.out.println("[Sistema] Cargando infraestructura de Persona...");
    }
    {
    contadorid++ ;
    this.id = contadorid ;
    System.out.println("\"[Miembro] Registro deportivo detectado. Asignando ID correlativo: " + id);
    }
    public Miembro(String nombre) {
        super(nombre);
    }

    public void definirPlanSemanal(int[] ejerciciosPorDia){
        this.minutosporEjercicio = new int[ejerciciosPorDia.length][];
        for (int i = 0; i < ejerciciosPorDia.length; i++) {
            this.minutosporEjercicio[i] = new int[ejerciciosPorDia[i]];
        }
    }

    public int calcularTotalMinutos() {
        int total = 0 ;
        for (int i = 0; i < minutosporEjercicio.length; i++) {
            for (int j = 0; j < minutosporEjercicio.length; j++) {
            total += minutosporEjercicio[i][j] ;
            }
        }
        return total ;
        }
    
    public int calcularTotalMinutos(int dia ) {
        int totaldia = 0 ;
            for (int j = 0; j < minutosporEjercicio.length; j++) {
            totaldia += minutosporEjercicio[dia][j] ;
            }
        return totaldia ;
        }

    public int getContadorid() {
        return contadorid;
    }

    public int getId() {
        return id;
    }

    public int[][] getMinutosporEjercicio() {
        return minutosporEjercicio;
    }

  
   
        
    }

        
    

    

