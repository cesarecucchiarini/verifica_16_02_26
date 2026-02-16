/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package esplorazionisubacquee;

import java.io.IOException;

/**
 *
 * @author cucchiarini.cesare
 */
public class EsplorazioniSubacquee {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws IOException{
       EsplorazioniManager manager = new EsplorazioniManager(FileManager.readFile("esplorazioni_subaquee.txt"));
       
       FileManager.writeFile(manager.calcolaMedia(), manager.calcolaEsplorazioniProfonde(), manager.calcolaMaxEsplorazioni(), manager.calcolaMinEsplorazioni());
    }
    
}
