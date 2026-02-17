/******************************************************************************

 I vettori di oggetti sono come dei vettori  normali ma invece di contenere dei
 dati primitivi (come int, float, double, boolean etc) contengono degli oggetti
 magari la cui classe è stata creata da noi.
 Per esempio  potremmo creare un  vettore di  tre studenti usando la classe che 
 abbiamo creato nell'esercizio precedente e di inizializzare i tre studenti con 
 un ciclo for.

*******************************************************************************/
import java.io.*; // per InputStreamReader e BufferedReader

public class Main
{
	public static void main(String[] args) {
        Studente[] vettore = new Studente[3];
        
        // leggo da tastiera i dati (Mi servono due classi:
        // 1. InputStreamReader e 2. BufferedReader) mi devo
        // solo ricordare di importare java.io
        InputStreamReader in = new InputStreamReader(System.in);
        BufferedReader buf = new BufferedReader(in);
        
        for(int i=0; i<vettore.length; i++){
            // la funzione readLine() e parseInt() possono generare
            // un'eccezione e  quindi devo racchiudere il codice in 
            // un blocco try / catch
            try {
                System.out.println("Inserisci il nome: ");
                String nome = buf.readLine();
                
                System.out.println("Inserisci il cognome: ");
                String cognome = buf.readLine();
    
                System.out.println("Inserisci matricola: ");
                int matricola = Integer.parseInt(buf.readLine()); // parseInt è obbligatoria
                                                                  // devo trasformare il testo 
                                                                  // in intero
                
                // creo l'oggetto studente temporaneo e valorizzo gli attributi
                // con i valori presi da tastiera
                Studente tmp = new Studente();
                tmp.nome = nome;
                tmp.cognome = cognome;
                tmp.matricola = matricola;
                
                // inserisco lo studente nel vettore
                vettore[i] = tmp;
                
                
                } catch (IOException e){
                    e.printStackTrace();
                }
        }
        
        // Stampo tutto il vettore con un while (per non fare sempre for)
        int j=0; //variabile di ciclo
        while(j<vettore.length){
            System.out.println(j + ") " + vettore[j].nome + " " + vettore[j].cognome + " " + vettore[j].matricola);
            j++; // incremento variabile di ciclo
        }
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
