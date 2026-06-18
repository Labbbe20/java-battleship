/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package battleship;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;


/**
 *
 * @author labbe20
 */
public class Oberflächen {
   //Schriften
    Font Verdana_15_b = new Font("Verdana", Font.BOLD | Font.ITALIC, 15);
    Font Verdana_15 = new Font("Verdana", Font.ITALIC, 15);
    Font Verdana_20 = new Font("Verdana", Font.BOLD | Font.ITALIC, 20);
    Font Verdana_35 = new Font("Verdana", Font.BOLD | Font.ITALIC, 35);
    Font Verdana_50 = new Font("Verdana", Font.BOLD | Font.ITALIC, 50);
    Font Verdana_100 = new Font("Verdana", Font.BOLD | Font.ITALIC, 100);
    //Array erstellen
    private char[] buchstaben = new char[7]; 
    private char[] zahlen = new char[7];
    JButton[][] platzierenKnöpfe = new JButton[7][7];
    JButton[][] platzierenKnöpfeSpieler2 = new JButton[7][7];
    JButton[][] linkesSpielfeldKnöpfe = new JButton[7][7];
    JButton[][] rechtesSpielfeldKnöpfe = new JButton[7][7];
    //Variablen
    //Mittige Koordinaten
    private final int x_koordinates = 200;
    private final int y_koordinates = 100;
    private int x = x_koordinates;
    private int y = y_koordinates;
    //linke koordinaten
    private final int x_links_koordinates = 75;
    private final int y_links_koordinates = 120;
    private int x_links = x_links_koordinates;
    private int y_links = y_links_koordinates;
    //rechte Koordinaten
    private final int x_rechts_koordinates = x_links_koordinates +500;
    private final int y_rechts_koordinates = y_links_koordinates;
    private int x_rechts = x_rechts_koordinates;
    private int y_rechts = y_rechts_koordinates;
    Aktionen aktion;
    public static String spielfeldsetzen;
    public static JFrame spielfeldspieler;
    public static JFrame spielfeldKi;
    
    public static JPanel rechtesSpielfeldAnzeige;
    public static JPanel linkesSpielfeldAnzeige;
    
    public static JLabel anzahl_1;
    public static JLabel anzahl_2;
    public static JLabel anzahl_3;
    
    public static JFrame VerlorenMeldung;
    public static JFrame GewonnenMeldung;

    
    //Konstruktor
    public Oberflächen(Aktionen aktionen){
        for(int i = 0; i < 7; i++){
            buchstaben[i]=(char)('A'+i);
        }
        for(int i = 0; i < 7; i++){
            zahlen[i]=(char)('1'+i);
        }
        aktion = aktionen;
        
    }
    
    public void WilkommensSeite(){
    JFrame Wilkommen = new JFrame("Schiffe Versenken");
    Wilkommen.setSize(800, 800);
    Wilkommen.setResizable(false);
    Wilkommen.setLocationRelativeTo(null);
    Wilkommen.setLayout(null);
    Wilkommen.requestFocus();  
    Wilkommen.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
    
    //Bild Laden
    Icon battleship_Startbild = new ImageIcon(getClass().getResource("Battleship_Startbild.png"));
    
    
    //Bild label Hinzufügen
    JLabel bild = new JLabel(battleship_Startbild);
    bild.setBounds(0, 0, 800, 800);
    bild.setVisible(true);
    Wilkommen.add(bild);
    
    //Start Button
    JButton start = new JButton("Start");
    start.setFont(Verdana_20);
    start.setBounds(250, 660, 300, 50);
    start.setBackground(Color.white);
    Wilkommen.add(start);
    start.setVisible(true);
    start.addActionListener(e -> aktion.SpielStart(e, Wilkommen));
    
    Wilkommen.setVisible(true);
    }
    
    public void SpielfeldSchiffeSetzen(){
    spielfeldsetzen = "Spieler1";
        
    JFrame spielfeldSchiffeSetzen = new JFrame("Schiffe Versenken");
    spielfeldSchiffeSetzen.setSize(800, 600);
    spielfeldSchiffeSetzen.setResizable(false);
    spielfeldSchiffeSetzen.setLocationRelativeTo(null);
    spielfeldSchiffeSetzen.setLayout(null);
    spielfeldSchiffeSetzen.requestFocus();  
    spielfeldSchiffeSetzen.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    
    //Überschrifft
    JLabel Überschrift = new JLabel("Schiffe Platzieren", JLabel.CENTER);
    Überschrift.setBounds(x_koordinates -50,y_koordinates -100, 500, 75);
    Überschrift.setFont(Verdana_20);
    spielfeldSchiffeSetzen.add(Überschrift);
    
    //Spalten Namen
    for(int i = 0; i <= 6; i++){
    JLabel spaltennamen = new JLabel(String.valueOf(buchstaben[i]), JLabel.CENTER);
    spaltennamen.setBounds(x, y_koordinates -25, 50, 25);
    spielfeldSchiffeSetzen.add(spaltennamen);
    x = x + 51;
    }
    
    //Zeilen Namen
    for(int i = 0; i <= 6; i++){   
    JLabel zeilennummer = new JLabel(String.valueOf(zahlen[i]), JLabel.CENTER);
    zeilennummer.setBounds(x_koordinates -50, y, 50, 50);
    spielfeldSchiffeSetzen.add(zeilennummer);
    y = y + 51;
    }
    
    //Button erstellen
    x = x_koordinates;
    y = y_koordinates;
    for(int i=0; i <= 6; i++){ //i ==> Zeile
        for(int a = 0; a <= 6; a++){ // a ==> Spalten
           platzierenKnöpfe[a][i] = new JButton(String.valueOf(buchstaben[a])+ String.valueOf(zahlen[i]));
           platzierenKnöpfe[a][i].setBounds(x, y, 50, 50);
           platzierenKnöpfe[a][i].setBackground(Color.GRAY);
           platzierenKnöpfe[a][i].setVisible(true);
           spielfeldSchiffeSetzen.add(platzierenKnöpfe[a][i]);
           //platzierenKnöpfe[a][i].addActionListener(e -> aktion.ButtonAktion(e, platzierenKnöpfe));
           platzierenKnöpfe[a][i].addMouseListener(new MouseHandler(platzierenKnöpfe, a, i));
           x = x + 51;
        }
    x = x_koordinates;
    y = y + 51;
    }
    x = x_koordinates;
    y = y_koordinates;
    
     //Schiffart Menu
    //Überschrift
    JLabel menü = new JLabel("Schiff´s art:", JLabel.CENTER);
    menü.setBounds(x_koordinates + 400, y_koordinates, 115, 50);
    menü.setFont(Verdana_15_b);
    spielfeldSchiffeSetzen.add(menü);
    //1er Schiff Button
    JButton einerButton = new JButton("1er");
    einerButton.setBounds(x_koordinates + 400, y_koordinates + 51, 75, 50);
    einerButton.setBackground(Color.green);
    einerButton.setVisible(true);
    spielfeldSchiffeSetzen.add(einerButton);
    einerButton.addActionListener(e -> aktion.einerAuswahl(e));
    //2er Schiff Button
    JButton zweierButton = new JButton("2er");
    zweierButton.setBounds(x_koordinates + 400, y_koordinates + 102, 75, 50);
    zweierButton.setBackground(Color.orange);
    zweierButton.setVisible(true);
    spielfeldSchiffeSetzen.add(zweierButton);
    zweierButton.addActionListener(e -> aktion.zweierAuswahl(e));
    //3er Schiff Button
    JButton dreierButton = new JButton("3er");
    dreierButton.setBounds(x_koordinates + 400, y_koordinates + 153, 75, 50);
    dreierButton.setBackground(Color.blue);
    dreierButton.setVisible(true);
    spielfeldSchiffeSetzen.add(dreierButton);
    dreierButton.addActionListener(e -> aktion.dreierAuswahl(e));
    
    //Hilfe Button
    JButton hilfeButton = new JButton("Hilfe");
    hilfeButton.setBounds(x_koordinates + 400, y_koordinates + 255, 75, 50);
    hilfeButton.setBackground(Color.white);
    hilfeButton.setVisible(true);
    spielfeldSchiffeSetzen.add(hilfeButton);
    hilfeButton.addActionListener(e -> HilfeMenu());
    
    //Fertig Button
    JButton fertigButton = new JButton("Fertig");
    fertigButton.setBounds(x_koordinates + 400, y_koordinates + 306, 75, 50);
    fertigButton.setBackground(Color.white);
    fertigButton.setVisible(true);
    spielfeldSchiffeSetzen.add(fertigButton);
    fertigButton.addActionListener(e -> aktion.fertig(spielfeldSchiffeSetzen));
    
    
    
      //Angaben der noch bleibenden Schiffe
    //einer Schiffe
    anzahl_1 = new JLabel("3X", JLabel.CENTER);
    anzahl_1.setBounds(x_koordinates + 480, y_koordinates + 51 , 40, 50);
    spielfeldSchiffeSetzen.add(anzahl_1);
    //zweier Schiffe
    anzahl_2 = new JLabel("2X", JLabel.CENTER);
    anzahl_2.setBounds(x_koordinates + 480, y_koordinates + 102, 40, 50);
    spielfeldSchiffeSetzen.add(anzahl_2);
    //dreier Schiffe
    anzahl_3 = new JLabel("", JLabel.CENTER);
    anzahl_3.setText(battleship.Aktionen.dreierSchiffe + "X");
    anzahl_3.setBounds(x_koordinates + 480, y_koordinates + 153, 40, 50);
    spielfeldSchiffeSetzen.add(anzahl_3);
    
    
    //Grafische ausgabe sichtbar machen
    spielfeldSchiffeSetzen.setVisible(true);
    }
    
    public void SpielfeldSchiffeSetzenSpieler2(){
    spielfeldsetzen = "Spieler2";
    JFrame spielfeldSchiffeSetzen = new JFrame("Schiffe Platzieren");
    spielfeldSchiffeSetzen.setSize(800, 600);
    spielfeldSchiffeSetzen.setResizable(false);
    spielfeldSchiffeSetzen.setLocationRelativeTo(null);
    spielfeldSchiffeSetzen.setLayout(null);
    spielfeldSchiffeSetzen.requestFocus();  
    spielfeldSchiffeSetzen.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    
    //Überschrifft
    JLabel Überschrift = new JLabel("Schiffe Platzieren", JLabel.CENTER);
    Überschrift.setBounds(x_koordinates -50,y_koordinates -100, 500, 75);
    Überschrift.setFont(Verdana_20);
    spielfeldSchiffeSetzen.add(Überschrift);
    
    //Spalten Namen
    for(int i = 0; i <= 6; i++){
    JLabel spaltennamen = new JLabel(String.valueOf(buchstaben[i]), JLabel.CENTER);
    spaltennamen.setBounds(x, y_koordinates -25, 50, 25);
    spielfeldSchiffeSetzen.add(spaltennamen);
    x = x + 51;
    }
    
    //Zeilen Namen
    for(int i = 0; i <= 6; i++){   
    JLabel zeilennummer = new JLabel(String.valueOf(zahlen[i]), JLabel.CENTER);
    zeilennummer.setBounds(x_koordinates -50, y, 50, 50);
    spielfeldSchiffeSetzen.add(zeilennummer);
    y = y + 51;
    }
    
    //Button erstellen
    x = x_koordinates;
    y = y_koordinates;
    for(int i=0; i <= 6; i++){ //i ==> Zeile
        for(int a = 0; a <= 6; a++){ // a ==> Spalten
           platzierenKnöpfeSpieler2[a][i] = new JButton(String.valueOf(buchstaben[a])+ String.valueOf(zahlen[i]));
           platzierenKnöpfeSpieler2[a][i].setBounds(x, y, 50, 50);
           platzierenKnöpfeSpieler2[a][i].setBackground(Color.GRAY);
           platzierenKnöpfeSpieler2[a][i].setVisible(true);
           spielfeldSchiffeSetzen.add(platzierenKnöpfeSpieler2[a][i]);
           //platzierenKnöpfe[a][i].addActionListener(e -> aktion.ButtonAktion(e, platzierenKnöpfe));
           platzierenKnöpfeSpieler2[a][i].addMouseListener(new MouseHandler(platzierenKnöpfeSpieler2, a, i));
           x = x + 51;
        }
    x = x_koordinates;
    y = y + 51;
    }
    x = x_koordinates;
    y = y_koordinates;
    
     //Schiffart Menu
    //Überschrift
    JLabel menü = new JLabel("Schiff´s art:", JLabel.CENTER);
    menü.setBounds(x_koordinates + 400, y_koordinates, 115, 50);
    menü.setFont(Verdana_15_b);
    spielfeldSchiffeSetzen.add(menü);
    //1er Schiff Button
    JButton einerButton = new JButton("1er");
    einerButton.setBounds(x_koordinates + 400, y_koordinates + 51, 75, 50);
    einerButton.setBackground(Color.green);
    einerButton.setVisible(true);
    spielfeldSchiffeSetzen.add(einerButton);
    einerButton.addActionListener(e -> aktion.einerAuswahl(e));
    //2er Schiff Button
    JButton zweierButton = new JButton("2er");
    zweierButton.setBounds(x_koordinates + 400, y_koordinates + 102, 75, 50);
    zweierButton.setBackground(Color.orange);
    zweierButton.setVisible(true);
    spielfeldSchiffeSetzen.add(zweierButton);
    zweierButton.addActionListener(e -> aktion.zweierAuswahl(e));
    //3er Schiff Button
    JButton dreierButton = new JButton("3er");
    dreierButton.setBounds(x_koordinates + 400, y_koordinates + 153, 75, 50);
    dreierButton.setBackground(Color.blue);
    dreierButton.setVisible(true);
    spielfeldSchiffeSetzen.add(dreierButton);
    dreierButton.addActionListener(e -> aktion.dreierAuswahl(e));
    
    //Hilfe Button
    JButton hilfeButton = new JButton("Hilfe");
    hilfeButton.setBounds(x_koordinates + 400, y_koordinates + 255, 75, 50);
    hilfeButton.setBackground(Color.white);
    hilfeButton.setVisible(true);
    spielfeldSchiffeSetzen.add(hilfeButton);
    hilfeButton.addActionListener(e -> HilfeMenu());
    
    //Fertig Button
    JButton fertigButton = new JButton("Fertig");
    fertigButton.setBounds(x_koordinates + 400, y_koordinates + 306, 75, 50);
    fertigButton.setBackground(Color.white);
    fertigButton.setVisible(true);
    spielfeldSchiffeSetzen.add(fertigButton);
    fertigButton.addActionListener(e -> aktion.fertigSpieler2(spielfeldSchiffeSetzen));
    
    
    
      //Angaben der noch bleibenden Schiffe
    //einer Schiffe
    anzahl_1 = new JLabel("3X", JLabel.CENTER);
    anzahl_1.setBounds(x_koordinates + 480, y_koordinates + 51 , 40, 50);
    spielfeldSchiffeSetzen.add(anzahl_1);
    //zweier Schiffe
    anzahl_2 = new JLabel("2X", JLabel.CENTER);
    anzahl_2.setBounds(x_koordinates + 480, y_koordinates + 102, 40, 50);
    spielfeldSchiffeSetzen.add(anzahl_2);
    //dreier Schiffe
    anzahl_3 = new JLabel("", JLabel.CENTER);
    anzahl_3.setText(battleship.Aktionen.dreierSchiffe + "X");
    anzahl_3.setBounds(x_koordinates + 480, y_koordinates + 153, 40, 50);
    spielfeldSchiffeSetzen.add(anzahl_3);
    
    
    //Grafische ausgabe sichtbar machen
    spielfeldSchiffeSetzen.setVisible(true);
    }
    
    public void HilfeMenu(){
    //Auswahl Fenster erstellen
    JFrame hilfeMenu = new JFrame("Schiffe Versenken");
    hilfeMenu.setSize(800, 600);
    hilfeMenu.setResizable(false);
    hilfeMenu.setLocationRelativeTo(null);
    hilfeMenu.setLayout(null);
    hilfeMenu.requestFocus();

    
    //Überschift
    JLabel Überschrift = new JLabel("Steuerung", JLabel.CENTER);
    Überschrift.setBounds(0,25, 800, 75);
    Überschrift.setFont(Verdana_35);
    hilfeMenu.add(Überschrift);
    
    //Beschreibung
    //Schiffe Platzieren
    JLabel schiffePlatzieren = new JLabel("",JLabel.LEFT);
    schiffePlatzieren.setText("Schiffe Platzieren:");
    schiffePlatzieren.setBounds(50,75, 700, 75);
    schiffePlatzieren.setFont(Verdana_15_b);
    hilfeMenu.add(schiffePlatzieren);
    
    schiffePlatzieren = new JLabel("",JLabel.LEFT);
    schiffePlatzieren.setText("als erstes Rechts auswählen welches schiff man platzieren möchte.");
    schiffePlatzieren.setBounds(50,95, 700, 75);
    schiffePlatzieren.setFont(Verdana_15);
    hilfeMenu.add(schiffePlatzieren);
    
    schiffePlatzieren = new JLabel("",JLabel.LEFT);
    schiffePlatzieren.setText("Rechtsklick => Schiff wird Waagerecht Platziert.");
    schiffePlatzieren.setBounds(50,125, 700, 75);
    schiffePlatzieren.setFont(Verdana_15);
    hilfeMenu.add(schiffePlatzieren);
    
    schiffePlatzieren = new JLabel("",JLabel.LEFT);
    schiffePlatzieren.setText("Linksklick => Schiff wird Senkrecht Platziert.");
    schiffePlatzieren.setBounds(50,145, 700, 75);
    schiffePlatzieren.setFont(Verdana_15);
    hilfeMenu.add(schiffePlatzieren);
    
    //Spielen
    JLabel spielen = new JLabel("",JLabel.LEFT);
    spielen.setText("Spielen:");
    spielen.setBounds(50,180, 700, 75);
    spielen.setFont(Verdana_15_b);
    hilfeMenu.add(spielen);
    
    spielen = new JLabel("",JLabel.LEFT);
    spielen.setText("Wer Anfängt ist zufällig");
    spielen.setBounds(50,200, 700, 75);
    spielen.setFont(Verdana_15);
    hilfeMenu.add(spielen);
    
    spielen = new JLabel("",JLabel.LEFT);
    spielen.setText("Um zu schießen auf das Feld Klicken was beschossen werden soll.");
    spielen.setBounds(50,220, 700, 75);
    spielen.setFont(Verdana_15);
    hilfeMenu.add(spielen);
    
    spielen = new JLabel("",JLabel.LEFT);
    spielen.setText("Rot => Schiff getroffen.");
    spielen.setBounds(50,250, 700, 75);
    spielen.setFont(Verdana_15);
    hilfeMenu.add(spielen);
    
    spielen = new JLabel("",JLabel.LEFT);
    spielen.setText("Weiß => Schiff nicht getroffen.");
    spielen.setBounds(50,270, 700, 75);
    spielen.setFont(Verdana_15);
    hilfeMenu.add(spielen);
    

    //Grafische Oberfläche sichtbar machen
    hilfeMenu.setVisible(true); 
    }
    
    public void AuswahlMenu(){
    //Auswahl Fenster erstellen
    JFrame auswahlMenu = new JFrame("Schiffe Versenken");
    auswahlMenu.setSize(800, 600);
    auswahlMenu.setResizable(false);
    auswahlMenu.setLocationRelativeTo(null);
    auswahlMenu.setLayout(null);
    auswahlMenu.requestFocus();
    auswahlMenu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    
    //Überschift
    JLabel Überschrift = new JLabel("Spiel Modus Auswählen", JLabel.CENTER);
    Überschrift.setBounds(150,150, 500, 75);
    Überschrift.setFont(Verdana_20);
    auswahlMenu.add(Überschrift);
    
    //Button gegen KI spielen
    JButton kiButton = new JButton("Gegen Ki Spielen");
    kiButton.setBounds(75, 250, 300, 50);
    kiButton.setBackground(Color.white);
    kiButton.setVisible(true);
    auswahlMenu.add(kiButton);
    kiButton.addActionListener(e -> aktion.Ki(auswahlMenu));
    
    //Button gegen Spieler Spielen
    JButton spielerButton = new JButton("Gegen Spieler Spielen");
    spielerButton.setBounds(425, 250, 300, 50);
    spielerButton.setBackground(Color.white);
    spielerButton.setVisible(true);
    auswahlMenu.add(spielerButton);
    spielerButton.addActionListener(e -> aktion.Spieler(auswahlMenu));
    //Grafische Oberfläche sichtbar machen
    auswahlMenu.setVisible(true);
} 
   
    public void SpielfeldKi(){
    spielfeldKi = new JFrame("Schiffe Versenken");
    spielfeldKi.setSize(1000, 600);
    spielfeldKi.setResizable(false);
    spielfeldKi.setLocationRelativeTo(null);
    spielfeldKi.setLayout(null);
    spielfeldKi.requestFocus();
    spielfeldKi.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    
    //Überschrift
    JLabel Überschrift = new JLabel("Schiffe Versenken", JLabel.CENTER);
    Überschrift.setBounds(x_links_koordinates +175,y_links_koordinates-100, 500, 75);
    Überschrift.setFont(Verdana_20);
    spielfeldKi.add(Überschrift);
    
    //Linkes Spielfeld erzeugen
    LinkesSpielfeldKi(spielfeldKi);

    //Rechts Spielfeld erzeigen
    RechtesSpielfeld(spielfeldKi);
    
    //JPanel zum anzeigen wer dran ist erstellen
    //Linnkes Spielfeld
    linkesSpielfeldAnzeige = new JPanel();
    linkesSpielfeldAnzeige.setBounds(x_links_koordinates-5, y_links_koordinates-5, 365, 365);
    linkesSpielfeldAnzeige.setBorder(BorderFactory.createLineBorder(Color.green, 5));
    linkesSpielfeldAnzeige.setOpaque(false);
    spielfeldKi.add(linkesSpielfeldAnzeige);

    //Rechtes Spielfeld
    rechtesSpielfeldAnzeige = new JPanel();
    rechtesSpielfeldAnzeige.setBounds(x_rechts_koordinates -5, y_rechts_koordinates-5, 365, 365);
    rechtesSpielfeldAnzeige.setBorder(BorderFactory.createLineBorder(Color.green, 5));
    rechtesSpielfeldAnzeige.setOpaque(false);
    spielfeldKi.add(rechtesSpielfeldAnzeige);
    
    //Hilfe Button
    JButton hilfeButton = new JButton("Hilfe");
    hilfeButton.setBounds(((x_links_koordinates+356 + x_rechts_koordinates)/2-50), y_links_koordinates+153, 75, 50); //465
    hilfeButton.setBackground(Color.white);
    hilfeButton.setVisible(true);
    spielfeldKi.add(hilfeButton);
    hilfeButton.addActionListener(e -> HilfeMenu());
    
    //Grafische Oberfläche sichtbar machen
    spielfeldKi.setVisible(true);
    }
    
    public void SpielfeldSpieler(){
    spielfeldspieler = new JFrame("Schiffe Versenken");
    spielfeldspieler.setSize(1000, 600);
    spielfeldspieler.setResizable(false);
    spielfeldspieler.setLocationRelativeTo(null);
    spielfeldspieler.setLayout(null);
    spielfeldspieler.requestFocus();
    spielfeldspieler.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    
    //Überschrift
    JLabel Überschrift = new JLabel("Schiffe Versenken", JLabel.CENTER);
    Überschrift.setBounds(x_links_koordinates +175,y_links_koordinates-100, 500, 75);
    Überschrift.setFont(Verdana_20);
    spielfeldspieler.add(Überschrift);
    
    //Linkes Spielfeld erzeugen
    LinkesSpielfeldSpieler(spielfeldspieler); 

    //Rechts Spielfeld erzeigen
    RechtesSpielfeld(spielfeldspieler);
    
    //JPanel zum anzeigen wer dran ist erstellen
    //Linnkes Spielfeld
    linkesSpielfeldAnzeige = new JPanel();
    linkesSpielfeldAnzeige.setBounds(x_links_koordinates-5, y_links_koordinates-5, 365, 365);
    linkesSpielfeldAnzeige.setBorder(BorderFactory.createLineBorder(Color.green, 5));
    linkesSpielfeldAnzeige.setOpaque(false);
    spielfeldspieler.add(linkesSpielfeldAnzeige);

    //Rechtes Spielfeld
    rechtesSpielfeldAnzeige = new JPanel();
    rechtesSpielfeldAnzeige.setBounds(x_rechts_koordinates-5, y_rechts_koordinates-5, 365, 365);
    rechtesSpielfeldAnzeige.setBorder(BorderFactory.createLineBorder(Color.green, 5));
    rechtesSpielfeldAnzeige.setOpaque(false);
    spielfeldspieler.add(rechtesSpielfeldAnzeige);
    
    //Hilfe Button
    JButton hilfeButton = new JButton("Hilfe");
    hilfeButton.setBounds(465, y_links_koordinates+153, 75, 50);
    hilfeButton.setBackground(Color.white);
    hilfeButton.setVisible(true);
    spielfeldspieler.add(hilfeButton);
    hilfeButton.addActionListener(e -> HilfeMenu());
    
    //Grafische Oberfläche sichtbar machen
    spielfeldspieler.setVisible(true);
    }
    
    public void LinkesSpielfeldKi(JFrame linkesSpielfeld){
    //Spalten Namen
    for(int i = 0; i <= 6; i++){
    JLabel spaltenNamenlinks = new JLabel(String.valueOf(buchstaben[i]), JLabel.CENTER);
    spaltenNamenlinks.setBounds(x_links, y_links_koordinates-30, 50, 25);
    linkesSpielfeld.add(spaltenNamenlinks);
    x_links = x_links + 51;
    }
    
    //Zeilen Namen
    for(int i =0; i <= 6; i++){  
    JLabel zeilenNamenlinks = new JLabel(String.valueOf(zahlen[i]), JLabel.CENTER);
    zeilenNamenlinks.setBounds(x_links_koordinates-50, y_links, 50, 50);
    linkesSpielfeld.add(zeilenNamenlinks);
    y_links = y_links + 51;
    }
    
    //Button erstellen
    x_links = x_links_koordinates;
    y_links = y_links_koordinates;
    Battleship.ki.GegnerSchiffePlatzieren();
    for(int i=0; i <= 6; i++){ //i ==> Zeile
        for(int a = 0; a <= 6; a++){ // a ==> Spalten
           linkesSpielfeldKnöpfe[a][i] = new JButton(String.valueOf(buchstaben[a])+ String.valueOf(zahlen[i]));
           linkesSpielfeldKnöpfe[a][i].setBounds(x_links, y_links, 50, 50);
           
           if(Battleship.ki.GegnerSchiffe[a][i] != "grau"){
               if(Battleship.ki.GegnerSchiffe[a][i] == "green"){
                   //linkesSpielfeldKnöpfe[a][i].setBackground(Color.green);
                   linkesSpielfeldKnöpfe[a][i].setBackground(Color.GRAY);
                   linkesSpielfeldKnöpfe[a][i].setName("Schiff");
               }else if(Battleship.ki.GegnerSchiffe[a][i] == "orange"){ 
                   //linkesSpielfeldKnöpfe[a][i].setBackground(Color.orange); 
                   linkesSpielfeldKnöpfe[a][i].setBackground(Color.GRAY);
                   linkesSpielfeldKnöpfe[a][i].setName("Schiff");
               }else if(Battleship.ki.GegnerSchiffe[a][i] == "blau"){ 
                   //linkesSpielfeldKnöpfe[a][i].setBackground(Color.blue);  
                   linkesSpielfeldKnöpfe[a][i].setBackground(Color.GRAY);
                   linkesSpielfeldKnöpfe[a][i].setName("Schiff");
               }
           }else if(Battleship.ki.GegnerSchiffe[a][i] == "grau"){
           linkesSpielfeldKnöpfe[a][i].setBackground(Color.GRAY);
           linkesSpielfeldKnöpfe[a][i].setName("Wasser");
           
           }
           linkesSpielfeldKnöpfe[a][i].setVisible(true);
           linkesSpielfeld.add(linkesSpielfeldKnöpfe[a][i]);
           linkesSpielfeldKnöpfe[a][i].addActionListener(e -> aktion.SpielzugLinkesFeld(e));
           x_links = x_links + 51;
        }
    x_links = x_links_koordinates;
    y_links = y_links + 51;
    }
    
    //Gegner Schriftzug
    JLabel gegnerSchriftzug = new JLabel("Gegner", JLabel.CENTER);
    gegnerSchriftzug.setBounds(x_links_koordinates + 65,y_links_koordinates + 350, 250, 75);
    gegnerSchriftzug.setFont(Verdana_20);
    linkesSpielfeld.add(gegnerSchriftzug);
    }
    
    public void LinkesSpielfeldSpieler(JFrame linkesSpielfeld){
    //Spalten Namen
    for(int i = 0; i <= 6; i++){
    JLabel spaltenNamenlinks = new JLabel(String.valueOf(buchstaben[i]), JLabel.CENTER);
    spaltenNamenlinks.setBounds(x_links, y_links_koordinates-30, 50, 25);
    linkesSpielfeld.add(spaltenNamenlinks);
    x_links = x_links + 51;
    }
    
    //Zeilen Namen
    for(int i =0; i <= 6; i++){  
    JLabel zeilenNamenlinks = new JLabel(String.valueOf(zahlen[i]), JLabel.CENTER);
    zeilenNamenlinks.setBounds(x_links_koordinates-50, y_links, 50, 50);
    linkesSpielfeld.add(zeilenNamenlinks);
    y_links = y_links + 51;
    }
    
    //Button erstellen
    x_links = x_links_koordinates;
    y_links = y_links_koordinates;
    Battleship.ki.GegnerSchiffePlatzieren();
    for(int i=0; i <= 6; i++){ //i ==> Zeile
        for(int a = 0; a <= 6; a++){ // a ==> Spalten
           linkesSpielfeldKnöpfe[a][i] = new JButton(String.valueOf(buchstaben[a])+ String.valueOf(zahlen[i]));
           linkesSpielfeldKnöpfe[a][i].setBounds(x_links, y_links, 50, 50);
           linkesSpielfeldKnöpfe[a][i].setBackground(platzierenKnöpfeSpieler2[a][i].getBackground());
           
           if(linkesSpielfeldKnöpfe[a][i].getBackground() != Color.gray){
               linkesSpielfeldKnöpfe[a][i].setName("Schiff");
           }else{
               linkesSpielfeldKnöpfe[a][i].setName("Wasser");
           }
           linkesSpielfeldKnöpfe[a][i].setVisible(true);
           linkesSpielfeldKnöpfe[a][i].setBackground(Color.gray);
           linkesSpielfeld.add(linkesSpielfeldKnöpfe[a][i]);
           linkesSpielfeldKnöpfe[a][i].addActionListener(e -> aktion.SpielzugLinkesFeld(e));
           x_links = x_links + 51;
        }
    x_links = x_links_koordinates;
    y_links = y_links + 51;
    }
    
    //Gegner Schriftzug
    JLabel gegnerSchriftzug = new JLabel("Spieler2", JLabel.CENTER);
    gegnerSchriftzug.setBounds(x_links_koordinates + 65,y_links_koordinates + 350, 250, 75);
    gegnerSchriftzug.setFont(Verdana_20);
    linkesSpielfeld.add(gegnerSchriftzug);
    }
    
    public void RechtesSpielfeld(JFrame rechtsSpielfeld){
    //Spalten Namen
    for(int i = 0; i <= 6; i++){
    JLabel label = new JLabel(String.valueOf(buchstaben[i]), JLabel.CENTER);
    label.setBounds(x_rechts, y_rechts_koordinates-30, 50, 25);
    rechtsSpielfeld.add(label);
    x_rechts = x_rechts + 51;
    }
    //Zeilen Namen
    for(int i = 0; i <= 6; i++){  
    JLabel label = new JLabel(String.valueOf(zahlen[i]), JLabel.CENTER);
    label.setBounds(x_rechts_koordinates -50, y_rechts, 50, 50);
    rechtsSpielfeld.add(label);
    y_rechts = y_rechts + 51;
    }
    
    //Button erstellen
    x_rechts = x_rechts_koordinates;
    y_rechts = y_rechts_koordinates;
    for(int i=0; i <= 6; i++){ //i ==> Zeile
        for(int a = 0; a <= 6; a++){ // a ==> Spalten
           rechtesSpielfeldKnöpfe[a][i] = new JButton(String.valueOf(buchstaben[a])+ String.valueOf(zahlen[i]));
           rechtesSpielfeldKnöpfe[a][i].setBounds(x_rechts, y_rechts, 50, 50);
           rechtesSpielfeldKnöpfe[a][i].setBackground(platzierenKnöpfe[a][i].getBackground());
           
           if(rechtesSpielfeldKnöpfe[a][i].getBackground() != Color.gray){
               rechtesSpielfeldKnöpfe[a][i].setName("Schiff");
           }else{
               rechtesSpielfeldKnöpfe[a][i].setName("Wasser");
           }
           rechtesSpielfeldKnöpfe[a][i].addActionListener(e -> aktion.SpielzugRechtesFeld(e));
           rechtesSpielfeldKnöpfe[a][i].setBackground(Color.gray);
           rechtesSpielfeldKnöpfe[a][i].setVisible(true);
           rechtsSpielfeld.add(rechtesSpielfeldKnöpfe[a][i]);
           x_rechts = x_rechts + 51;
        }
    x_rechts = x_rechts_koordinates;
    y_rechts = y_rechts + 51;
    }
    
    //Spieler Schriftzug
    JLabel spielerSchriftzug = new JLabel("Spieler", JLabel.CENTER);
    spielerSchriftzug.setBounds(x_rechts_koordinates + 65,y_rechts_koordinates + 350, 250, 75);
    spielerSchriftzug.setFont(Verdana_20);
    rechtsSpielfeld.add(spielerSchriftzug);
    
    }
    
    public void FehlerMeldung(){
        JFrame fehlerMeldung = new JFrame("Schiffe Platzieren");
        fehlerMeldung.setSize(300, 200);
        fehlerMeldung.setResizable(false);
        fehlerMeldung.setLocationRelativeTo(null);
        fehlerMeldung.setLayout(null);
        fehlerMeldung.requestFocus();
        JLabel FehlerSchriftzug = new JLabel("Sie müssen alle Schiffe Platzieren", JLabel.CENTER);
        FehlerSchriftzug.setBounds(0, 50, 300, 25);
        fehlerMeldung.add(FehlerSchriftzug);
        fehlerMeldung.setVisible(true);
    }
    
    public void VerlorenMeldung(){
        VerlorenMeldung = new JFrame("Schiffe Platzieren");
        VerlorenMeldung.setSize(800, 600);
        VerlorenMeldung.setResizable(false);
        VerlorenMeldung.setLocationRelativeTo(null);
        VerlorenMeldung.setLayout(null);
        VerlorenMeldung.requestFocus();  
        VerlorenMeldung.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        VerlorenMeldung.getContentPane().setBackground(Color.black);
        
        //Schriftzug
        JLabel VerlorenSchriftzug = new JLabel("Verloren", JLabel.CENTER);
        VerlorenSchriftzug.setBounds(0, 200, 800, 100);
        VerlorenSchriftzug.setFont(Verdana_100);
        VerlorenSchriftzug.setForeground(Color.red);
        VerlorenMeldung.add(VerlorenSchriftzug);
        VerlorenMeldung.setVisible(true);
        
        //Nochmal spielen Button
        JButton nochmalSpielen = new JButton("Nochmal Spiel");
        nochmalSpielen.setBounds( 99, 350, 300, 50);
        nochmalSpielen.setBackground(Color.lightGray);
        nochmalSpielen.setVisible(true);
        VerlorenMeldung.add(nochmalSpielen);
        nochmalSpielen.addActionListener(e -> aktion.NochmalSpielen(VerlorenMeldung));
        
        //Spiel schließen
        JButton spielSchließen = new JButton("Spiel Schließen");
        spielSchließen.setBounds( 401, 350, 300, 50);
        spielSchließen.setBackground(Color.lightGray);
        spielSchließen.setVisible(true);
        VerlorenMeldung.add(spielSchließen);
        spielSchließen.addActionListener(e -> aktion.SpielSchließen());
    }
    
    public void GewonnenMeldung(String gewinner){
        GewonnenMeldung = new JFrame("Schiffe Platzieren");
        GewonnenMeldung.setSize(800, 600);
        GewonnenMeldung.setResizable(false);
        GewonnenMeldung.setLocationRelativeTo(null);
        GewonnenMeldung.setLayout(null);
        GewonnenMeldung.requestFocus();  
        GewonnenMeldung.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        GewonnenMeldung.getContentPane().setBackground(Color.black);
        
        JLabel GewonnenSchriftzug = new JLabel(gewinner + " hat Gewonnen", JLabel.CENTER);
        GewonnenSchriftzug.setBounds(0, 200, 800, 100);
        GewonnenSchriftzug.setFont(Verdana_50);
        GewonnenSchriftzug.setForeground(Color.green);
        GewonnenMeldung.add(GewonnenSchriftzug);
        GewonnenMeldung.setVisible(true);
        
        //Nochmal spielen Button
        JButton nochmalSpielen = new JButton("Nochmal Spiel");
        nochmalSpielen.setBounds( 99, 350, 300, 50);
        nochmalSpielen.setBackground(Color.lightGray);
        nochmalSpielen.setVisible(true);
        GewonnenMeldung.add(nochmalSpielen);
        nochmalSpielen.addActionListener(e -> aktion.NochmalSpielen(GewonnenMeldung));
        
        //Spiel schließen
        JButton spielSchließen = new JButton("Spiel Schließen");
        spielSchließen.setBounds( 401, 350, 300, 50);
        spielSchließen.setBackground(Color.lightGray);
        spielSchließen.setVisible(true);
        GewonnenMeldung.add(spielSchließen);
        spielSchließen.addActionListener(e -> aktion.SpielSchließen());
    }

}

