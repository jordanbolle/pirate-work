
package pirateproj;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PirateArr {
 Pirate pArr[] = new Pirate[50];
          int size = 0;
         
         public PirateArr(String filename) 
         {
             
         Scanner infile;
     try {
         infile = new Scanner(new File(filename));
     
         String line ="" , name = "", surname= "",deck= "", job ="", med ="";
         int grog =0,limbs=0;
         while(infile.hasNext())
         {
             line = infile.nextLine();
             Scanner access = new Scanner(line).useDelimiter(",");
               while(access.hasNext())
             {       
            
             surname = access.next();
              name = access.next();
             deck = access.next();
             job = access.next();
             grog = access.nextInt();
             limbs = access.nextInt();
          
             if(access.hasNext())
             {
                 med = access.next();
             }
             else
             {
                 med = null;
             }
               
         }
               if(med == null)
               {
                   Pirate pirate = new Pirate(name, surname, job, deck,limbs,grog );
                   pArr[size] = pirate;
                   size++;
               } else
                   {
                         PirateMedCondition pirate = new PirateMedCondition(name, surname, job, deck,limbs,grog, med);
                         pArr[size] = pirate;
                         size++;
                           }
                   
               }
         }
         
         catch (FileNotFoundException ex) {
         Logger.getLogger(PirateArr.class.getName()).log(Level.SEVERE, null, ex);
     }
         }
         public String toString()
         {
             String temp = "";
             for(int i = 0;i < size;i++)
             {
                 
                 temp = temp + pArr[i].toString() + "\n";
             }
             return temp;
         }
             public void sort()
             {
                for(int i = 0;i < size - 1; i++)
               {
                  for(int j = i + 1; j <  size ; j++)
                     {
                        if(pArr[i].getName().compareTo(pArr[j].getName())> 0)
                        {
                             
                        
                      Pirate temp = pArr[i];
                       pArr[i] = pArr[j];
                       pArr[j] = temp;
                        }   
                         
                     }
                }
            
            }
 private int getdays()
 {
     int total = 0;
     for(int i = 0; i < size; i++)
     {
         total = total + pArr[i].grogToMilli();
         
         
     }
     return total;
     
     
 }
  public int gettotaldays(int barrels)
  {
      int time = (barrels*100000) / (getdays());
      return time;
  }
  public String advert()
  {
      String fighter = "";
     String dumbjob = "";
      
      for(int i = 0; i < size;i++)
      {
          
      
      if(pArr[i].getdeck().equalsIgnoreCase("lower deck") && pArr[i].getlimbs() == 4)
      {
          dumbjob = dumbjob + "\n " + pArr[i].getjob();
          pArr[i].setdeck("upper deck");
          pArr[i].setjob("fighter");
          
      }
      
  }
      return "jobs available: " + dumbjob + "\n" + "Apply Jack Sparrow at the docks";
     

}
  
}
             
             
         
         
         


