/******************************************************************************

 L'overriding è la posssiblità delle classi derivate di sovrasrivere  i metodi 
 eredidati dalla classe base. Guarda in questo esempio come le classi Studente
 e Docente fanno overriding del metodo  stampa() ereditato  dalla  loro classe
 base (Persona). Questo  perchè ogni classe  figlia  ha bisogno di una propria
 implementazione del metodo stampa() per  stampare i  nuovi attributi che sono 
 stati aggiunti rispetto alla classe base.
 Nota come nei metodi stampa() di Studente e Docente  si riutilizza il  codice
 della classe padre attraverso super.stampa()  che richiama il  metodo  stampa
 della classe  padre. Super è anche utilizzato nei  costruttori di Studente  e 
 Docente per  richiamare il costruttore di Persona  (in questo modo: super() )

 Il Polimorfismo è la possibilità di un pezzo di codice di comportarsi in modo
 polimorfico cioè di modificare il proprio comportamento a runtime. Un esempio
 è il metodo stamp() nella classe Main che riceve un array di tipo Persona e 
 per ogni oggetto nel vettore richiama il corrispettivo metodo stampa(). Nell'
 array però ci sono 3 oggetti diversi, uno di tipo Persona,  uno  Studente ed 
 uno Docente. La stessa riga di codice x[i].stampa() si comporterà in maniera
 diversa a seconda del tipo dell'oggetto  richiamando il  metodo stampa() una
 volta di Persona poi di Studente ed infine di Docente.
*******************************************************************************/

public class Main
{
	public static void main(String[] args) {
		Persona antonio_rossi = new Persona("Antonio", "Rossi");
		Studente giordano_ales = new Studente("Giordano", "Ales", 1234);
		
		String[] corsi = {"TPSI", "INFORMATICA", "SISTEMI E RETI"};
		Docente antonio_caristia = new Docente("Antonio", "Caristia", corsi);
		
	    Persona[] vettore = new Persona[3];
	    vettore[0] = antonio_rossi;
	    vettore[1] = giordano_ales;
	    vettore[2] = antonio_caristia;
	    
	    Main.stampa(vettore);
 	}
 	
    public static void stampa(Persona[] x){
        for(int i=0; i<x.length; i++){
            x[i].stampa();
        }
    }
	
	
}

class Persona {
    private String nome;
    private String cognome;
    
    // costruttore classe Persona
    public Persona(String nome, String cognome){
        this.nome = nome;
        this.cognome = cognome;
    }
    
    // set e get Nome
    public String getNome(){
        return this.nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    // set e get Cognome
    public String getCognome(){
        return this.cognome;
    }
    public void setCognome(String cognome){
        this.cognome = cognome;
    }
    
    // metodo stampa di Persona
    public void stampa(){
        System.out.println("Sono " + this.nome + " " + this.cognome);
    }
}

class Studente extends Persona{
    private int matricola;
    
    // costruttore classe Persona
    public Studente(String nome, String cognome, int matricola){
        super(nome, cognome); // richiamo il costruttore della classe padre (Persona)
        this.matricola = matricola;
    }
    
    // set e get Matricola
    public int getMatricola(){
        return this.matricola;
    }
    public void setMatricola(int matricola){
        this.matricola = matricola;
    }
    
    // metodo stampa di Studente
    public void stampa(){
        // Non posso accedere a this.nome e this.cognome perchè privati nella classe padre
        //System.out.println("Sono " + this.nome + " " + this.cognome + " " + this.matricola);
        super.stampa();
        System.out.println("la mia matricola e'" + this.matricola);
    }
}

class Docente extends Persona{
    private String[] corsi;
    
    // costruttore classe Docente
    public Docente(String nome, String cognome, String[] corsi){
        super(nome, cognome);
        this.corsi = corsi;
    }
    
    // set e get Corsi 
    public String[] getCorsi(){
        return this.corsi;
    }
    public void setCorsi(String[] corsi){
        this.corsi = corsi;
    }
    
    // metodo stampa di Docente
    public void stampa(){
        super.stampa();
        System.out.println("Insegno i seguenti corsi:");
        for(int i=0; i<this.corsi.length; i++){
            System.out.println(this.corsi[i]);
        }
    }
}