package aed;

public class Ciudad {
    int ciudad;
    int ganancia;
    int perdida;

    public Ciudad(int c){
        this.ciudad = c;
        this.ganancia = 0;
        this.perdida = 0;
    }

    public void CambiarGanancia(int ingreso){
        this.ganancia += ingreso;
    }

    public void CambiarPerdida(int egreso){
        this.perdida += egreso;
    }
}
