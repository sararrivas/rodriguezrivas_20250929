/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package busquedabinaria;

/**
 *
 * @author UFG
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        //instanciamos la variable (referencia o puntero)
        BusquedaBinaria buscar = new BusquedaBinaria();
        int [] arreglo = {17, 19, 21, 23, 25, 27, 29, 31};
        
        int [][] matriz = {
            {1,3,5},
            {7,9,11},
            {13,15,17}
        };
        
        //Se establece un valor a buscar
        int a_buscar = 19;
        
        //Se implementa el metodo correspondiente a la busqueda de valores en arreglos
        //unidimensionales y mediante la herencia se realiza la ejecucion del metodo buscarEnteroArray(
        //enviando los parametros necesarios
        int posicion = buscar.buscarEnteroArray(arreglo, a_buscar);
        
        //Se evalua el resultado devuelto por el metodo
        if(posicion != -1){
            //Si encontro el valor
            System.out.println("El valor: "+a_buscar+" está en la posición: "+posicion);
        }else{
            //No encontro el valor
            System.out.println("No se encontro el valor de "+a_buscar);
        }
        
       // implementacion del metodo de busqueda en una matriz
       buscar.buscarEnteroMatriz(matriz, a_buscar);
        
    }
    
}
