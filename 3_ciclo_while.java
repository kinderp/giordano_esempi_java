/******************************************************************************

 Il ciclo while ha questa sintassi
 
 inizializzazione variabile di ciclo
 while(condizione di uscita){
     istruzioni del while
     incremento variabile di ciclo
 }
 
 Se per esempio volessimo stampare i primi dieci numeri (0 a 9)
 Avremmo:
 
 inizializzazione variabile di ciclo -> int i=0
 condizione di uscita                -> i<10;
 incremento variabile di ciclo       -> i++

 int i=0;
 while(i<10){
     System.out.println(i);
     i++;
 }
*******************************************************************************/

public class Main
{
	public static void main(String[] args) {
		int i=0;
        while(i<10){
            System.out.println(i);
            i++;
        }
	}
}