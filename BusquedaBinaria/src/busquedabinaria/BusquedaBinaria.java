/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package busquedabinaria;

/**
 *
 * @author UFG
 */
public class BusquedaBinaria {
 
    //Metodo para realizar una busqueda binaria de un arreglo unidimensional
    public int buscarEnteroArray(int[] arreglo, int valorBuscado){
        
        //Se declaran las variables de inicio y fin
        int inicio = 0;
        int fin = arreglo.length;
        
        
        //Se realiza la ejecucion de busqueda mientras el arreglo tenga al menos un elemento
        while(inicio<= fin) {
            
            //Se obtiene la posicion del centro del arreglo
            int medio= (inicio + fin)/2;
            
            //se evalua si el elemento en la posicion media es igual al valor buscado
            if(arreglo[medio] == valorBuscado){
                return medio;
                
            }else if (arreglo[medio]<valorBuscado){
                
                //se evalua si el elemento en la posicion media es menor que el valor buscado
                inicio = medio + 1;
            }else{
                //se deduce que el elemento es mayor, por lo tanto el fin cambia
                fin = medio - 1;
            }
        }
        
        //Se devuelve -1 cuando no hay valores encontrados
        return -1;
    }
    
    //Metodo para buscar un valor en una matriz
    public void buscarEnteroMatriz(int[][] matriz, int objetivo){
        
        //se declaran las filas y las columnas para conocer la dimension de la matriz
        int filas = matriz.length;
        int columnas = matriz[0].length;
        
        //Se establece el inicio y el fin de la matriz
        int inicio = 0;
        
        //cantidad total de elementos en la matriz
        int fin = (filas * columnas) -1;
        
        //bandera que indica si el valor fue encontrado o no en la matriz
        boolean encontrado = false;
        
        //se realiza una repeticion mientras la matriz posea al menos un elemento
        while(inicio <= fin){
            
            
            //se deduce el punto medio de la matriz
            int medio = (inicio+fin) /2;
            
            //se simula el arreglo bidimensional como un arreglo unidimensional
            int f = medio / columnas; //que fila es (cuantas filas completas existen antes del punto medio)
            int c = medio % columnas;//cual columna es
            
            //se evalua si el valor buscado se encuentra en la posicion media
            if (matriz[f][c] == objetivo){
                System.out.println("En la matriz, el elemento encontrado esta en la posicion ["+ f +"] ["+ c +"]");
                 //se establece la bandera como verdadera debido a que, se encontro el valor buscado
                encontrado = true;
               break;
            }else if (matriz[f][c]< objetivo){
                //se ebalia si el valor del punto medio es menor que el valor buscado
                inicio = medio + 1;
            }else {
                //entonces el valor del punto medio encontrado es mayor
                fin = medio - 1;
            }
            
        }//fin del while
        
        //se evalua la bandera por si acasi no se encontro ningun valor
        if(encontrado == false){
            //se imprime la salida en la consola
            System.out.println("El elemento buscado no ha sido encontrado en la matriz");
        }
        
        
    }//Fin del metodo buscarEnteroMatriz
    
}
