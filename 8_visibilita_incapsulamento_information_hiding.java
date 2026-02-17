/******************************************************************************

 La visibilità si riferisce agli attributi ed ai metodi di una classe e 
 definisce chi può accedere e richiamre gli attributi e metodi degli og-
 getti di quella classe.
 
 Esistono tre livelli di visibilità:
 
 1. private
 2. protected
 3. public
 
 1. Gli attributi e i metodi privati possono essere acceduti solo all'
    interno della classe di appartenenza
    
 2. Gli  attributi e i metodi protected possono essere acceduti dagli
    oggetti appartenenti allo stesso pacakage o oggetti di classi 
    derivate (ereditarietà)

 3. Gli  attributi e i metodi public possono essere acceduti da tutti 
    gli oggetti
    
 Di solito  è buona norma definire tuti gli attributi di una classe di
 tipo  private in modo che nessuno al di fuori della  classe possa ge-
 stire l' inizializzazione  degli attributi e  fornire  un'interfaccia 
 all'esterno di metodi pubblici per costringere il cliente a usare gli
 attributi solo attraverso quest'interfaccia.
 
 La pratica di nascondere l'implementazione (la logica) interna ad una
 classe per fornire solo un'interfaccia di metodi pubblici da usare all'
 esterno è detta INFORMATION HIDING.
 
 La pratica di mantenere tutti i dati che serono alla classe per svolge-
 re il proprio lavoro (e di solito di tenerli privati) all'interno della
 classe così come i metodi che servono per manipolarLI ed  elaborarli  è 
 detta INCAPSULAMENTO.
*******************************************************************************/

public class Main
{
	public static void main(String[] args) {
		Studente uno_studente = new Studente("Antonio", "Caristia", 1234);
		uno_studente.stampa();
		
		// non setto i valori nel costrutore
		Studente anonimo = new Studente("","", 0);
		anonimo.stampa();
		
		// se volessi assegnare  successivamente  dei valori
		// allo studente anonimo non posso accedere ai campi
		// anonimo.nome anonimo.cognome e  anonimo.matricola
		// perchè sono private e questo  pezzo  di  codice è 
		// fuori dalla  classe Studente, siamo nella  classe 
		// Main. Sono  costretto  ad usare l'interfaccia che
		// la classe Studente espone  (cioè i metodi public)
		anonimo.setNome("Giordano");
		anonimo.setCognome("Ales");
		anonimo.setMatricola(4567);
		anonimo.stampa();
	}
}

class Studente {
    // gli attributi sono tutti private
    // devo fornire dei metodi pubblici
    // per accedere e inizializzarne i 
    // valori
    private String nome;
    private String cognome;
    int matricola;
    
    // costruttore della classe
    // 1. è sempre public
    // 2. non ha tipo di ritorno
    // 3. ha lo stesso nome della classe
    public Studente(String nome, String cognome, int matricola){
        this.nome = nome;
        this.cognome = cognome;
        this.matricola = matricola;
    }
    
    // devo fornire dei metodi pubblici per leggere i valori degli attributi
    // perchè ora sono privati e dall'esterno non c'è modo di accedervi
    // di solito questi metodi si chiamano set e get...ecco alcuni esempi
    
    // set e get per Nome
    public String getNome(){
        return this.nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    // set e get per Cognome
    public String getCognome(){
        return this.cognome;
    }
    public void setCognome(String cognome){
        this.cognome = cognome;
    }
    // set e get per Matricola
    public int getMatricola(){
        return this.matricola;
    }
    public void setMatricola(int matricola){
        this.matricola = matricola;
    }
    // metodo publico per stampare l'oggetto.
    // nota come il metodo è dentro la classe e quindi  può  accedere 
    // direttanebte agli attributi private con this.nome this.cognome
    public void stampa(){
        System.out.println("Sono " + this.nome + " " + this.cognome);
    }
}