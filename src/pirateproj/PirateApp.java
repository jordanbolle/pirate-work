
package pirateproj;

import javax.swing.JOptionPane;

public class PirateApp {
    

    public static void main(String[] args) {
        
        PirateArr PirateArray = new PirateArr("Pirate.txt");
        
        System.out.println(PirateArray.toString());
         
        PirateArray.sort();
        
        System.out.println("\n\n\n\n\n");
        
        System.out.println(PirateArray.toString());
        
        
        System.out.println(PirateArray.gettotaldays(Integer.parseInt(JOptionPane.showInputDialog("how many barrles"))));
        
        System.out.println(PirateArray.advert());
    }
}



