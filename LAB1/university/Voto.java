package university;

public class Voto {
    private int c;
    private int  s;
    private int risultato;
    
    public Voto(int c, int s, int risultato){
        this.c = c;
        this.s = s;
        this.risultato = risultato;
    }

    public int getCorso(){
        return this.c;
    }
    public int getStudente(){
        return this.s;
    }
    public float getRis(){
        return this.risultato;
    }
}
