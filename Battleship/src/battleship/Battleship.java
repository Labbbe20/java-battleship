/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package battleship;

import javax.swing.UIManager;

/**
 *
 * @author labbe20
 */
public class Battleship {
    /**
     * @param args the command line arguments
     */
    public static Aktionen aktionen;
    public static Oberflächen oberflächen;
    public static Ki ki;
    public static Logik logik;
    public static MouseHandler mousehandler;
    
    public static void main(String[] args) {
        
        try{
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        }catch(Exception e){
           e.printStackTrace(); 
        }
        
        
        aktionen = new Aktionen();
        oberflächen = new Oberflächen(aktionen);
        ki = new Ki();
        logik = new Logik(ki);
        mousehandler = new MouseHandler(null, 0, 0);
        
        //oberflächen.SpielfeldSchiffeSetzen();
        oberflächen.WilkommensSeite();
    }
    
}
