/******************************************************************************

 I vettori sono una struttura dati fornita da java per memorizzare
 un'insieme di elementi tutti  dello stesso tipo in una certa zona
 contigua di memoria.
 
 Se per esempio voglio  memorizzare i primi dieci interi (0 -> 9) 
 in  memoria  posso creare un array ( o vettore ) di 10 interi in 
 questo modo:
 
 int[] vettore;          // dichiarazione della variabile 
 vettore = new int[10];  // allocazione   di    10 interi
 
 La dichiarazione e l'allocazione possono essere fatti insieme così:
 
 int[] vettore = new int[10];

 * Cose da ricordare
 
 0. Posso accedere ad un elemento dell'array con l'operatore [] e la
    posizione (indice) che l'elemento assumne dentro il vettore.
    
 1. Il primo elemento dell'array ha posizione ZERO e non uno !!!!
    
    vettore[0] // primo   elemento
    vettore[1] // secondo elemento
    ...
    vettore[9] // ultimo  elemento
    
 2. I vettori sono degli oggetti e hanno un attributo length che torna
    il numero di elementi del vettore. Questo può tornare utile quando
    ciclo un vettore con il for o il while (nella condizione di termi-
    nazione del ciclo)
    
*******************************************************************************/

public class Main
{
	public static void main(String[] args) {
		// creo vettore di 10 interi (0-9)
		int[] vettore = new int[10];
		
		// inizializzo il vettore 
		vettore[0] = 1; // il primo elemento ha posizione ZERO!!!
		vettore[1] = 2;
		vettore[2] = 3;
		vettore[3] = 4;
		vettore[4] = 5;
		vettore[5] = 6;
		vettore[6] = 7;
		vettore[7] = 8;
		vettore[8] = 9;
		vettore[9] = 10;
		
		// stampo il vettore con un ciclo for
		// stampo sia la posizione (i)
		// sia il valore in quella posizione i-esima (vettore[i])
		System.out.println("Stampo con il for...");
		for(int i=0; i<vettore.length; i++){
		    System.out.println("Posizione: " + i + ", Valore: " + vettore[i]);
		}
		
		System.out.println("Stampo con il while...");
		// posso ciclare anche con il while se voglio
		int j=0; // variabile di ciclo
		while(j<vettore.length){
		    System.out.println("Posizione: " + j + ", Valore: " + vettore[j]);
		    j++; // non scordare di incrementare la variabile di ciclo!!!
		}
	}
}