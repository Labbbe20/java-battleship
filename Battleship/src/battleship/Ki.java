/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package battleship;

import java.util.Random;

/**
 *
 * @author labbe20
 */
public class Ki {
    Random random;
    private int spalten;
    private int random_spalten;
    private int zeilen;
    private int random_zeilen;
    private int ausrichtung;
    private int spielanfang;
    public static int schiffeAnzahlKi;
    public static String[][] GegnerSchiffe = new String[7][7];
    
    //Konstruktor
    public Ki(){
        random = new Random();
    }
    
    
    public void GegnerSchiffePlatzieren(){
        for(int i=0; i <= 6; i++){ //i ==> Zeile
            for(int a = 0; a <= 6; a++){ // a ==> Spalten
               GegnerSchiffe[a][i] = "grau";
            }
        }
        //einer Schiffe Platzieren
        getRandomEinerSchiffeLocation();
        
        //Zweier Schiffe Platzieren
        getRandomZweierSchiffeLocation();

        //Dreier Schiffe Platzieren
        getRandomDreierSchiffeLocation();
    }
    
    public int getrandomspalten(){
        spalten = random.nextInt(7); //Ausgabe 0 bis 6
        return spalten;
    }
    
    public int getrandomzeile(){
       zeilen = random.nextInt(7);      // Ausgabe 0 bsi 6
       return zeilen;
   }
   
    public int getAusrichtung(){
       ausrichtung = random.nextInt(2); //Ausgabe 0 oder 1
       return ausrichtung;
   }
    
    public int getSpielAnfang(){
       spielanfang = random.nextInt(2); //Ausgabe 0 oder 1
       return spielanfang;
   }
   
    public int getRandomZahl4(){
        int randomzahl = random.nextInt(4); //Ausgabe zahlen 0 bis 3
        return randomzahl;
    }
    
    public int getRandomZahl2(){
        int randomzahl = random.nextInt(2); //Ausgabe zahlen 0 und 1
        return randomzahl;    
    }
    
    public void getRandomEinerSchiffeLocation(){
        for(int i = 0; i <= 2; i++){        //einer Schiffe
            do{
                random_spalten = getrandomspalten();
                random_zeilen =  getrandomzeile();
            }while(GegnerSchiffe[random_spalten][random_zeilen] != "grau");

            if(GegnerSchiffe[random_spalten][random_zeilen] == "grau"){
               GegnerSchiffe[random_spalten][random_zeilen]= "green";
               schiffeAnzahlKi++;
            }
        }
   }
   
    public void getRandomZweierSchiffeLocation(){
        for(int i = 0; i <= 1; i++){        // Zweier Schiffe
            int ausrichten = getAusrichtung();
            if(ausrichten == 1){        // Schiff Waagerecht
                do{
                    do{
                        random_spalten = getrandomspalten();
                        random_zeilen =  getrandomzeile();
                    }while(random_spalten >=5);
              
                }while(GegnerSchiffe[random_spalten][random_zeilen] != "grau" || GegnerSchiffe[random_spalten+1][random_zeilen] != "grau");
               
               if(GegnerSchiffe[random_spalten][random_zeilen] == "grau" && GegnerSchiffe[random_spalten+1][random_zeilen] == "grau"){
                GegnerSchiffe[random_spalten][random_zeilen]= "orange";
                GegnerSchiffe[random_spalten+1][random_zeilen]= "orange";
                schiffeAnzahlKi = schiffeAnzahlKi + 2;

                }else{

               }

            
            }else if(ausrichten == 0){      //Schiff Senkrecht
                do{
                    do{
                        random_spalten = getrandomspalten();
                        random_zeilen =  getrandomzeile();
                    }while(random_zeilen >=5);
                     }while(GegnerSchiffe[random_spalten][random_zeilen] != "grau" || GegnerSchiffe[random_spalten][random_zeilen+1] != "grau");
            
            
               if(GegnerSchiffe[random_spalten][random_zeilen] == "grau" && GegnerSchiffe[random_spalten][random_zeilen+1] == "grau"){
                GegnerSchiffe[random_spalten][random_zeilen]= "orange";
                GegnerSchiffe[random_spalten][random_zeilen+1]= "orange";
                schiffeAnzahlKi = schiffeAnzahlKi + 2;
                }else{

               }

            }    
        }
    }
    
    public void getRandomDreierSchiffeLocation(){
        for(int i = 0; i <= 1; i++){        //dreier Schiffe
            int ausrichten = getAusrichtung();
            //int ausrichten = 0;
            if(ausrichten == 1){        // Schiff Waagerecht

                do{
                    do{
                        random_spalten = getrandomspalten();
                        random_zeilen =  getrandomzeile();
                    }while(random_spalten >=4);


                }while(GegnerSchiffe[random_spalten][random_zeilen] != "grau"
                        || GegnerSchiffe[random_spalten+1][random_zeilen] != "grau" 
                        || GegnerSchiffe[random_spalten+2][random_zeilen] != "grau");
               
               if(GegnerSchiffe[random_spalten][random_zeilen] == "grau" 
                       && GegnerSchiffe[random_spalten+1][random_zeilen] == "grau" 
                       && GegnerSchiffe[random_spalten+2][random_zeilen] == "grau"){
                GegnerSchiffe[random_spalten][random_zeilen]= "blau";
                GegnerSchiffe[random_spalten+1][random_zeilen]= "blau";
                GegnerSchiffe[random_spalten+2][random_zeilen]= "blau";
                schiffeAnzahlKi = schiffeAnzahlKi + 3;
                }else{

               }

            
            }else if(ausrichten == 0){      //Schiff Senkrecht
                do{
                    do{
                        random_spalten = getrandomspalten();
                        random_zeilen =  getrandomzeile();
                    }while(random_zeilen >=4);

                   
                }while(GegnerSchiffe[random_spalten][random_zeilen] != "grau" || GegnerSchiffe[random_spalten][random_zeilen+1] != "grau" || GegnerSchiffe[random_spalten][random_zeilen+2] != "grau");
            
            
               if(GegnerSchiffe[random_spalten][random_zeilen] == "grau" && GegnerSchiffe[random_spalten][random_zeilen+1] == "grau" && GegnerSchiffe[random_spalten][random_zeilen+2]== "grau"){
                GegnerSchiffe[random_spalten][random_zeilen]= "blau";
                GegnerSchiffe[random_spalten][random_zeilen+1]= "blau";
                GegnerSchiffe[random_spalten][random_zeilen+2]= "blau";
                schiffeAnzahlKi = schiffeAnzahlKi + 3;
                }else{

               }

            }
        }
    }
}

