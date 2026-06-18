/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package battleship;

import java.awt.Color;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;



/**
 *
 * @author labbe20
 */
public class Logik {
    Ki ki;
    int spielanfang;
    public static int rechtesSpielfeld;
    public static int linkesSpielfeld;
    int random_spalte;
    int random_zeile;
    public static boolean Verlorenausgeführt;
    //Konstruktor
    public Logik(Ki ki_){
        ki = ki_;
    }
    
    
    public void SpielLogik(){
        
        spielanfang = ki.getSpielAnfang();
        if(battleship.Aktionen.kiAuswahl == 1){
                System.out.println("Ki: ");
                if(spielanfang == 0){       //Spieler Fängt an
                        SpielerZug();
                        System.out.println("Spieler Fängt an");
                }else if(spielanfang == 1){     // ki Fängt an
                        KiZug();
                        System.out.println("Ki Fängt an");
                }
        }else if(battleship.Aktionen.spielerAuswahl == 1){
                System.out.println("Spieler: ");
                if(spielanfang == 0){       //Spieler1 Fängt an
                    Spieler1Zug();
                    System.out.println("Spieler 1 Fängt an");
                }else if(spielanfang == 1){     //Spieler2 Fängt an
                    Spieler2Zug();
                    System.out.println("Spieler2 Fängt an");
                }
        }else{
                System.out.println("ERROR");
        } 
    }
    
    public void Spieler1Zug(){
        if(battleship.MouseHandler.schiffeAnzahlSpieler1 != 0 && battleship.MouseHandler.schiffeAnzahlSpieler2 != 0){ 
            rechtesSpielfeld = 0;
            linkesSpielfeld = 1;
            battleship.Oberflächen.linkesSpielfeldAnzeige.setBorder(BorderFactory.createLineBorder(Color.green, 5));
            battleship.Oberflächen.rechtesSpielfeldAnzeige.setBorder(BorderFactory.createLineBorder(Color.red, 5));

            System.out.println("Anzahl Schiffe Spieler 2: " + battleship.MouseHandler.schiffeAnzahlSpieler2);
        }else if(battleship.MouseHandler.schiffeAnzahlSpieler1 == 0 || battleship.MouseHandler.schiffeAnzahlSpieler2 == 0){
            System.out.println("Spieler hat gewonnen");
            battleship.Oberflächen.spielfeldspieler.setVisible(false);
            Battleship.oberflächen.GewonnenMeldung("Spieler 1");
            rechtesSpielfeld = 0;
            linkesSpielfeld = 0;
        }
    }
    
    public void Spieler2Zug(){

        if(battleship.MouseHandler.schiffeAnzahlSpieler1 != 0 && battleship.MouseHandler.schiffeAnzahlSpieler2 != 0){ 
            rechtesSpielfeld = 1;
            linkesSpielfeld = 0;
            battleship.Oberflächen.linkesSpielfeldAnzeige.setBorder(BorderFactory.createLineBorder(Color.red, 5));
            battleship.Oberflächen.rechtesSpielfeldAnzeige.setBorder(BorderFactory.createLineBorder(Color.green, 5));
            
        }else if(battleship.MouseHandler.schiffeAnzahlSpieler1 == 0 || battleship.MouseHandler.schiffeAnzahlSpieler2 == 0){
            System.out.println("Spieler2  hat gewonnen");
            battleship.Oberflächen.spielfeldspieler.setVisible(false);
            Battleship.oberflächen.GewonnenMeldung("Spieler 2");
            rechtesSpielfeld = 0;
            linkesSpielfeld = 0;
        }
    }
    
    public void SpielerZug(){
        if(battleship.MouseHandler.schiffeAnzahlSpieler1 != 0 && battleship.Ki.schiffeAnzahlKi != 0){
            rechtesSpielfeld = 0;
            linkesSpielfeld = 1;
            battleship.Oberflächen.linkesSpielfeldAnzeige.setBorder(BorderFactory.createLineBorder(Color.green, 5));
            battleship.Oberflächen.rechtesSpielfeldAnzeige.setBorder(BorderFactory.createLineBorder(Color.red, 5));
        }
        if(battleship.MouseHandler.schiffeAnzahlSpieler1 == 0 || battleship.Ki.schiffeAnzahlKi == 0){
            System.out.println("Spieler hat gewonnen");
            battleship.Oberflächen.spielfeldKi.setVisible(false);
            Battleship.oberflächen.GewonnenMeldung("Spieler");
            
            System.out.println("Spieler Zug");
            rechtesSpielfeld = 0;
            linkesSpielfeld = 0;
        }
    }
    
    public void KiZug(){
        System.out.println("Anzahl Schiffe Ki: " + battleship.Ki.schiffeAnzahlKi);
        if(battleship.MouseHandler.schiffeAnzahlSpieler1 != 0 && battleship.Ki.schiffeAnzahlKi != 0){
            battleship.Oberflächen.linkesSpielfeldAnzeige.setBorder(BorderFactory.createLineBorder(Color.red, 5));
            battleship.Oberflächen.rechtesSpielfeldAnzeige.setBorder(BorderFactory.createLineBorder(Color.green, 5));
            KiTrefferBestimmen();
        }
        if((battleship.MouseHandler.schiffeAnzahlSpieler1 == 0 || battleship.Ki.schiffeAnzahlKi == 0)&&(Verlorenausgeführt==true)){
            System.out.println("Ki hat gewonnen");
            battleship.Oberflächen.spielfeldKi.setVisible(false);
            System.out.println("Verlorenmeldung wurde ausgeführt");
            Battleship.oberflächen.VerlorenMeldung();
            System.out.println("KiZug");
            rechtesSpielfeld = 0;
            linkesSpielfeld = 0;
            Verlorenausgeführt = true;
        }
    }
    
    public void KiTrefferBestimmen(){
        do{
            random_spalte = Battleship.ki.getrandomspalten();
            random_zeile = Battleship.ki.getrandomzeile();
        }while(Battleship.oberflächen.rechtesSpielfeldKnöpfe[random_spalte][random_zeile].getBackground() == Color.red ||Battleship.oberflächen.rechtesSpielfeldKnöpfe[random_spalte][random_zeile].getBackground() == Color.white);
        if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[random_spalte][random_zeile].getName() == "Schiff"){
            Battleship.oberflächen.rechtesSpielfeldKnöpfe[random_spalte][random_zeile].setBackground(Color.red);
            battleship.MouseHandler.schiffeAnzahlSpieler1--;
            //Battleship.logik.KiZug();
            KiWeiterenTrefferBestimmen(random_spalte, random_zeile);
        }else if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[random_spalte][random_zeile].getName() == "Wasser"){
            Battleship.oberflächen.rechtesSpielfeldKnöpfe[random_spalte][random_zeile].setBackground(Color.white);
            Battleship.logik.SpielerZug(); 
        }
    }
    
    public void KiWeiterenTrefferBestimmen(int a, int i){
        if(battleship.MouseHandler.schiffeAnzahlSpieler1 == 0 || battleship.Ki.schiffeAnzahlKi == 0){
            System.out.println("Ki hat gewonnen");
            battleship.Oberflächen.spielfeldKi.setVisible(false);
            System.out.println("Verlorenmeldung wurde ausgeführt");
            Battleship.oberflächen.VerlorenMeldung();
            System.out.println("KiZug");
            rechtesSpielfeld = 0;
            linkesSpielfeld = 0;
        }else{
            int randomschuss = Battleship.ki.getRandomZahl4();
            System.out.println("Getroffenen Punkt: spalte: "+ a + " Zeile " + i);
            switch(randomschuss){
                case 0:
                    System.out.println("case 0:" + randomschuss);
                    //schuss links neben dem Getroffenen Punkt
                    if(0 <= (a-1)){
                        int a_über = a-1;
                        System.out.println("schuss links neben dem Getroffenen Punkt: spalte: "+ a_über + " Zeile: " +i);

                        if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a_über][i].getBackground() == Color.red ||Battleship.oberflächen.rechtesSpielfeldKnöpfe[a_über][i].getBackground() == Color.white ){
                            KiWeiterenTrefferBestimmen(a, i);
                        }else{
                            if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a_über][i].getName() == "Schiff"){
                            Battleship.oberflächen.rechtesSpielfeldKnöpfe[a_über][i].setBackground(Color.red);
                            battleship.MouseHandler.schiffeAnzahlSpieler1--;
                                KiWeiterenTrefferBestimmen(a_über, i);
                                //Ki2TrefferBestimmen(a_über, i, "a", "-");
                            }else if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a_über][i].getName() == "Wasser"){
                            Battleship.oberflächen.rechtesSpielfeldKnöpfe[a_über][i].setBackground(Color.white);
                            Battleship.logik.SpielerZug(); 
                            }
                        }

                    }else{
                        KiWeiterenTrefferBestimmen(a, i);
                    }
                    break;


                case 1:
                    System.out.println("case 1:" + randomschuss);
                    //schuss Rechts neben dem Getroffenen Punkt
                    if(6 >= a+1){
                        int a_unter = a+1;
                        System.out.println("schuss Rechts neben dem Getroffenen Punkt: spalte: "+ a_unter + " Zeile: " + i);

                        if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a_unter][i].getBackground() == Color.red ||Battleship.oberflächen.rechtesSpielfeldKnöpfe[a_unter][i].getBackground() == Color.white){
                            KiWeiterenTrefferBestimmen(a, i);
                        }else{
                            if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a_unter][i].getName() == "Schiff"){
                            Battleship.oberflächen.rechtesSpielfeldKnöpfe[a_unter][i].setBackground(Color.red);
                            battleship.MouseHandler.schiffeAnzahlSpieler1--;
                                KiWeiterenTrefferBestimmen(a_unter, i);
                                //Ki2TrefferBestimmen(a_unter, i, "a", "+");
                        }else if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a_unter][i].getName() == "Wasser"){
                            Battleship.oberflächen.rechtesSpielfeldKnöpfe[a_unter][i].setBackground(Color.white);
                            Battleship.logik.SpielerZug(); 
                        }
                        }
                    }else{
                        KiWeiterenTrefferBestimmen(a, i);
                    }
                    break;


                case 2:
                    System.out.println("case 2:" + randomschuss);
                    //Schuss über den Getroffenen Punkt
                    if(0 <= i-1){
                        int i_links = i-1;
                        System.out.println("Schuss über den Getroffenen Punkt: spalte: "+ a + " Zeile: " + i_links);

                        if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i_links].getBackground() == Color.red ||Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i_links].getBackground() == Color.white){
                            KiWeiterenTrefferBestimmen(a, i);
                        }else{
                            if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i_links].getName() == "Schiff"){
                            Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i_links].setBackground(Color.red);
                            battleship.MouseHandler.schiffeAnzahlSpieler1--;
                                KiWeiterenTrefferBestimmen(a, i_links);
                                //Ki2TrefferBestimmen(a, i_links, "i", "-");
                            }else if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i_links].getName() == "Wasser"){
                                Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i_links].setBackground(Color.white);
                                Battleship.logik.SpielerZug(); 
                            }
                        }
                    }else{
                        KiWeiterenTrefferBestimmen(a, i);
                    }
                    break;


                case 3:
                    System.out.println("case 3:" + randomschuss);
                    //Schuss unter den Getroffenen Punkt
                    if(6 >= i+1){
                        int i_rechts = i+1;
                        System.out.println("Schuss unter den Getroffenen Punkt: spalte: "+ a + " Zeile: " + i_rechts);

                        if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i_rechts].getBackground() == Color.red ||Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i_rechts].getBackground() == Color.white){
                            KiWeiterenTrefferBestimmen(a, i);
                        }else{
                            if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i_rechts].getName() == "Schiff"){
                            Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i_rechts].setBackground(Color.red);
                            battleship.MouseHandler.schiffeAnzahlSpieler1--;
                                KiWeiterenTrefferBestimmen(a, i_rechts);
                                //Ki2TrefferBestimmen(a, i_rechts, "i", "+");
                        }else if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i_rechts].getName() == "Wasser"){
                            Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i_rechts].setBackground(Color.white);
                            Battleship.logik.SpielerZug(); 
                        }
                        }
                    }else{
                        KiWeiterenTrefferBestimmen(a, i);
                    }
                    break;    


            }  
            
            
        }
    }
    
    public void Ki2TrefferBestimmen(int a, int i, String richtung, String art){
        //a => a spalte
        //i => i zeilen
        //richtung => spalten richtung oder Zeilen Richtung
        //art => treffer beim Plus rechnen oder beim minus
        int randomschuss = Battleship.ki.getRandomZahl2();
        if(richtung =="a"){
            if(art == "+"){
                // a+1
                // a-2
                switch(randomschuss){
                    case 1: // a+1
                            if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a+1][i].getBackground() != Color.white && Battleship.oberflächen.rechtesSpielfeldKnöpfe[a+1][i].getBackground() != Color.red ){
                                Ki2TrefferBestimmen(a, i, "a", "+");
                            }else{
                                if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a+1][i].getName() == "Schiff"){
                                Battleship.oberflächen.rechtesSpielfeldKnöpfe[a+1][i].setBackground(Color.red);
                                battleship.MouseHandler.schiffeAnzahlSpieler1--;
                                    Ki2TrefferBestimmen(a+1, i, "a", "+");
                                }else if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a+1][i].getName() == "Wasser"){
                                Battleship.oberflächen.rechtesSpielfeldKnöpfe[a+1][i].setBackground(Color.white);
                                Battleship.logik.SpielerZug(); 
                                }
                            }
                        break;
                        
                    case 2: //a-2
                            if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a-2][i].getBackground() != Color.white && Battleship.oberflächen.rechtesSpielfeldKnöpfe[a-2][i].getBackground() != Color.red ){
                                Ki2TrefferBestimmen(a, i, "a", "+");
                            }else{
                                if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a-2][i].getName() == "Schiff"){
                                Battleship.oberflächen.rechtesSpielfeldKnöpfe[a-2][i].setBackground(Color.red);
                                battleship.MouseHandler.schiffeAnzahlSpieler1--;
                                    Ki2TrefferBestimmen(a-2, i, "a", "+");
                                }else if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a-2][i].getName() == "Wasser"){
                                Battleship.oberflächen.rechtesSpielfeldKnöpfe[a-2][i].setBackground(Color.white);
                                Battleship.logik.SpielerZug(); 
                                }
                            }
                        break;
                }
                
              
                
            }else if(art =="-"){
                //a+2
                //a-1
                switch(randomschuss){
                    case 1: // a+2
                            if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a+2][i].getBackground() != Color.white && Battleship.oberflächen.rechtesSpielfeldKnöpfe[a+2][i].getBackground() != Color.red ){
                                Ki2TrefferBestimmen(a, i, "a", "-");
                            }else{
                                if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a+2][i].getName() == "Schiff"){
                                Battleship.oberflächen.rechtesSpielfeldKnöpfe[a+2][i].setBackground(Color.red);
                                battleship.MouseHandler.schiffeAnzahlSpieler1--;
                                    Ki2TrefferBestimmen(a+2, i, "a", "+");
                                }else if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a+2][i].getName() == "Wasser"){
                                Battleship.oberflächen.rechtesSpielfeldKnöpfe[a+2][i].setBackground(Color.white);
                                Battleship.logik.SpielerZug(); 
                                }
                            }
                        break;
                        
                    case 2: //a-1
                            if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a-1][i].getBackground() != Color.white && Battleship.oberflächen.rechtesSpielfeldKnöpfe[a-1][i].getBackground() != Color.red ){
                                Ki2TrefferBestimmen(a, i, "a", "-");
                            }else{
                                if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a-1][i].getName() == "Schiff"){
                                Battleship.oberflächen.rechtesSpielfeldKnöpfe[a-1][i].setBackground(Color.red);
                                battleship.MouseHandler.schiffeAnzahlSpieler1--;
                                    Ki2TrefferBestimmen(a-1, i, "a", "-");
                                }else if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a-1][i].getName() == "Wasser"){
                                Battleship.oberflächen.rechtesSpielfeldKnöpfe[a-1][i].setBackground(Color.white);
                                Battleship.logik.SpielerZug(); 
                                }
                            }
                        break;
                }
            }
        }
        if(richtung=="i"){
            if(art == "+"){
                //i+1
                //i-2
                switch(randomschuss){
                    case 1: // i+1
                            if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i+1].getBackground() != Color.white && Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i+1].getBackground() != Color.red ){
                                Ki2TrefferBestimmen(a, i, "i", "+");
                            }else{
                                if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i+1].getName() == "Schiff"){
                                Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i+1].setBackground(Color.red);
                                battleship.MouseHandler.schiffeAnzahlSpieler1--;
                                    Ki2TrefferBestimmen(a, i+1, "i", "+");
                                }else if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i+1].getName() == "Wasser"){
                                Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i+1].setBackground(Color.white);
                                Battleship.logik.SpielerZug(); 
                                }
                            }
                        break;
                        
                    case 2: //i-2
                            if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i-2].getBackground() != Color.white && Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i-2].getBackground() != Color.red ){
                                Ki2TrefferBestimmen(a, i, "i", "+");
                            }else{
                                if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i-2].getName() == "Schiff"){
                                Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i-2].setBackground(Color.red);
                                battleship.MouseHandler.schiffeAnzahlSpieler1--;
                                    Ki2TrefferBestimmen(a, i-2, "i", "+");
                                }else if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i-2].getName() == "Wasser"){
                                Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i-2].setBackground(Color.white);
                                Battleship.logik.SpielerZug(); 
                                }
                            }
                        break;
                }
            }else if(art == "-"){
                //i+2
                //i-1
                switch(randomschuss){
                    case 1: // i+2
                            if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i+2].getBackground() != Color.white && Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i+2].getBackground() != Color.red ){
                                Ki2TrefferBestimmen(a, i, "i", "-");
                            }else{
                                if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i+2].getName() == "Schiff"){
                                Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i+2].setBackground(Color.red);
                                battleship.MouseHandler.schiffeAnzahlSpieler1--;
                                    Ki2TrefferBestimmen(a, i+2, "i", "-");
                                }else if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i+2].getName() == "Wasser"){
                                Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i+2].setBackground(Color.white);
                                Battleship.logik.SpielerZug(); 
                                }
                            }
                        break;
                        
                    case 2: //i-1
                            if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i-1].getBackground() != Color.white && Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i-1].getBackground() != Color.red ){
                                Ki2TrefferBestimmen(a, i, "i", "-");
                            }else{
                                if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i-1].getName() == "Schiff"){
                                Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i-1].setBackground(Color.red);
                                battleship.MouseHandler.schiffeAnzahlSpieler1--;
                                    Ki2TrefferBestimmen(a, i-1, "i", "-");
                                }else if(Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i-1].getName() == "Wasser"){
                                Battleship.oberflächen.rechtesSpielfeldKnöpfe[a][i-1].setBackground(Color.white);
                                Battleship.logik.SpielerZug(); 
                                }
                            }
                        break;
                }
            }
        }
        
        
    }
    
}
