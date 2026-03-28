package gioco.utils;
import gioco.personaggi.*;

public class GiocoUtils {
    //Qusta classe statica serve a utilizzare metodi e attributi delle sottoclassi di Personaggio
    public static void stampaStatus(Personaggio a){
        //Stampo a schermko tutte le specifiche dei personaggi
        System.out.println("-----------------------------------------------------------------------------------------------------");
        System.out.println("Il personaggio si chiama: "+a.nome+" ha un livello pari a "+a.livello+" e ha "+a.puntiVita+" punti vita.");
        a.attacca();
        a.difendi();
        System.out.println("-----------------------------------------------------------------------------------------------------");
        System.out.println("");
    }
}