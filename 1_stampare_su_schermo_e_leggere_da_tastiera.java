
/******************************************************************************

Esistono due oggetti in java per le operazioni di I/O (Input/Output)

1) System.out : Oggetto che rappresenta lo  schermo
2) System.in  : Oggetto che rappresenta la tastiera

======================================================
 * Come si stampa su schermo:
 
   System.out.println("Testo che compare sullo schermo");
======================================================

======================================================
 * Come si legge da tastiera:
 
   Devo usare due classi che si  trovano nel package java.io 
   (quindi mi devo ricordare di importare il package java.io)
   Le classi sono:
   
   1. InputStreamReader -> vuole in ingresso oggetto System.in
   2. BufferedReader    -> vuole in ingresso InputStreamReader
   
   E si usano in questo modo:
   
   InputStreamReader in   = new InputStreamReader(System.in);
   BufferedReader    buf  = new BufferedReader(in);
   String            riga = buf.readLine();
   
   la funzione readLine() legge un'intera riga dalla tastiera
   fino a quando non si digita invio.
   
   La funzione readLine può generare un'eccezione IOException
   che deve essere catchata con il blocco try / catch
   
   Se vuoi  leggere un intero devi trasformare la stringa che
   ritorna la readLine() in intero in questo modo:
   
   Integer.parseInt(buf.readLine())
======================================================   
   
*******************************************************************************/

import java.io.*; // import il package per le classi:
                 //  InputStreamReader e BufferedReader

public class Main
{
	public static void main(String[] args) {
	    // leggo da tastiera una stringa e digito ok
	    // leggo da tastiera un  intero  e digito ok
	    // leggo da tastiera un  float   e digito ok
	    
	    try {
    		InputStreamReader in  = new InputStreamReader(System.in);
            BufferedReader    buf = new BufferedReader(in);
            // leggo e poi stampo una stringa
            String riga = buf.readLine();
            System.out.println("Hai digitato una stringa: " + riga);
            // leggo e poi stampo un intero
            int intero  = Integer.parseInt(buf.readLine());
            System.out.println("Hai digitato un intero: " + intero);
            // leggo e poi stampo un float
            float reale = Float.parseFloat(buf.readLine());
            System.out.println("Hai digitato un flaot: " + reale);
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}
}