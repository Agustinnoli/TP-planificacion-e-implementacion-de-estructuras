package aed;

public class Posicion{ 
    int pos;
    Posicion (int a){ //crear Posicion O(1)
        pos = a;
    }

    public void change(int a){
        pos = a;
    }

    public int index(){
        return pos;
    }
}
