/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package battleship;

import java.awt.Color;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.JButton;

/**
 *
 * @author labbe20
 */
public class MouseHandler implements MouseListener{
    int a_spalten;
    int i_zeilen;
    JButton[][] platzierenKnöpfe;
    public static int schiffeAnzahlSpieler1;
    public static int schiffeAnzahlSpieler2;
    
    //Konstruktor
    public MouseHandler(JButton[][] schiffe, int a, int i){
        platzierenKnöpfe = schiffe;
        a_spalten = a;
        i_zeilen = i;
    }
    
    @Override
    public void mouseClicked(MouseEvent e) {
        
    }

    @Override
    public void mousePressed(MouseEvent e) {
        
        if(e.getButton() == 1){         //Linkslklick Senkrecht
            if(battleship.Aktionen.setzCounterEinerSchiff != 0 || battleship.Aktionen.setzCounterZweierSchiff != 0 || battleship.Aktionen.setzCounterDreierSchiff != 0){
            if(battleship.Aktionen.Auswahl == "green"){
                if(platzierenKnöpfe[a_spalten][i_zeilen].getBackground() == Color.lightGray){
                        platzierenKnöpfe[a_spalten][i_zeilen].setBackground(Color.green);
                        battleship.Aktionen.setzCounterEinerSchiff--;
                        battleship.Oberflächen.anzahl_1.setText(battleship.Aktionen.einerSchiffe + "X");
                        if(battleship.Oberflächen.spielfeldsetzen == "Spieler1"){
                            schiffeAnzahlSpieler1++;
                            System.out.println("Schiffeanzahl1: " + schiffeAnzahlSpieler1);
                        }else if(battleship.Oberflächen.spielfeldsetzen == "Spieler2"){
                            schiffeAnzahlSpieler2++;
                            System.out.println("Schiffeanzahl2: " + schiffeAnzahlSpieler2);
                        }
                      }
            }else if(battleship.Aktionen.Auswahl == "orange"){
                if(i_zeilen <= 5){
                    if(platzierenKnöpfe[a_spalten][i_zeilen].getBackground() == Color.lightGray && platzierenKnöpfe[a_spalten][i_zeilen+1].getBackground() == Color.lightGray){
                        platzierenKnöpfe[a_spalten][i_zeilen].setBackground(Color.orange);
                        platzierenKnöpfe[a_spalten][i_zeilen+1].setBackground(Color.orange); 
                        battleship.Aktionen.setzCounterZweierSchiff--;
                        battleship.Oberflächen.anzahl_2.setText(battleship.Aktionen.zweierSchiffe + "X");
                        if(battleship.Oberflächen.spielfeldsetzen == "Spieler1"){
                            schiffeAnzahlSpieler1= schiffeAnzahlSpieler1 + 2;
                            System.out.println("Schiffeanzahl1: " + schiffeAnzahlSpieler1);
                        }else if(battleship.Oberflächen.spielfeldsetzen == "Spieler2"){
                            schiffeAnzahlSpieler2 = schiffeAnzahlSpieler2 + 2;
                            System.out.println("Schiffeanzahl2: " + schiffeAnzahlSpieler2);
                        }
                        if(a_spalten <=5){
                                if(platzierenKnöpfe[a_spalten+1][i_zeilen].getBackground() == Color.lightGray){
                                    platzierenKnöpfe[a_spalten+1][i_zeilen].setBackground(Color.gray);
                                }
                            }
                      }  
                }
            }else if(battleship.Aktionen.Auswahl == "blue"){
                if(i_zeilen <= 4){
                    if(platzierenKnöpfe[a_spalten][i_zeilen].getBackground() == Color.lightGray && platzierenKnöpfe[a_spalten][i_zeilen+1].getBackground() == Color.lightGray && platzierenKnöpfe[a_spalten][i_zeilen+2].getBackground() == Color.lightGray){
                        platzierenKnöpfe[a_spalten][i_zeilen].setBackground(Color.blue);
                        platzierenKnöpfe[a_spalten][i_zeilen+1].setBackground(Color.blue);
                        platzierenKnöpfe[a_spalten][i_zeilen+2].setBackground(Color.blue);  
                        battleship.Aktionen.setzCounterDreierSchiff--;
                        battleship.Oberflächen.anzahl_3.setText(battleship.Aktionen.dreierSchiffe + "X");
                        if(battleship.Oberflächen.spielfeldsetzen == "Spieler1"){
                            schiffeAnzahlSpieler1= schiffeAnzahlSpieler1 + 3;
                            System.out.println("Schiffeanzahl1: " + schiffeAnzahlSpieler1);
                        }else if(battleship.Oberflächen.spielfeldsetzen == "Spieler2"){
                            schiffeAnzahlSpieler2 = schiffeAnzahlSpieler2 + 3;
                            System.out.println("Schiffeanzahl2: " + schiffeAnzahlSpieler2);
                        }
                        if(a_spalten <=4){
                            if(platzierenKnöpfe[a_spalten+1][i_zeilen].getBackground() == Color.lightGray && platzierenKnöpfe[a_spalten+2][i_zeilen].getBackground() == Color.lightGray){
                                platzierenKnöpfe[a_spalten+1][i_zeilen].setBackground(Color.gray);
                                platzierenKnöpfe[a_spalten+2][i_zeilen].setBackground(Color.gray);
                            }
                        }
                    }  
                }
            }else{
                System.out.println("ERROR mousePressed");
            }
            }
            
        }else if(e.getButton() == 3){       //Rechtsklick Waagerecht
            if(battleship.Aktionen.setzCounterEinerSchiff != 0 || battleship.Aktionen.setzCounterZweierSchiff != 0 || battleship.Aktionen.setzCounterDreierSchiff != 0){
                if(battleship.Aktionen.Auswahl == "green"){
                    if(platzierenKnöpfe[a_spalten][i_zeilen].getBackground() == Color.lightGray){
                            platzierenKnöpfe[a_spalten][i_zeilen].setBackground(Color.green);
                            battleship.Aktionen.setzCounterEinerSchiff--;
                            battleship.Oberflächen.anzahl_1.setText(battleship.Aktionen.einerSchiffe + "X");
                            if(battleship.Oberflächen.spielfeldsetzen == "Spieler1"){
                            schiffeAnzahlSpieler1++;
                            System.out.println("Schiffeanzahl1: " + schiffeAnzahlSpieler1);
                            }else if(battleship.Oberflächen.spielfeldsetzen == "Spieler2"){
                            schiffeAnzahlSpieler2++;
                            System.out.println("Schiffeanzahl2: " + schiffeAnzahlSpieler2);
                            }
                          }
                }else if(battleship.Aktionen.Auswahl == "orange"){
                    if(a_spalten <= 5){
                        if(platzierenKnöpfe[a_spalten][i_zeilen].getBackground() == Color.lightGray && platzierenKnöpfe[a_spalten+1][i_zeilen].getBackground() == Color.lightGray){
                            platzierenKnöpfe[a_spalten][i_zeilen].setBackground(Color.orange);
                            platzierenKnöpfe[a_spalten+1][i_zeilen].setBackground(Color.orange);
                            battleship.Aktionen.setzCounterZweierSchiff--;
                            battleship.Oberflächen.anzahl_2.setText(battleship.Aktionen.zweierSchiffe + "X");
                            if(battleship.Oberflächen.spielfeldsetzen == "Spieler1"){
                            schiffeAnzahlSpieler1= schiffeAnzahlSpieler1 + 2;
                            System.out.println("Schiffeanzahl1: " + schiffeAnzahlSpieler1);
                        }else if(battleship.Oberflächen.spielfeldsetzen == "Spieler2"){
                            schiffeAnzahlSpieler2 = schiffeAnzahlSpieler2 + 2;
                            System.out.println("Schiffeanzahl2: " + schiffeAnzahlSpieler2);
                        }
                            if(i_zeilen <=5){
                                if(platzierenKnöpfe[a_spalten][i_zeilen+1].getBackground() == Color.lightGray){
                                    platzierenKnöpfe[a_spalten][i_zeilen+1].setBackground(Color.gray);
                                }
                            }
                          }  
                    }
                }else if(battleship.Aktionen.Auswahl == "blue"){
                    if(a_spalten <= 4){
                        if(platzierenKnöpfe[a_spalten][i_zeilen].getBackground() == Color.lightGray && platzierenKnöpfe[a_spalten+1][i_zeilen].getBackground() == Color.lightGray && platzierenKnöpfe[a_spalten+2][i_zeilen].getBackground() == Color.lightGray){
                            platzierenKnöpfe[a_spalten][i_zeilen].setBackground(Color.blue);
                            platzierenKnöpfe[a_spalten+1][i_zeilen].setBackground(Color.blue);
                            platzierenKnöpfe[a_spalten+2][i_zeilen].setBackground(Color.blue); 
                            battleship.Aktionen.setzCounterDreierSchiff--;
                            battleship.Oberflächen.anzahl_3.setText(battleship.Aktionen.dreierSchiffe + "X");
                            if(battleship.Oberflächen.spielfeldsetzen == "Spieler1"){
                            schiffeAnzahlSpieler1= schiffeAnzahlSpieler1 + 3;
                            System.out.println("Schiffeanzahl1: " + schiffeAnzahlSpieler1);
                        }else if(battleship.Oberflächen.spielfeldsetzen == "Spieler2"){
                            schiffeAnzahlSpieler2 = schiffeAnzahlSpieler2 + 3;
                            System.out.println("Schiffeanzahl2: " + schiffeAnzahlSpieler2);
                        }
                            if(i_zeilen <=4){
                                if(platzierenKnöpfe[a_spalten][i_zeilen+1].getBackground() == Color.lightGray && platzierenKnöpfe[a_spalten][i_zeilen+2].getBackground() == Color.lightGray){
                                    platzierenKnöpfe[a_spalten][i_zeilen+1].setBackground(Color.gray);
                                    platzierenKnöpfe[a_spalten][i_zeilen+2].setBackground(Color.gray);
                                }
                            }
                          }  
                    }
                }else{
                    System.out.println("ERROR mousePressed");
                }
            }
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        if(battleship.Aktionen.setzCounterEinerSchiff != 0 || battleship.Aktionen.setzCounterZweierSchiff != 0 || battleship.Aktionen.setzCounterDreierSchiff != 0){
            if(battleship.Aktionen.Auswahl == "green"){
                if(platzierenKnöpfe[a_spalten][i_zeilen].getBackground() == Color.gray){
                        platzierenKnöpfe[a_spalten][i_zeilen].setBackground(Color.lightGray);
                      }

            }else if(battleship.Aktionen.Auswahl == "orange"){
                
                if(platzierenKnöpfe[a_spalten][i_zeilen].getBackground() == Color.gray){
                    if(a_spalten <= 5){
                        
                        if(platzierenKnöpfe[a_spalten+1][i_zeilen].getBackground() == Color.gray){
                        platzierenKnöpfe[a_spalten][i_zeilen].setBackground(Color.lightGray);
                        platzierenKnöpfe[a_spalten+1][i_zeilen].setBackground(Color.lightGray);
                        }
                    }
                    if(i_zeilen <=5){
                        
                        if(platzierenKnöpfe[a_spalten][i_zeilen+1].getBackground() == Color.gray){
                            platzierenKnöpfe[a_spalten][i_zeilen].setBackground(Color.lightGray);
                            platzierenKnöpfe[a_spalten][i_zeilen+1].setBackground(Color.lightGray); 
                        } 
                    }
                     
                }
            }else if(battleship.Aktionen.Auswahl == "blue"){
                if(platzierenKnöpfe[a_spalten][i_zeilen].getBackground() == Color.gray){
                    if(a_spalten <= 4){
                        if(platzierenKnöpfe[a_spalten+1][i_zeilen].getBackground() == Color.gray && platzierenKnöpfe[a_spalten+2][i_zeilen].getBackground() == Color.gray){
                            platzierenKnöpfe[a_spalten][i_zeilen].setBackground(Color.lightGray);
                            platzierenKnöpfe[a_spalten+1][i_zeilen].setBackground(Color.lightGray);
                            platzierenKnöpfe[a_spalten+2][i_zeilen].setBackground(Color.lightGray); 
                        }
                    }
                    if(i_zeilen <= 4){
                        if(platzierenKnöpfe[a_spalten][i_zeilen+1].getBackground() == Color.gray && platzierenKnöpfe[a_spalten][i_zeilen+2].getBackground() == Color.gray){
                            platzierenKnöpfe[a_spalten][i_zeilen].setBackground(Color.lightGray);
                            platzierenKnöpfe[a_spalten][i_zeilen+1].setBackground(Color.lightGray);
                            platzierenKnöpfe[a_spalten][i_zeilen+2].setBackground(Color.lightGray);
                        }
                    }
                }
            }else{
                System.out.println("ERROR Mouseentered");
            }
        }
    }

    @Override
    public void mouseExited(MouseEvent e) {
        if(battleship.Aktionen.setzCounterEinerSchiff != 0 || battleship.Aktionen.setzCounterZweierSchiff != 0 || battleship.Aktionen.setzCounterDreierSchiff != 0){
            if(battleship.Aktionen.Auswahl == "green"){
                if(platzierenKnöpfe[a_spalten][i_zeilen].getBackground() == Color.lightGray){
                        platzierenKnöpfe[a_spalten][i_zeilen].setBackground(Color.gray);
                      }

            }else if(battleship.Aktionen.Auswahl == "orange"){
                
                if(platzierenKnöpfe[a_spalten][i_zeilen].getBackground() == Color.lightGray){
                    if(a_spalten <= 5){
                        
                        if(platzierenKnöpfe[a_spalten+1][i_zeilen].getBackground() == Color.lightGray){
                        platzierenKnöpfe[a_spalten][i_zeilen].setBackground(Color.gray);
                        platzierenKnöpfe[a_spalten+1][i_zeilen].setBackground(Color.gray);
                        }
                    }
                    if(i_zeilen <=5){
                        
                        if(platzierenKnöpfe[a_spalten][i_zeilen+1].getBackground() == Color.lightGray){
                            platzierenKnöpfe[a_spalten][i_zeilen].setBackground(Color.gray);
                            platzierenKnöpfe[a_spalten][i_zeilen+1].setBackground(Color.gray); 
                        } 
                    }
                     
                }
            }else if(battleship.Aktionen.Auswahl == "blue"){
                if(platzierenKnöpfe[a_spalten][i_zeilen].getBackground() == Color.lightGray){
                    if(a_spalten <= 4){
                        if(platzierenKnöpfe[a_spalten+1][i_zeilen].getBackground() == Color.lightGray && platzierenKnöpfe[a_spalten+2][i_zeilen].getBackground() == Color.lightGray){
                            platzierenKnöpfe[a_spalten][i_zeilen].setBackground(Color.gray);
                            platzierenKnöpfe[a_spalten+1][i_zeilen].setBackground(Color.gray);
                            platzierenKnöpfe[a_spalten+2][i_zeilen].setBackground(Color.gray); 
                        }
                    }
                    if(i_zeilen <= 4){
                        if(platzierenKnöpfe[a_spalten][i_zeilen+1].getBackground() == Color.lightGray && platzierenKnöpfe[a_spalten][i_zeilen+2].getBackground() == Color.lightGray){
                            platzierenKnöpfe[a_spalten][i_zeilen].setBackground(Color.gray);
                            platzierenKnöpfe[a_spalten][i_zeilen+1].setBackground(Color.gray);
                            platzierenKnöpfe[a_spalten][i_zeilen+2].setBackground(Color.gray);
                        }
                    }
                }
            }else{
                System.out.println("ERROR MouseExited");
            }
        }
    }
        
}
