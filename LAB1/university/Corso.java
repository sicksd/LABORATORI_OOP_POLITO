package university;

public class Corso {
    private String nomeC;
    private String nomeD;
    private int codiceC;
    private Studente[] studenti;
    private Voto[] voti;
    private int nVoti;
    private int nStudenti;

    public Corso(String nome, String nomeD, int NumC){
        this.nomeC = nome;
        this.nomeD = nomeD;
        this.codiceC = NumC;
        this.studenti  = new Studente[100];
        this.voti = new Voto[100];
        this.nVoti = 0;
        this.nStudenti = 0;
    
    }
    public String getNomeC(){
        return this.nomeC;
    }
    public String getNomeDoc(){
        return this.nomeD;
    }
    public int getCodice(){
        return this.codiceC;
    }
    public int getNumStudenti(){
        return nStudenti;
    }
    public void setNuovoStud(Studente s){
        this.studenti[nStudenti++] = s;
        return ;
    }
    public String getStudents(){
        String ris = "";
        for(int i = 0; i<nStudenti; i++){
            ris = ris + this.studenti[i].getStudent();
        }
        return ris;
    }
    public int getNumVoti(){
        return this.nVoti;
    }
    public float mediaCorso(){
        float ris=0; int i;
        if(nVoti != 0){
            for(i = 0; i<nVoti;i++){
                ris += this.voti[i].getRis();
            }
            ris = ris/i;
            return ris;
        }
        else return -1;
    }
    public void setVoti(int matricola, int voto){
        this.voti[nVoti++] = new Voto(this.codiceC, matricola, voto);
        return;
    }
   
    public String getCorso(){
        return this.getCodice() +","+ this.getNomeC() + ", " + this.getNomeDoc()+ "\n";
    }
        
    
    
}

