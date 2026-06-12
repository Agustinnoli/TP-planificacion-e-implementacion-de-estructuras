package aed;

import java.util.Comparator;

public class CompararSuperavit implements Comparator<Ciudad>{
    @Override
    public int compare(Ciudad S1, Ciudad S2){
        int superavit1 = S1.ganancia - S1.perdida;
        int superavit2 = S2.ganancia - S2.perdida;
        if (superavit1 == superavit2)
            return Integer.compare(S2.ciudad, S1.ciudad);
        else 
            return Integer.compare(superavit1,superavit2);
    }
}
