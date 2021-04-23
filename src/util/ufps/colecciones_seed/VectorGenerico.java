/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package util.ufps.colecciones_seed;

import Modelo.Figura;
import Vista.Prueba_Punto1;
import java.util.Arrays;



/**
 *  Nuestra primera estructura de datos : En seed la consiguen como Secuencia
 * https://gitlab.com/estructuras-de-datos/proyecto-seed
 * @author madar
 */
public class VectorGenerico<T> {
    
    private T []vector;
    private int posActual=0;
    

    public VectorGenerico() {
    }
    
    
    public VectorGenerico(int capacidad) {
        
        if (capacidad <=0)
            throw new RuntimeException("No se pueden crear vector con capacidad 0 o negativa");
        //Tips:
        // Crear a partir de object
        //T --> Object
        this.vector=(T[])new Object[capacidad];
    }
    
    public void add(T datoNuevo)
    {
        if(this.posActual>=this.length())
            throw new RuntimeException("No se puede insertar más elementos, llegó a su límite");
        this.vector[this.posActual]=datoNuevo;
        this.posActual++;
    
    }
    
    
    public T get(int indice)
    {
        if(indice<0 || indice >=this.vector.length)
            throw new RuntimeException("Índice fuera de rango");
            
        return this.vector[indice];
    }
    
    
    public void set(int indice, T datoNuevo)
    {
    /*
        abierta:
        if(indice<0 || indice >=this.vector.length)
            throw new RuntimeException("Índice fuera de rango");
      */
        
        if(indice<0 || indice >=this.posActual)
            throw new RuntimeException("Índice fuera de rango");
    this.vector[indice]=datoNuevo;
    }    
        
    
    public int length()
    {
        return this.vector.length;
    }
    
    
    public void clear()
    {
        this.vector=null;
        this.posActual=0;
    }

    /*
    @Override
    public String toString() {
        String msg="";
        for (T dato: vector)
            msg+=dato.toString()+",\t";
        
        return msg;
    }    
    */
    
    @Override
    public String toString() {
        String msg="";
        for(int i=0;i<this.vector.length;i++)
        {
                if(this.vector[i]!=null)
                    msg+= this.vector[i].toString()+"\t";
        }
        return msg;
    }
    
    
    public void  sort() {

        int j = 0;
        for (int i = 1; i < vector.length; i++) {
            T clave = vector[i];
            j = i - 1;
            while (j >= 0 && (((Comparable)vector[j]).compareTo(clave) == 1)) {
                T aux = vector[j + 1];
                vector[j + 1] = vector[j];
                vector[j] = aux;
                j = j - 1;
            }

        }
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 59 * hash + Arrays.deepHashCode(this.vector);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final VectorGenerico<?> other = (VectorGenerico<?>) obj;
        
        if(this.vector.length!=other.vector.length)
            return false;
        /**
         *  V={1,2,1} y Z={1,2,1} , V es igual a Z? --> Si
         * V={1,2,1} y Z={1,1,2} -> V no es igual a Z
         */
         
        for(int i=0;i<this.vector.length;i++)
        {
            if(!this.vector[i].equals(other.vector[i]))
                return false;
        }
        return true;
    }

   
    
    /**
     * Diferencia de conjunto
     * @param v3 vector 3 
     * @return un nuevo vector con la diferencia de conjunto
     */
    
    public VectorGenerico<T> getDiferencia(VectorGenerico<T> v3)
    {
        if(this.length()==0 || v3.length()==0){
            throw new RuntimeException("ERROR : el vector esta vacio");
        }
               VectorGenerico<T> vectorDiferencias= new VectorGenerico();
        


        for(int i=0; i<this.length();i++){
            for(int j=0; j<v3.length(); j++){
               if(this.get(i).equals(v3.get(j))){
                   vectorDiferencias.add(this.get(i));
               }
            }
        }
         /**
         *   _____          _   _                         
            | ____| __  __ (_) | |_    ___    ___         
            |  _|   \ \/ / | | | __|  / _ \  / __|        
            | |___   >  <  | | | |_  | (_) | \__ \  _   _ 
            |_____| /_/\_\ |_|  \__|  \___/  |___/ (_) (_)
         */
        
        return vectorDiferencias; 
    }
/*
    private Prueba_Punto1 pruebaPunto1 = new Prueba_Punto1();


public static void main (String [] args){

        VectorGenerico<Prueba_Punto1> listav1=new pruebaPunto1.
        ArrayList<Empleado> listaEmpleados = empresa.getEmpleados();
}
    */
    
    
}
