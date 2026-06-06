public class Lavoratori
{
    private  String ID;
    private  String Nome;
    private  String Cognome;
    private  int Eta;
    private String Ruolo;


    public Lavoratori(String ID,String Nome, String Cognome,int Eta,String Ruolo)
    {
        this.ID=ID;
        this.Nome=Nome;
        this.Cognome=Cognome;
        this.Eta=Eta;
        this.Ruolo=Ruolo;

    }

    public String getID() {
        return ID;
    }

    public String getNome() {
        return Nome;
    }

    public String getCognome() {
        return Cognome;
    }

    public int getEta() {
        return Eta;
    }

    public String getRuolo() {

        return Ruolo;
    }


}
