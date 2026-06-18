/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package battleship;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JButton;
import javax.swing.JFrame;

/**
 *
 * @author labbe20
 */
public class Aktionen {
    public static String Auswahl;
    public static int setzCounterEinerSchiff;
    public static int setzCounterZweierSchiff;
    public static int setzCounterDreierSchiff;
    public static int einerSchiffe = 3;
    public static int zweierSchiffe = 2;
    public static int dreierSchiffe = 2;
    public static int kiAuswahl = 0;
    public static int spielerAuswahl = 0;
    
    //Konstruktor
    public Aktionen(){

    }
    
    
    public void SpielStart(ActionEvent e, JFrame frame){
        frame.setVisible(false);
        Battleship.oberflächen.SpielfeldSchiffeSetzen();
    }
    
    public void einerAuswahl(ActionEvent e){
        if(einerSchiffe != 0 && setzCounterEinerSchiff == 0 && setzCounterZweierSchiff == 0 && setzCounterDreierSchiff == 0){
            Auswahl = "green";
            setzCounterEinerSchiff = 1;
            einerSchiffe--;
        }
    }
    
    public void zweierAuswahl(ActionEvent e){
        if(zweierSchiffe != 0 && setzCounterEinerSchiff == 0 && setzCounterZweierSchiff == 0 && setzCounterDreierSchiff == 0){
            Auswahl = "orange";
            setzCounterZweierSchiff = 1;
            zweierSchiffe--;
        }
    }
    
    public void dreierAuswahl(ActionEvent e){
        if(dreierSchiffe != 0 && setzCounterEinerSchiff == 0 && setzCounterZweierSchiff == 0 && setzCounterDreierSchiff == 0){
            Auswahl = "blue";
            setzCounterDreierSchiff = 1;
            dreierSchiffe--;
        }
    }
    
    public void fertig(JFrame frame){
        if(einerSchiffe == 0 && zweierSchiffe == 0 && dreierSchiffe == 0){
            frame.setVisible(false);
            Battleship.oberflächen.AuswahlMenu();
        }else{
            Battleship.oberflächen.FehlerMeldung();
        }
        
    }
    
    public void fertigSpieler2(JFrame frame){
        if(einerSchiffe == 0 && zweierSchiffe == 0 && dreierSchiffe == 0){
            frame.setVisible(false);
            Battleship.oberflächen.SpielfeldSpieler();
            Battleship.logik.SpielLogik();
        }else{
            Battleship.oberflächen.FehlerMeldung();
        }
    }
    
    public void Ki(JFrame auswahl){
    kiAuswahl = 1;
    auswahl.setVisible(false);
    Battleship.oberflächen.SpielfeldKi();
    Battleship.logik.SpielLogik();
    }
    
    public void Spieler(JFrame auswahl){
    spielerAuswahl = 1;
    auswahl.setVisible(false);
    einerSchiffe = 3;
    zweierSchiffe = 2;
    dreierSchiffe = 2;
    Battleship.oberflächen.SpielfeldSchiffeSetzenSpieler2();
    }
    
    public void SpielzugRechtesFeld(ActionEvent e){
        JButton button = (JButton)e.getSource();
        System.out.println(button.getName());
        if(battleship.Logik.rechtesSpielfeld == 1){
            if(button.getBackground() != Color.red && button.getBackground() != Color.white){
                if(button.getName() == "Schiff"){
                    button.setBackground(Color.red); 
                    battleship.MouseHandler.schiffeAnzahlSpieler1--;
                    Battleship.logik.Spieler2Zug();
                }else if(button.getName() == "Wasser"){
                    button.setBackground(Color.white); 
                    Battleship.logik.Spieler1Zug();
                } 
            }else{}
            
        }
    }
        
    public void SpielzugLinkesFeld(ActionEvent e){
        JButton button = (JButton)e.getSource();
        if(battleship.Logik.linkesSpielfeld == 1){
            if(button.getBackground() != Color.red && button.getBackground() != Color.white){
                if(button.getName() == "Schiff"){
                    button.setBackground(Color.red);

                    if(battleship.Aktionen.kiAuswahl == 1){
                        battleship.Ki.schiffeAnzahlKi--;
                        Battleship.logik.SpielerZug();
                        System.out.println("SpielerZug");
                        System.out.println("Anzahl Schiffe Ki: " + battleship.Ki.schiffeAnzahlKi);

                    }else if(battleship.Aktionen.kiAuswahl == 0){
                        battleship.MouseHandler.schiffeAnzahlSpieler2--;
                        Battleship.logik.Spieler1Zug();
                        System.out.println("Spieler1Zug");
                        System.out.println("Anzahl Schiffe Spieler 2: " + battleship.MouseHandler.schiffeAnzahlSpieler2);
                    }
               
               
                }else if(button.getName() == "Wasser"){
                    button.setBackground(Color.white);

                    if(battleship.Aktionen.kiAuswahl == 1){
                        Battleship.logik.KiZug();
                        System.out.println("KiZug");
                        System.out.println("Anzahl Schiffe Spieler: " + battleship.MouseHandler.schiffeAnzahlSpieler1);

                    }else if(battleship.Aktionen.kiAuswahl == 0){
                        Battleship.logik.Spieler2Zug();
                        System.out.println("Spieler2Zug");
                        System.out.println("Anzahl Schiffe Spieler 1: " + battleship.MouseHandler.schiffeAnzahlSpieler1);
                    }
               
                }  
            }else{}
            
        }
    }
    
    public void NochmalSpielen(JFrame aktiverJFrame){
        Battleship.oberflächen.SpielfeldSchiffeSetzen();
        aktiverJFrame.setVisible(false);
        einerSchiffe = 3;
        zweierSchiffe = 2;
        dreierSchiffe = 2;
        
        battleship.MouseHandler.schiffeAnzahlSpieler1 = 0;
        battleship.MouseHandler.schiffeAnzahlSpieler2 = 0;
        battleship.Ki.schiffeAnzahlKi = 0;
        battleship.Logik.Verlorenausgeführt = false;
    }
    
    public void SpielSchließen(){
        System.exit(0);
    }
}
