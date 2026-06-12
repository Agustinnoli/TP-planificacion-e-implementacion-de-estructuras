package aed;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Comparator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MaxHeapTest {
    private MaxHeap<Integer> MaxHeap;

    @BeforeEach
    public void setUp() {
        MaxHeap = new MaxHeap<Integer>(Comparator.naturalOrder()); //Inicializamos los Heap antes de cada test
    }
    

    @Test
    public void encolar_elementos_iguales() {
        MaxHeap.encolar(4);
        MaxHeap.encolar(4);
        MaxHeap.encolar(3);
        MaxHeap.encolar(4);
        MaxHeap.encolar(4);
        
        assertEquals(5, MaxHeap.longitud());
        assertEquals(4, MaxHeap.max());
        assertEquals(4, MaxHeap.desencolar());
        assertEquals(4, MaxHeap.desencolar());
        assertEquals(4, MaxHeap.desencolar());
        assertEquals(4, MaxHeap.desencolar());
        assertEquals(3, MaxHeap.desencolar());
    }

    @Test
    public void encolar_mayor_que_la_raiz() {
        MaxHeap.encolar(1);
        MaxHeap.encolar(3);
        MaxHeap.encolar(5);
        MaxHeap.encolar(10);

        assertEquals(4, MaxHeap.longitud());

        assertEquals(10, MaxHeap.desencolar());
        assertEquals(5, MaxHeap.desencolar());
        assertEquals(3, MaxHeap.desencolar());
        assertEquals(1, MaxHeap.desencolar());

        assertEquals(0, MaxHeap.longitud());
    }

    @Test
    public void vacio() {
        MaxHeap.encolar(4);
        MaxHeap.encolar(68);
        MaxHeap.encolar(56);
        MaxHeap.encolar(70);
        MaxHeap.encolar(20);
        MaxHeap.encolar(63);
        MaxHeap.encolar(65);
        MaxHeap.encolar(89);
        MaxHeap.encolar(78);
        MaxHeap.encolar(66);
        assertEquals(10, MaxHeap.longitud());

        assertEquals(89, MaxHeap.desencolar());
        assertEquals(78, MaxHeap.desencolar());
        assertEquals(70, MaxHeap.desencolar());
        assertEquals(68, MaxHeap.desencolar());
        assertEquals(66, MaxHeap.desencolar());
        assertEquals(65, MaxHeap.desencolar());
        assertEquals(63, MaxHeap.desencolar());
        assertEquals(56, MaxHeap.desencolar());
        assertEquals(20, MaxHeap.desencolar());
        assertEquals(4, MaxHeap.desencolar());
        assertEquals(0, MaxHeap.longitud());
        assertTrue(MaxHeap.vacio());
    }

    @Test
    public void encolar_y_desencolar() {
        MaxHeap.encolar(4);
        MaxHeap.encolar(68);
        MaxHeap.encolar(56);
        MaxHeap.encolar(70);
        assertEquals(70, MaxHeap.desencolar());
        assertEquals(68, MaxHeap.desencolar());
        assertEquals(56, MaxHeap.desencolar());
        MaxHeap.encolar(68);
        MaxHeap.encolar(63);
        MaxHeap.encolar(65);
        assertEquals(68, MaxHeap.desencolar());
        MaxHeap.encolar(89);
        MaxHeap.encolar(78);
        assertEquals(89, MaxHeap.desencolar());
        MaxHeap.encolar(66); 
        assertEquals(78, MaxHeap.desencolar());
        assertEquals(66, MaxHeap.desencolar());
        assertEquals(65, MaxHeap.desencolar());
        assertEquals(63, MaxHeap.desencolar());
        assertEquals(4, MaxHeap.desencolar());
        assertEquals(0, MaxHeap.longitud());
        assertTrue(MaxHeap.vacio());
    }

    @Test
    public void constructor_con_un_solo_elemento() {
        Integer[] arr = {10};
        Posicion[] posiciones = new Posicion[arr.length];
        MaxHeap<Integer> MaxHeap = new MaxHeap<>(arr, Comparator.naturalOrder(), posiciones);
    
        assertEquals(1, MaxHeap.longitud());
        assertEquals(10, MaxHeap.max());
    }
    
    @Test
    public void constructor_con_varios_elementos() {
        Integer[] arr = {5, 3, 8, 1, 6};
        Posicion[] posiciones = new Posicion[arr.length];
        MaxHeap<Integer> MaxHeap = new MaxHeap<>(arr, Comparator.naturalOrder(), posiciones);
    
        assertEquals(5, MaxHeap.longitud());
        assertEquals(8, MaxHeap.max());
        assertEquals(8, MaxHeap.desencolar());
        assertEquals(6, MaxHeap.desencolar());
        assertEquals(5, MaxHeap.desencolar());
        assertEquals(3, MaxHeap.desencolar());
        assertEquals(1, MaxHeap.desencolar());
    }
    
    @Test
    public void constructor_con_repetidos() {
        Integer[] arr = {4, 3, 4, 4, 4};
        Posicion[] posiciones = new Posicion[arr.length];
        MaxHeap<Integer> MaxHeap = new MaxHeap<>(arr, Comparator.naturalOrder(), posiciones);
        
        assertEquals(5, MaxHeap.longitud());
        assertEquals(4, MaxHeap.max());
        assertEquals(4, MaxHeap.desencolar());
        assertEquals(4, MaxHeap.desencolar());
        assertEquals(4, MaxHeap.desencolar());
        assertEquals(4, MaxHeap.desencolar());
        assertEquals(3, MaxHeap.desencolar());
    }
    
    @Test
    public void constructor_vacio() {
        Integer[] arr = {};
        Posicion[] posiciones = new Posicion[arr.length];
        MaxHeap<Integer> MaxHeap = new MaxHeap<>(arr, Comparator.naturalOrder(), posiciones);
    
        assertEquals(0, MaxHeap.longitud());
        assertTrue(MaxHeap.vacio());
    }

    int NCLAVES = 10000;
    @Test
    void stress() {

        //insertamos del 0 al 10000
        for (int i = 0; i < NCLAVES; i++) {
            MaxHeap.encolar(i);
            assertEquals(i + 1, MaxHeap.longitud());
        }
        //insertamos del 10000 al 19999
        for (int i = 0; i < NCLAVES; i++) {
            int valor = NCLAVES + i;
            MaxHeap.encolar(valor);
            assertEquals(valor, MaxHeap.max());
            assertEquals(NCLAVES + i + 1, MaxHeap.longitud());
        }
        //sacamos todos los elementos
        for (int i = 0; i < NCLAVES * 2; i++) {
            assertEquals(NCLAVES * 2 - i - 1, MaxHeap.desencolar());
            assertEquals(NCLAVES * 2 - i - 1, MaxHeap.longitud());
        }
        //vemos si se vació todo el heap
        assertTrue(MaxHeap.vacio());
    }
}
