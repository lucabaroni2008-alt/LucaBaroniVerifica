package gioco;
import gioco.personaggi.*;
import gioco.utils.GiocoUtils;
//in questa classe si svolge il programma effettivo
public class GiocoMain {
    //il metodo main svolge il programma
    public static void main(String[] args){

        //Creo una variabile Guerriero e Mago
        Guerriero guerriero = new Guerriero("Frodo", 1, 10);
        Mago mago = new Mago("Merlino", 50, 227);

        //Inserisco gli oggetti in una lista 
        Personaggio[] personaggi={guerriero, mago};

        //uso il ciclo for per svolgere le operazioni su tutti gli offetti della lista
        for (int i=0; i<personaggi.length;i++){
            
            //Modifico gli oggetti mediante la classe statica GiocoUtils
            GiocoUtils.stampaStatus(personaggi[i]);
        }
    }
}
