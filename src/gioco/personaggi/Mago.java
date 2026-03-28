package gioco.personaggi;

//Prima classe concreta
public class Mago extends Personaggio{

    public Mago(String nome, int livello, int puntiVita){
        super(nome, livello, puntiVita); //nel costrutore uso super per ripetere i passaggi fatti nella class Personaggio
    }

    //Sovrascrivo i 2 metodi della classe Personaggio
    @Override
    public void attacca(){
        System.out.println("Il mago attaccaFALLO DIVERSO");
    }
    @Override
    public void difendi(){
        System.out.println("Il mago si difende");
    }
}