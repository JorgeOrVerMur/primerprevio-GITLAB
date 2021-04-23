/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Vista;

import Modelo.Figura;
import util.ufps.colecciones_seed.VectorGenerico;

/**
 *  Acá van los escenarios 1 y 2 del punto 1
 * @author colocoqué acá su nombre y código
 */
public class Prueba_Punto1 {
                //VectorGenerico<Figura> v1=new VectorGenerico(4);    
    
    public static void main(String[] args) {
             
        try{
                VectorGenerico<Figura> v1=new VectorGenerico(4);
                //Creando figuras:
                v1.add(new Figura("pentagono"));
                v1.add(new Figura("rombo"));
                v1.add(new Figura("cuadrado"));
                v1.add(new Figura("rectangulo"));
                
                System.out.println("Vector 1 {"+v1.toString()+"}");

                
                VectorGenerico<Figura> v2=new VectorGenerico(4);
                //Creando figuras:
                v2.add(new Figura("estrella"));
                v2.add(new Figura("cuadrado"));
                v2.add(new Figura("triangulo"));
                v2.add(new Figura("pentagono"));
                
                System.out.println("Vector 2 {"+v2.toString()+"}");     
                
                //System.out.println("Diferencia entre 1 y 2 "+v1.getDiferencia(v2).toString());                
                
                VectorGenerico<Integer> v4=new VectorGenerico(5);
                //Creando figuras:
                v4.add(1);
                v4.add(2);
                v4.add(3);
                v4.add(4);
                v4.add(5);
                
                System.out.println("Vector 3 {"+v4.toString()+"}");

                
                VectorGenerico<Integer> v5=new VectorGenerico(3);
                //Creando figuras:
                v5.add(3);
                v5.add(4);
                v5.add(5);
                
                System.out.println("Vector 4 {"+v5.toString()+"}");                   
                
                
                
        }catch(Exception e)
        {
            System.err.println(e.getMessage());
        }        
        
             
             
    }
   
}
