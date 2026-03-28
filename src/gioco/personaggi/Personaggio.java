package gioco.personaggi;

public abstract class Personaggio {

    //Classe statica che definisce attributi e metodi statici delle sue sottoclassi
    public String nome;
    public int livello;
    public int puntiVita;
    
    //DEefinisco gli attributi nel costruttore
    public Personaggio(String nome, int livello, int puntiVita){
        this.nome=nome;
        this.livello=livello;
        this.puntiVita=puntiVita;
    }

    //I 2 metodi statici devono essere vuoti e verranno richiamati nelle classi figlie
    public abstract void attacca();

    public abstract void difendi();
}