/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esplorazionisubacquee;

/**
 *
 * @author cucchiarini.cesare
 */
public class Esplorazione {
    private String nome;
    private String esploratore;
    private int profondita;
    private int tempo;
    private int punteggio;

    public Esplorazione(String nome, String esploratore, int profondita, int tempo, int punteggio) {
        this.nome = nome;
        this.esploratore = esploratore;
        this.profondita = profondita;
        this.tempo = tempo;
        this.punteggio = punteggio;
    }

    public String getNome() {
        return nome;
    }

    public String getEsploratore() {
        return esploratore;
    }

    public int getProfondita() {
        return profondita;
    }

    public int getPunteggio() {
        return punteggio;
    }
    
        
}
