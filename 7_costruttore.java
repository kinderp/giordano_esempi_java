/******************************************************************************

 Il costruttore è il metodo di una classe che viene richiamato al momemento
 della creazione dell'oggetto con new. E' obbligatorio per  un  costrutore:

 1. Avere visibilita' public
 2. Avere lo stesso nome della classe
 3. Non avere alcun tipo di ritorno

 Java crea automaticamente un costruttore (vuoto, che non fa nulla) se non 
 viene esplicitamente dichiarato dal programmatore.Il costuttore di solito
 è usato per inizializzare gli attributi dell'oggetto della classe.
 Riprendendo il codice della classe Studente degli  esercizi precedenti si  
 nota subito che non avevamo dichiarato alcun costruttore.
 Lo capisco perchè il costruttore ha lo stesso nome della classe a cui appar-
 tiene.
 
 class Studente {
     // attributi della classe
     String nome;
     String cognome;
     int matricola;
     
     // metodi della classe (mangia e studia)
     public void mangia(){
         System.out.println("Sono " + this.nome + " " + this.cognome + " " + "e sto mangiando");
     }
     
     public void studia(){
         System.out.println("Sono " + this.nome + " " + this.cognome + " " + "e sto studiando");
     }
 }
 
 Il costruttore per la classe Studente sarebbe fatto in questo modo:
 
 public Studente(String nome, String cognome, int matricola){
     this.nome = nome;
     this.cognome = cognome;
     this.matricola = matricola;
 }
 
 Nota che si chiama Studente (deve avere lo stesso nome della classe), non ha 
 un tipo di ritorno ma ha obbligatoriamente visibilità public

*******************************************************************************/

public class Main
{
	public static void main(String[] args) {
		// creo un oggetto con il costuttore che ho creato
		Studente uno_studente = new Studente("Antonio", "Caristia", 2134);
		uno_studente.stampa();
	}
}

class Studente {
    String nome;
    String cognome;
    int matricola;
    
    // costruttore della classe
    // 1. è public
    // 2. ha lo stesso nome della classe Studente
    // 3. non ha tipo di ritorno
    public Studente(String nome, String cognome, int matricola){
        this.nome = nome;
        this.cognome = cognome;
        this.matricola = matricola;
    }
    
    // metodo di classe per stampare lo Studente
    // nota come il metodo ha il tipo di ritorno (void)
    public void stampa(){
        System.out.println("Sono " + this.nome + " " + this.cognome);
    }
}