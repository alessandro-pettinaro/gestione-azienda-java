import java.util.ArrayList;

public  class Macchinari  {

    private  String ID;
    private  String Zona;
    private  tempo Tempo;
    private  String Tipologia;

    private conflitti Conflitti;
    
    
 public Macchinari(String ID, String Zona, tempo Tempo, String Tipologia, conflitti Conflitti )
 {
     this.ID=ID;
     this.Zona=Zona;
     this.Tempo=Tempo;
     this.Tipologia=Tipologia;
     this.Conflitti=Conflitti;

 }


    public  String getID() {
        return ID;
    }

    public  String getZona() {
        return Zona;
    }

    public  tempo getTempo() {
        return Tempo;
    }

    public  String getTipologia() {
        return Tipologia;
    }

    public conflitti getConflitti() {
        return Conflitti;
    }
}
class conflitti
{
    private  String[] Conflitti_1;

   public conflitti(String[] Conflitti_1)
   {
       this.Conflitti_1=Conflitti_1;
   }

    public static conflitti set_conflitti(String valori)
    {
        String[] values = valori.split(",");
        String [] s=new String[values.length];
        for (int i = 0; i < values.length ;i++)
        {
            s[i]=values[i];

        }

        
        return new conflitti(s);



    }

    public  String[] getConflitti_1() {
        return Conflitti_1;
    }


}


    
