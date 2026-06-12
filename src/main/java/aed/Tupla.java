package aed;

public class Tupla{
    Posicion Posicion1;
    Posicion Posicion2;
    Traslado value;
    Tupla(Traslado valor){
        value = valor;
        Posicion1 = null;
        Posicion2 = null;
    }
    
    public  Posicion Posicion1(){
        return Posicion1;
    }
    
    public  Posicion Posicion2(){
        return Posicion2;
    }

    public void CambiarPosicion1(Posicion a){
        Posicion1 = a;
    } 
    
    public void CambiarPosicion2(Posicion a){
        Posicion2 = a;
    }  
}    
