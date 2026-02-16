/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esplorazionisubacquee;

import java.util.ArrayList;

/**
 *
 * @author cucchiarini.cesare
 */
public class EsplorazioniManager {
    private ArrayList<Esplorazione> esplorazioni;

    public EsplorazioniManager(ArrayList<Esplorazione> esplorazioni) {
        this.esplorazioni = esplorazioni;
    }
    
    public int calcolaMedia(){
        int m =0;
        for(Esplorazione esp : esplorazioni){
            m+=esp.getProfondita();
        }
        return (int)m / esplorazioni.size();
    }
    
    public int calcolaEsplorazioniProfonde(){
        int n =0;
        for(Esplorazione esp : esplorazioni){
            n += esp.getProfondita() >= 100 ? 1 : 0;
        }
        return n;
    }
    
    public ArrayList<Esplorazione> calcolaMaxEsplorazioni(){
        ArrayList<Esplorazione> esplorazioniMax = new ArrayList<>();
        int max = Integer.MIN_VALUE;
        
        for(Esplorazione esp : esplorazioni){
            if(esp.getPunteggio() > max){
                esplorazioniMax.clear();
                esplorazioniMax.add(esp);
                max = esp.getPunteggio();
            }
            else if(esp.getPunteggio() == max){
                esplorazioniMax.add(esp);
            }
        }
        return esplorazioniMax;
    }
    
    public ArrayList<Esplorazione> calcolaMinEsplorazioni(){
        ArrayList<Esplorazione> esplorazioniMin = new ArrayList<>();
        int min = Integer.MAX_VALUE;
        
        for(Esplorazione esp : esplorazioni){
            if(esp.getPunteggio() < min){
                esplorazioniMin.clear();
                esplorazioniMin.add(esp);
                min = esp.getPunteggio();
            }
            else if(esp.getPunteggio() == min){
                esplorazioniMin.add(esp);
            }
        }
        return esplorazioniMin;
    }
}
