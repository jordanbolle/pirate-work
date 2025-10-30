
package pirateproj;

import javax.swing.JOptionPane;

public class Pirate {
    
         String name, surname,deck, job;
         int grog, limbs;
         int flagons;
        
        public Pirate(String n, String s, String j,String d,int l,int g)
        {
            name = n;
            surname = s;
             job = j;
             deck = d;
             limbs = l;
             grog = g;
  
             
        }
        
       
     public String getName()
     {
 
        return surname + " " + name.charAt(0) + ".";
       }
   
    public String getdeck()
    {
        return deck;
    }
    
      public String getjob()
      {
          return job;
      }
       public int getlimbs()
     {
         return limbs;
         
     }
       public void setdeck(String d)
        {
            deck = d;
        }
       public void setjob(String j)
    {
        job = j;
    }
     
       public int grogToMilli()
       {
            return grog*350;
             
       }
       public String toString()
       {
           
            return "name:" + getName() 
                    + "\n" + "deck:" + deck +
                    "\n" + "job:" + job + "\n" + 
                    "limbs:" + limbs + "\n" + "Flagons: " 
                    + grog + "\n"  ;
           
       }
       
}
