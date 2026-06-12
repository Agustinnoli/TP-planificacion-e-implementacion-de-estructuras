package aed;

import java.util.ArrayList;
import java.util.Comparator;

public class MaxHeap<T> {
    private class Nodo{
        Posicion pos;
        T value;
        Nodo(T valor, int a){ //crear nodo O(1)
            value = valor;
            pos = new Posicion(a);
        }
    }

    private ArrayList<Nodo> array;
    private Comparator<T> comparar;

    public MaxHeap(Comparator<T> a){ //crear lista vacia O(1)
        array= new ArrayList<Nodo>();
        comparar = a;
    }  
    
    public MaxHeap(T[] arr, Comparator<T> a, Posicion[] ArrayVacio){ //O(|arr|)
        comparar = a;                
        array= new ArrayList<Nodo>();
        int i = 0;
        while(i < arr.length){ //O(|arr|)
            Nodo nodo = new Nodo(arr[i], i);
            array.add(nodo); //agregar un elemento a un array O(1)
            ArrayVacio[i] = nodo.pos;              
            i++;
        }

        i = (i-1)/2;
        while(i >= 0){ //el algoritmo de Floyd se ejecuta en O(n)
            Posicion actual = new Posicion(i);
            siftDown(actual); //O(log(n))
            i--;
        }
    }
    
    public int longitud(){ //O(1)
        return array.size();
    }
    
    public T max(){ //O(1)
        return array.get(0).value;
    }

    public boolean vacio(){ //O(1)
        return array.size() == 0;
    } 

    public T obtener(Posicion h){ //O(1)
        return array.get(h.pos).value;
    }

    private void intercambiar(int i, int j){ //O(1)
        Nodo actual = array.get (i);
        array.set(i,array.get(j)); //O(1)
        array.set(j, actual);      //O(1)        
        array.get(i).pos.change(i);//O(1)         
        array.get(j).pos.change(j);//O(1)   
    }
    
    private void siftUp(Posicion Posicion){ //O(log(n)) (n = tamaño del Heap)
        int i = Posicion.index();
        if (i != 0){
            int p = (i-1)/2; //p es el "padre" de i
            while(i > 0 && comparar.compare(array.get(i).value,array.get(p).value) > 0){ //en el peor caso va a realizar log(n) operaciones
                intercambiar(i, p);
                i = p;
                p = (i-1)/2;
            }
        }
    }

    private void siftDown(Posicion Posicion){ //O(log(n)) (n = tamaño del Heap)
        boolean seguir = true;
        int i = Posicion.pos;
        int der = i*2+2; //hijo derecho de i
        int izq = i*2+1; //hijo izquierdo de i
        while(seguir){ //en cada iteración se "corta por la mitad el array" haciéndolo en el peor caso O(log(n))
            if(der < array.size() && //vemos si el nodo i tiene hijo derecho
            (comparar.compare(array.get(i).value,array.get(izq).value) < 0 || comparar.compare(array.get(i).value,array.get(der).value)<0)){ //O(1)
                // ^ evaluamos si alguno de los hijos es mayor que el nodo i ^
                if (comparar.compare(array.get(izq).value,array.get(der).value) > 0){  //ahora vemos cuál es el mayor de los 2
                    intercambiar(i, izq); //O(1)
                    i = izq;
                    der = i*2+2;
                    izq = i*2+1;
                }
                else {
                    intercambiar(i, der); //O(1)
                    i = der;
                    der = i*2+2;
                    izq = i*2+1;
                }
            } //en caso que no tenga hijo derecho pero sí izquierdo:
            else if(der == array.size() &&
                comparar.compare(array.get(i).value,array.get(izq).value) < 0){ //como el anterior, O(1)
                    intercambiar(i, izq); //O(1)
                    i = izq;
                    izq = i*2+1;
                    der = i*2+2;
                } 
                else //(si el nodo i no tiene hijos o es mayor que ambos)
                    seguir = false;
        }
    }
     
    public Posicion encolar(T elem){ //O(log(n))
        Nodo nodo = new Nodo(elem, array.size());
        array.add(nodo); //O(1)
        siftUp(nodo.pos); //O(log(n))
        return nodo.pos;
    }

    public T desencolar(){ //O(log(n))
        Nodo max = array.get(0); //O(1)
        Nodo ultimo = array.get(array.size()-1); //O(1)
        intercambiar(0, array.size()-1); //O(1)
        array.remove(array.size()-1); //O(1)
        siftDown(ultimo.pos); //O(log(n))
        return max.value;
    }
    
    public void eliminar(Posicion posicion){ //O(log(n))
        int i = posicion.pos;
        Nodo ultimo = array.get(array.size()-1);
        intercambiar(i, array.size()-1); //O(1)
        array.remove(array.size()-1); //O(1)

        if (i < array.size())
            actualizar(ultimo.pos); //O(log(n))
    }

    public void actualizar(Posicion Posicion){ //O(log(n))
            siftUp(Posicion);
            siftDown(Posicion);
    } //la gracia de esta parte es que si se ejecuta sift up, sift dowm no hace efecto y viceversa
      //por eso siempre uno en el peor caso va a ser O(log(n)) y el otro O(1) porque son incompatibles entre si
}
