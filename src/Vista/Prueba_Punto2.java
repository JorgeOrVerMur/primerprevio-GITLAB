/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Vista;

import util.ufps.colecciones_seed.ListaS;

/**
 * Acá van los escenarios 1, 2y 3 del punto 2
 * @author colocoqué acá su nombre y código
 */
public class Prueba_Punto2 {
    
    public static void main(String[] args) {
                /*
        ListaS<Integer> numeros1=new ListaS();
        numeros1.insertarFin(2);
        numeros1.insertarFin(3);
        numeros1.insertarFin(4);
        numeros1.insertarFin(5);
        */
        
        ListaS<Integer> numeros1=new ListaS();
        int vector1[]={2,3,4,5};
        for(int dato:vector1)
            numeros1.insertarFin(dato);
        
        System.out.println("Repetidos:"+numeros1.getMasRepetidos());
        //System.out.println(numeros1.toString());
        
       /*
        ListaS<Integer> numeros2=new ListaS();
        numeros2.insertarFin(2);
        numeros2.insertarFin(3);
        numeros2.insertarFin(4);
        numeros2.insertarFin(5);
*/
        ListaS<Integer> numeros2=new ListaS();
        int vector2[]={2,3,4,5,4};
        for(int dato:vector2)
            numeros2.insertarFin(dato);
        
        System.out.println("Repetidos:"+numeros2.getMasRepetidos());
        //System.out.println(numeros2.toString());       

/*
        ListaS<Integer> numeros3=new ListaS();
        numeros3.insertarFin(2);
        numeros3.insertarFin(3);
        numeros3.insertarFin(4);
        numeros3.insertarFin(5);        
        */
        ListaS<Integer> numeros3=new ListaS();
        int vector3[]={2,3,2,4,5,4};
        for(int dato:vector3)
            numeros3.insertarFin(dato);
        
        System.out.println("Repetidos:"+numeros3.getMasRepetidos());
        //System.out.println(numeros3.toString());    
    }
    
}
