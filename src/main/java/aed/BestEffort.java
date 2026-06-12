package aed;

import java.util.ArrayList;
import java.util.Comparator;

public class BestEffort {
    private MaxHeap<Tupla> Antiguedad;  //punto 3
    private MaxHeap<Tupla> Redituables; //punto 4
    private MaxHeap<Ciudad> Superavit;   //punto 5 
    private Posicion[] CiudadesPosicion; //punto 5
    private int MayorGanancia; //punto 6
    private ArrayList<Integer> CiudadesConMayorGanancia; //punto 6 
    private int MayorPerdida; //punto 7
    private ArrayList<Integer> CiudadesConMayorPerdida; //punto 7 
    private int GananciaTotal; //punto 8
    private int CantidadDeTraslados; //punto 8

    
    public BestEffort(int cantCiudades, Traslado[] traslados){ //O(|C| + |T|)
        Ciudad[] ConstructorDeSuperavit = new Ciudad[cantCiudades];
        CiudadesConMayorGanancia = new ArrayList<>();
        CiudadesConMayorPerdida = new ArrayList<>();

        int i = 0;
        while(i < cantCiudades){ //O(|C|)
            Ciudad ciudad = new Ciudad(i);
            ConstructorDeSuperavit[i] = ciudad;
            CiudadesConMayorPerdida.add(i);
            CiudadesConMayorGanancia.add(i);
            i++;
        }
        CiudadesPosicion = new Posicion[cantCiudades];
        Comparator<Ciudad> comparador = new CompararSuperavit();
        Superavit = new MaxHeap<>(ConstructorDeSuperavit, comparador, CiudadesPosicion); //O(|C|) 
        
        MayorGanancia = 0;
        MayorPerdida = 0;
        GananciaTotal = 0;
        CantidadDeTraslados = 0;
        
        Comparator<Tupla> Comparador1 = new CompararFecha();
        Comparator<Tupla> Comparador2 = new CompararRedituable();

        Tupla[] Temporal= new Tupla[traslados.length]; 
        Posicion[] temporal1Posicions = new Posicion[traslados.length]; //O(|T|)
        Posicion[] temporal2Posicions = new Posicion[traslados.length]; //O(|T|)

        i = 0;
        while (i < traslados.length){ //O(|T|)
            Tupla tupla = new Tupla(traslados[i]); 
            Temporal[i] = tupla;
            i++;
        }
        
        Antiguedad = new MaxHeap<Tupla>(Temporal,Comparador1,temporal1Posicions); //O(|T|)
        Redituables = new MaxHeap<Tupla>(Temporal, Comparador2,temporal2Posicions); //O(|T|)
        
        i = 0;
        while (i < traslados.length){ //O(|T|)
            Antiguedad.obtener(temporal1Posicions[i]).CambiarPosicion1(temporal2Posicions[i]);
            Redituables.obtener(temporal2Posicions[i]).CambiarPosicion2(temporal1Posicions[i]);
            i++;
        }
    }

    public void registrarTraslados(Traslado[] traslados){
        int i = 0;
        while (i < traslados.length){ //la guarda se ejecuta O(|traslados|) veces, el while entero sería O(|traslados|log(|T|))
            Tupla tupla = new Tupla (traslados[i]);
            Posicion posicion1 = Antiguedad.encolar(tupla);  //O(log(|T|))
            Posicion posicion2 = Redituables.encolar(tupla); //O(log(|T|))
            Antiguedad.obtener(posicion1).CambiarPosicion1(posicion2);
            Redituables.obtener(posicion2).CambiarPosicion2(posicion1);
            i++;
        }
    }

    public int[] despacharMasRedituables(int n){ //O(n(log(|T|) + log(|C|))) 
        if (n > Redituables.longitud()){
            n = Redituables.longitud();}

        int[] IDS = new int[n]; //O(n)
        int i = 0;
        while (i < n){ //la guarda se ejecuta n veces, el while entero sería O(n (log(|T|) + log(|C|))) 
            Tupla tupla = Redituables.desencolar(); //O(log(|T|)) 
            Antiguedad.eliminar(tupla.Posicion2); //O(log(|T|)) 
            IDS[i] = tupla.value.id;
            
            //nos fijamos los balances de las ciudades involucradas y los actualizamos en caso de que sea necesario:
            //además actualizamos la ganancia y pérdida acumulada en ambas
            Posicion GanoPlata = CiudadesPosicion[tupla.value.origen];
            Posicion PerdioPlata = CiudadesPosicion[tupla.value.destino];
            Superavit.obtener(GanoPlata).CambiarGanancia(tupla.value.gananciaNeta);
            Superavit.actualizar(GanoPlata); //O(log(|C|))
            Superavit.obtener(PerdioPlata).CambiarPerdida(tupla.value.gananciaNeta);
            Superavit.actualizar(PerdioPlata); //O(log(|C|))

            if (Superavit.obtener(GanoPlata).ganancia > MayorGanancia){
                MayorGanancia = Superavit.obtener(GanoPlata).ganancia;
                CiudadesConMayorGanancia.clear(); //en caso de superar el máximo de ganancia, rearmamos la lista
                CiudadesConMayorGanancia.add(tupla.value.origen);
            }
            else if (Superavit.obtener(GanoPlata).ganancia == MayorGanancia){
                CiudadesConMayorGanancia.add(tupla.value.origen);
            }
                //igual que lo anterior, pero para pérdida
            if (Superavit.obtener(PerdioPlata).perdida > MayorPerdida){
                MayorPerdida = Superavit.obtener(PerdioPlata).perdida;
                CiudadesConMayorPerdida.clear();
                CiudadesConMayorPerdida.add(tupla.value.destino);
            }
            else if (Superavit.obtener(PerdioPlata).perdida == MayorPerdida){
                CiudadesConMayorPerdida.add(tupla.value.destino);
            }

            GananciaTotal += tupla.value.gananciaNeta;
            CantidadDeTraslados++; //estas 2 variables son para el promedio final
            i++;
        }
        return IDS;
    }

    public int[] despacharMasAntiguos(int n){ //este proc tiene las mismas complejidades que el anterior
        if (n > Redituables.longitud()){
            n = Redituables.longitud();}
            
        int[] IDS = new int[n];
        int i = 0;
        while (i < n){
            Tupla tupla = Antiguedad.desencolar();
            Redituables.eliminar(tupla.Posicion1);
            IDS[i] = tupla.value.id;
            
            Posicion GanoPlata = CiudadesPosicion[tupla.value.origen];
            Posicion PerdioPlata = CiudadesPosicion[tupla.value.destino];
            Superavit.obtener(GanoPlata).CambiarGanancia(tupla.value.gananciaNeta);
            Superavit.actualizar(GanoPlata);
            Superavit.obtener(PerdioPlata).CambiarPerdida(tupla.value.gananciaNeta);
            Superavit.actualizar(PerdioPlata);

            if (Superavit.obtener(GanoPlata).ganancia>MayorGanancia){
                MayorGanancia = Superavit.obtener(GanoPlata).ganancia;
                CiudadesConMayorGanancia.clear();
                CiudadesConMayorGanancia.add(tupla.value.origen);
            }
            else if (Superavit.obtener(GanoPlata).ganancia==MayorGanancia){
                CiudadesConMayorGanancia.add(tupla.value.origen);
            }

            if (Superavit.obtener(PerdioPlata).perdida>MayorPerdida){
                MayorPerdida = Superavit.obtener(PerdioPlata).perdida;
                CiudadesConMayorPerdida.clear();
                CiudadesConMayorPerdida.add(tupla.value.destino);
            }
            else if (Superavit.obtener(PerdioPlata).perdida==MayorPerdida){
                CiudadesConMayorPerdida.add(tupla.value.destino);
            }

            GananciaTotal += tupla.value.gananciaNeta;
            CantidadDeTraslados++;
            i++;
        }
        return IDS;
    }

    public int ciudadConMayorSuperavit(){
        return Superavit.max().ciudad; //O(1)
    }

    public ArrayList<Integer> ciudadesConMayorGanancia(){
        return CiudadesConMayorGanancia; //O(1)
    }

    public ArrayList<Integer> ciudadesConMayorPerdida(){
        return CiudadesConMayorPerdida; //O(1)
    }

    public int gananciaPromedioPorTraslado(){
        return GananciaTotal/CantidadDeTraslados; //O(1)
    }
}
