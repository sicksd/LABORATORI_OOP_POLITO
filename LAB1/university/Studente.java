package university;

public class Studente {
    int ID;
    String nome;
    String cognome;
    private Corso[] corsi; 
    private Voto[] voti;
    private int esamiFatti;
    private int  nCorsiSeguiti;
    private float merito;

    public Studente(String nome, String cognome, int ID){
        this.nome = nome;
        this.cognome=cognome;
        this.ID = ID;
        this.corsi = new Corso[25];
        this.voti = new Voto[25];
        this.esamiFatti = 0;
        this.nCorsiSeguiti = 0;
        this.merito = 0;
    }

    public String getNome(){
        return this.nome;
    }
    public String getCognome(){
        return this.cognome;
    }
    public int getID(){
        return this.ID;
    }
    public int  getNumCorsiSeguiti(){
        return nCorsiSeguiti;
    }
    public void setCorsi(Corso c){
        this.corsi[nCorsiSeguiti++] = c; // errore deve puntare al corso che voglio
        return ;
        
    }
    public void setEsami(int c, int voto){
        this.voti[esamiFatti++] = new Voto(c, this.ID, voto);
    }
    public int getEsami(){
        return this.esamiFatti;
    }
    public float calcoloMedia(){
        float ris = 0; 
        int i;
        if(esamiFatti != 0){
            for(i = 0; i<this.esamiFatti;i++){
                ris += voti[i].getRis();
            }
            ris = ris/i;
            return ris;
        }
        else return -1;
    }
    public void calcolaMerito(){
        float media = this.calcoloMedia();
        if(media != -1){
            float bonus = (esamiFatti/nCorsiSeguiti)*10;
            this.merito = media+bonus;
        }
    }
    public String getCorsi(){
        String ris= "";
        for(int i = 0; i<nCorsiSeguiti; i++){
            ris = ris + this.corsi[i].getCorso();
        }
        return ris;
    }
    public String getStudent(){
        return this.ID + " " +this.nome + " "+ this.cognome + "\n";
    }
    
    
}
