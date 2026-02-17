/******************************************************************************

 Il ciclo for ha questa sintassi:
 
 for(inizializzazione; condizione di uscita; incremento){
    istruzioni del for...
 }
 
 Nota come inizializzazione, condizione di uscita e incremento
 sono separati dal punto e virgola (;) e non dalla virgola!!!!
 
 Se per esempio volessimo stampare i primi dieci numeri (0 a 9)
 Avremmo:
 
 inizializzazione  -> int i=0 (i è la variabile di ciclo)
 condizione uscita -> i<10    (finchè i è < 10 il ciclo continua)
 incremento        -> i++     (ad ogni passp i è incrementata di 1)
 
 for(int i=0; i<10; i++){
    System.out.println(i);
 }
 
 
 Le istruzioni  che fanno parte del ciclo for sono comprese tra {}
 Se il ciclo for ha una sola istruzione posso anche omettere le {}

*******************************************************************************/

public class Main
{
	public static void main(String[] args) {
		System.out.println("Prima del ciclo for...");
		
		for(int i=0; i<10; i++)
		    System.out.println(i); // istruzione del ciclo
		    
		System.out.println("Dopo il ciclo for..."); // questa istruzione è fuori
		                                            // dal ciclo for, sarà  ese-
		                                            // guita solo una volta.

	}
}