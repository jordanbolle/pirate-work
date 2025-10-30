
package pirateproj;

public class PirateMedCondition extends Pirate{
    private String med;
     public PirateMedCondition (String n, String s, String j,String d,int l,int g, String e)
    {
        super(n,s,j,d,l,g);
        med = e;
    } 
     
     public String toString()
     {
         return "name:" + getName() 
                 + "\n" + "deck:" + deck + 
                 "\n" + "job:" + job + 
                 "\n" + "limbs:" + limbs + 
                 "\n" + "Flagons: " + grog + "\n" +
                 "medical condition: " + med +"\n";
                 
     }
    @Override
        public int grogToMilli()
        {
            int temp = super.grogToMilli();
            
            
        return grog*350+ 500;
            
            
        }
    
    
    
}
