/******************************************************************************

  L'ereditarietà è una caratteristica offerta dai linguaggio di programmazione
  ad oggetti che permette di definire una gerachia di classi (una struttura ad
  albero esattamente uguale ad un albero genealogico). La classe in  cima alla 
  gerarchia è detta classe genitore (o classe base) le classi derivate (che er
  edita no dalla classe padre) sono dette classi figlie.
  
  La classi  derivate ereditano  tutti gli attributi  ed i metodi della classe
  base ed esclusione dei metodi e attributi privati.  Quindi attributi e meto-
  di privati NON VENGONO MAI EREDITANI.
  
  Le classi derivate possono ovviamente  aggiungere  i lori attributi e metodi
  oltre che ereditare qualli della classe base. (ESTENSIONE)
  
  Le classi  derivate  possono anche ridefinire il comportamente dei metodi er
  editati della classe base (OVERRIDING E OVERLOADING)

  In questo esempio si definisce la classe Persona con due atributi: nome e co
  gnome e con il metodo stampa()
  
  Poi definisco due classi derivate classe Studente e Docente che ereditano da
  Persona il nome, il cognome ed il metodo stampa().
  
  Studente estende la classe Persona aggiungendo l'attributo matricola
  Docente  estende la classe Persona aggiungendo l'attributo corsi
  
  Nota come nei costruttori di Studente e di Docente si richiami (per settare il
  nome ed il cognome) il costruttore  della  classe Persona attraverso la parola
  super(). Super si riferisce sempre all'oggetto della classe genenirore. Mentre
  this all'oggetto della classe corrente.
  
*******************************************************************************/

public class Main
{
	public static void main(String[] args) {
        Persona paolo_rossi = new Persona("Paolo", "Rossi");
        Persona mario_bianchi = new Persona("Mario", "Bianchi");
        
        Studente giordano_ales = new Studente("Giordano", "Ales", 2345);
        
        Docente antonio_caristia = new Docente("Antonio", "Caristia", null);
        String[] corsi = {"TPSI", "INFORMATICA", "SISTEMI E RETI"};
        antonio_caristia.setCorsi(corsi);
        
        paolo_rossi.stampa();
        mario_bianchi.stampa();
        
        giordano_ales.stampa();
        
        antonio_caristia.stampa();
        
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
}