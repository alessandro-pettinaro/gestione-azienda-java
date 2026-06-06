public class Macchinari_utilizzati {
    private static String[] macchinari=new String[5];

    public Macchinari_utilizzati(String[] macchinari)
    {
        this.macchinari=macchinari;
    }

    public static  void setInfo_Macchinari_utilizzati(String valori,int riga_lavoratore) {

            macchinari[riga_lavoratore]=valori;

    }

    public static String[] getMacchinari() {
        return macchinari;
    }
}
