/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package esplorazionisubacquee;

import java.io.*;
import java.util.ArrayList;

/**
 *
 * @author cucchiarini.cesare
 */
public class FileManager {
    
    public static ArrayList<Esplorazione> readFile(String path) throws IOException{
        ArrayList<Esplorazione> esplorazioni = new ArrayList<>();
        
        try(BufferedReader r = new BufferedReader(new FileReader(path))){
            String line = r.readLine();
            String[] params;
            
            while((line = r.readLine()) != null){
                params = line.split(";");
                esplorazioni.add(new Esplorazione(params[0], params[1], Integer.parseInt(params[2]), Integer.parseInt(params[3]), Integer.parseInt(params[4])));
            }
        }
        return esplorazioni;
    }
    
    public static void writeFile(int media, int num, ArrayList<Esplorazione> max, ArrayList<Esplorazione> min) throws IOException{
        try(BufferedWriter w = new BufferedWriter(new FileWriter("output_esplorazioni.txt"))){
            w.write("Output:\n");
            w.append("Profondita media raggiunta: "+media);
            w.append("\n\n");
            w.append("Numero di esplorazioni con profondita superiore a 100 metri: "+num);
            w.append("\n\n");
            
            w.append("Le missioni con il punteggio più alto sono:\n");
            for(Esplorazione esp: max){
                w.append("\t"+esp.getNome()+" (punteggio "+esp.getPunteggio()+")\n");
            }
            
            w.append('\n');
            w.append("Le missioni con il punteggio più basso sono:\n");
            for(Esplorazione esp: min){
                w.append("\t"+esp.getNome()+" (punteggio "+esp.getPunteggio()+")\n");
            }
        }
    }
}
