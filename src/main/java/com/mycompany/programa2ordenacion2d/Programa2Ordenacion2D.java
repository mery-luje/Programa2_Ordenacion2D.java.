/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.programa2ordenacion2d;

/**
 *
 * @author Mery Luje
 */
public class Programa2Ordenacion2D {

    public static void main(String[] args) {
      int[][] matriz = {
          {13,21,48},
          {45,76,29},
          {92,38,47}
      };
    System.out.println("Matriz Original:");
    imprimirmatriz(matriz);
    
    ordenarFila(matriz, 2);
    
    System.out.println("Matriz con la fila 2 ordenada:");
    imprimirmatriz(matriz);
    }
    
    public static void imprimirmatriz (int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
          for (int j = 0; j < matriz [i].length; j++) {
              System.out.print (matriz [i][j] + "\t");
          }
          System.out.println();
        }
    System.out.println();
    }
    
    public static void ordenarFila (int[][] matriz, int fila) {
        int n = matriz[fila].length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n -1; j++){
                if (matriz[fila][j] > matriz[fila][j + 1]) {
                    int temp = matriz[fila][j];
                    matriz[fila][j] = matriz[fila][j+1];
                    matriz[fila][j + 1] = temp;
                }
            }
        }
    }
    }

