package aed;

import java.util.Comparator;

public class CompararFecha implements Comparator<Tupla>{
    @Override
    public int compare(Tupla T1, Tupla T2){
        return Integer.compare(T2.value.timestamp, T1.value.timestamp);
    }
}
