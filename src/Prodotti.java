public class Prodotti {

    private final String ID;
    private final String Categoria;
    private final int Tempo_produzione;
    private final Catena_Di_Produzione Catena;

    public Prodotti(String ID,String Categoria,int Tempo_produzione,Catena_Di_Produzione Catena)
    {
        this.ID=ID;
        this.Categoria=Categoria;
        this.Tempo_produzione=Tempo_produzione;
        this.Catena=Catena;
    }

    public String getID() {
        return ID;
    }

    public String getCategoria() {
        return Categoria;
    }

    public int getTempo_produzione() {
        return Tempo_produzione;
    }

    public Catena_Di_Produzione getCatena() {
        return Catena;
    }
}
class Catena_Di_Produzione {
    private  final String[] catena;

    public Catena_Di_Produzione(String[] catena) {
        this.catena = catena;
    }

    public static Catena_Di_Produzione set_Catena_Produzione(String valori) {
        String[] values = valori.split("->");
        String[] s = new String[values.length];

        for (int i = 0; i < values.length; i++) {
            s[i] = values[i];

        }
        return new Catena_Di_Produzione(s);
    }

    public String[] getCatena_1() {
        return catena;
    }
}

