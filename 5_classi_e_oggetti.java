/******************************************************************************

 Classi e oggetti. 
 Gli oggetti sono il modo che abbiamo nella programmazione ad  oggetti di 
 modellare nel nostro programma le cose della realtà che vogliamo rappre-
 sentare. Al contrario di come avviene nella  programmazione  procedurale
 dove il nostro programma è un insieme di procedure (dette anche funzioni)
 nella  programmazione  ad oggetti  il nostro  programma è un  insieme di 
 oggetti.
 
 Se dovessimo realizzare  un programma  per rappresentare  gli studenti di
 una classe dovremmo trovare tutte le caratteristiche comuni agli studenti
 (le proprità e le azioni che ogni studente ha e compie).
 Le proprità sono gli attrubuti dell'oggetto (es: nome, cognome, matricola)
 Le azioni sono i metodi dell'oggetto (es: mangia, beve, dorme, studia etc)
 
 Le classi sono la struttura dati che ci permette di definire gli attributi
 ed i metodi comuni agli oggetti. Per  definire una classe si usa la parola
 class. Ecco come definisco la classe Studente:
 
 class Studente {
     // attributi della classe
     String nome;
     String cognome;
     int matricola;
     
     // metodi della classe (mangia e studia)
     public void mangia(){
         System.out.println("Sto mangiando");
     }
     
     public void studia(){
         System.out.println("Sto studiando");
     }
 }
 
 * Da ricordare: 
   1. Di solito è buona norma avere in un file java una sola classe
   2. Se ci sono più classi in un file java solo una classe è public
   3. Deve esistere almeno una classe con il metodo main (obbligatorio)
      Dal metodo main parte l'esecuzione del programma
      
 Una volta definita la classe (attributi e metodi comuni) è possibile a par-
 tire dalla classe instanziare degli oggetti di quella classe con la parola
 new. In questo modo:
 
 Studente antonio;          // questa è la dichiarazione (antonio vale null)
                            // Se provassimo ad accedere ad antonio verrebbe
                            // generata un'eccezione perchè la variabile antonio
                            // non punta a nessuna locazione effettiva in ram
                            
 antonio = new Studente();  // questa è l'allocazione dell'oggetto (solo ora
                            // la variabile antonio punta  effettivamente ad
                            // una locazione di memoria effettiva)
                    
 Studente giordano = new Studente(); // dichiarazione e allocazione possono 
                                     // essere svolti in una sola riga
 
 
 Per accedere agli attributi ed ai metodi di un oggetto si usa il punto (.)
 in questo modo:
 
 antonio.nome = "Antonio";
 giordano.studia();
 
*******************************************************************************/

public class Main
{
	public static void main(String[] args) {
		Studente antonio;
		// System.out.println(antonio.nome); // genera errore non ho allocato
		antonio = new Studente();
		// inizializzo i valori degli attributi
		antonio.nome = "Antonio";
		antonio.cognome = "Caristia";
		antonio.matricola = 12345;
		
		Studente giordano = new Studente(); // dichiarazione e allocazione 
		giordano.nome = "Giordano";
		giordano.cognome = "Ales";
		giordano.matricola = 67890;
		
		antonio.mangia();
		giordano.studia();
	}
}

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