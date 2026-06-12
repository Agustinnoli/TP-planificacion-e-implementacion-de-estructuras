package aed;

import java.util.Comparator;

public class CompararRedituable implements Comparator<Tupla>{
    @Override
    public int compare(Tupla T1, Tupla T2){
        if (T1.value.gananciaNeta == T2.value.gananciaNeta)
            return Integer.compare(T2.value.id, T1.value.id);
        else
            return Integer.compare(T1.value.gananciaNeta, T2.value.gananciaNeta);
        }
}
