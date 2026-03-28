package gioco.personaggi;

public class Guerriero extends Personaggio{
    public Guerriero(String nome, int livello, int puntiVita){
        super(nome, livello, puntiVita);    //nel costrutore uso super per ripetere i passaggi fatti nella class Personaggio
    }
    
    //Sovrascrivo i 2 metodi della classe Personaggio
    @Override
    public void attacca(){
        System.out.println("Il guerriero attacca");
    }
    @Override
    public void difendi(){
        System.out.println("Il guerriero si difende");
    }
}
