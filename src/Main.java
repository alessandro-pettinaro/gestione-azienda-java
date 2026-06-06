import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.IllegalFormatCodePointException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args)
    {
        Azienda azienda=new Azienda(0,0,0,new ArrayList<>(),new ArrayList<>(),new ArrayList<>());
        int i=0;
        int g=0;
        int p=0;
        int q=0;
        int r=0;
        int dimensione_prodotti=0;
        int controllo=0;
        int tot=0;
        boolean task3=false;
        String[] sequenza_prodotti=new String[100000];
        try {
            FileInputStream fin = new FileInputStream("es_input_2.txt");
            Scanner scan = new Scanner(fin);
            int righa = 1;
            int righa_ruolo = 3;
            int righa_1 = 1;
            while (scan.hasNextLine()) {
                String[] valori = scan.nextLine().split(" ");
                if (righa == 1) {
                    azienda.setNumero_azienda(Integer.parseInt(valori[0]), Integer.parseInt(valori[1]), Integer.parseInt(valori[2]));
                }
                if (righa > 1 && righa <= azienda.getN_lavoratori() + righa_1) {

                    azienda.lettura_Lavoratori(valori);
                }
                if (righa > azienda.getN_lavoratori() + righa_1 && righa <= azienda.getN_lavoratori() + righa_1 + righa_ruolo) {
                    azienda.lettura_info_ruolo(valori[2], righa);
                }
                if (righa > azienda.getN_lavoratori() + righa_1 + righa_ruolo && righa <= righa_1 + azienda.getN_lavoratori() + righa_ruolo + azienda.getN_macchinari()) {
                    azienda.lettura_Macchinari(valori);
                }
                if (righa > righa_1 + azienda.getN_lavoratori() + righa_ruolo + azienda.getN_macchinari() && righa <= righa_1 + azienda.getN_lavoratori() + righa_ruolo + azienda.getN_macchinari() + azienda.getN_prodotti()) {
                    azienda.lettura_Prodotti(valori);
                }
                if (righa > righa_1 + azienda.getN_lavoratori() + righa_ruolo + azienda.getN_macchinari() + azienda.getN_prodotti() && righa <= righa_1 + azienda.getN_lavoratori() + righa_ruolo + azienda.getN_macchinari() + azienda.getN_prodotti() + azienda.getN_lavoratori()) {

                    azienda.lettura_Macchinari_utilizzati(valori[2], g);
                    g++;
                }
                if (valori[0].compareTo("TASK1") == 0) {
                    azienda.Task1();
                }
                if (valori[0].compareTo("TASK2") == 0) {
                    p = Integer.valueOf(valori[1]);
                    q = Integer.valueOf(valori[2]);
                    r = Integer.valueOf(valori[3]);
                    azienda.Task2(p, q, r);
                }
                if(valori[0].compareTo("TASK3")==0) {

                    dimensione_prodotti = Integer.parseInt(valori[1]);
                    tot++;
                    task3=true;
                }
                else if(tot>=1)
                {
                    sequenza_prodotti[controllo]=valori[0];
                    controllo++;
                }
                righa++;
            }
        }catch (FileNotFoundException e) {
            System.out.println("File non valido per la lettura");

        }
        if(task3)
        {
            String[] seq_def=new String[dimensione_prodotti];
            for (int l=0;l<seq_def.length;l++)
            {
                seq_def[l]=sequenza_prodotti[l];
            }
            azienda.Task3(seq_def);
        }

    }
}
