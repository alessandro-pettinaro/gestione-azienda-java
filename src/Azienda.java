import java.util.ArrayList;


public class Azienda {

    private int  N_lavoratori;
    private int N_macchinari;
    private int N_prodotti;

    private static ArrayList<Lavoratori> lavoratori;
    private static ArrayList<Macchinari> macchinari;
    private static ArrayList<Prodotti> prodotti;


    public Azienda(int N_lavoratori, int N_macchinari, int N_prodotti, ArrayList<Lavoratori> lavoratori, ArrayList<Macchinari> macchinari, ArrayList<Prodotti> prodotti) {
        this.N_lavoratori = N_lavoratori;
        this.N_macchinari = N_macchinari;
        this.N_prodotti = N_prodotti;
        this.lavoratori = lavoratori;
        this.macchinari = macchinari;
        this.prodotti = prodotti;
    }

    public void setNumero_azienda(int n_lavoratori, int n_macchinari, int n_prodotti) {
        N_lavoratori = n_lavoratori;
        N_macchinari = n_macchinari;
        N_prodotti = n_prodotti;
    }

    public void lettura_Lavoratori(String[] valori) {
        lavoratori.add(new Lavoratori(
                valori[0],
                valori[1],
                valori[2],
                Integer.parseInt(valori[3]),
                valori[4]
        ));
    }

    public void lettura_Macchinari(String[] valori) {
        macchinari.add(new Macchinari(
                valori[0],
                valori[1],
                tempo.inserimento_tempo(valori[2]),
                valori[3],
                conflitti.set_conflitti(valori[4])
        ));
    }

    public void lettura_Prodotti(String[] valori) {
        prodotti.add(new Prodotti(
                valori[0],
                valori[1],
                Integer.parseInt(valori[2]),
                Catena_Di_Produzione.set_Catena_Produzione(valori[3])
        ));
    }

    public void lettura_info_ruolo(String valori, int riga_daleggere) {
        if (riga_daleggere == N_lavoratori + 2)
            Info_ruolo_worker.set_Info_w(valori);
        if (riga_daleggere == N_lavoratori + 3)
            Info_ruolo_manager.set_Info_m(valori);
        if (riga_daleggere == N_lavoratori + 4)
            Info_ruolo_executive.set_Info_m(valori);
    }

    public void lettura_Macchinari_utilizzati(String valori, int riga) {
        Macchinari_utilizzati.setInfo_Macchinari_utilizzati(valori, riga);
    }


    public int getN_lavoratori() {
        return N_lavoratori;
    }

    public int getN_macchinari() {
        return N_macchinari;
    }

    public int getN_prodotti() {
        return N_prodotti;
    }

    public static ArrayList<Lavoratori> getLavoratori() {
        return lavoratori;
    }

    public void stampalavoratori() {

        for (int i = 0; i < N_lavoratori; i++) {
            System.out.println(lavoratori.get(i).getID() + " " + lavoratori.get(i).getNome() + " " + lavoratori.get(i).getCognome() + " " + lavoratori.get(i).getEta() + " " + lavoratori.get(i).getRuolo());
            //prodotti.get(i).getCatena().getCatena_1().length per 1) punto 2
        }
    }

    public void stampamacchinari() {

        for (int i = 0; i < N_macchinari; i++) {
            String[] n = macchinari.get(i).getConflitti().getConflitti_1();// per leggere array in una classe fare get a un array
            System.out.println(macchinari.get(i).getID() + " " + macchinari.get(i).getZona() + " " + macchinari.get(i).getTempo().getX() + "," + macchinari.get(i).getTempo().getY() + " " + macchinari.get(i).getTipologia());
            for (int j = 0; j < n.length; j++) {
                System.out.println(n[j]);

            }
        }
    }

    public void stampa_produzione() {
        for (int i = 0; i < N_prodotti; i++) {
            String[] n = prodotti.get(i).getCatena().getCatena_1();// per leggere array in una classe fare get a un array
            System.out.println(prodotti.get(i).getID() + " " + prodotti.get(i).getCategoria() + " " + prodotti.get(i).getTempo_produzione());
            for (int j = 0; j < n.length; j++) {
                System.out.println(n[j]);


            }
        }
    }

    public void Task1() {
        int n = 0;
        String e;
        String micro_1 = "micro";
        String macro_1 = "macro";
        String aggregato_1 = "aggregato";

        int micro = 0;
        int macro = 0;
        int aggregato = 0;
//1 punto
        for (int i = 0; i < N_prodotti; i++) {
            n = n + prodotti.get(i).getCatena().getCatena_1().length;
        }
        System.out.println(N_prodotti + " " + n);
//2 punto
        for (int i = 0; i < N_prodotti; i++) {
            e = prodotti.get(i).getCategoria();
            if (e.compareTo(micro_1) == 0) {
                micro++;
            }
            if (e.compareTo(macro_1) == 0) {
                macro++;
            }
            if (e.compareTo(aggregato_1) == 0) {
                aggregato++;
            }
        }
        System.out.println(micro + " " + macro + " " + aggregato);
//3 punto
        String[] catena_montaggio;
        int tot = 0;
        int max = 0;
        int[] numeri_volte_macchinari = new int[N_macchinari];
        int[] indici = new int[N_macchinari];

        for (int i = 0; i < N_macchinari; i++) {
            tot = 0;
            for (int j = 0; j < N_prodotti; j++) {
                catena_montaggio = prodotti.get(j).getCatena().getCatena_1();
                for (int k = 0; k < catena_montaggio.length; k++) {
                    if (catena_montaggio[k].compareTo(macchinari.get(i).getID()) == 0) {
                        tot++;
                    }
                }

            }
            numeri_volte_macchinari[i] = tot;
        }


        for (int j = 0; j < numeri_volte_macchinari.length; j++) {
            if (numeri_volte_macchinari[j] > max) {
                max = numeri_volte_macchinari[j];
                indici[j] = 1;
                for (int k = 0; k < indici.length - (indici.length - j); k++) {
                    indici[k] = 0;
                }
            } else if (numeri_volte_macchinari[j] == max) {
                indici[j] = 2;
            }


        }


        for (int i = 0; i < N_macchinari; i++) {
            if (indici[i] == 1 || indici[i] == 2) {
                System.out.print(macchinari.get(i).getID() + " ");

            }
        }
        System.out.println();


//4 punto
        int tot_2=0;
for(int i=0;i<N_lavoratori;i++)
{
    if(lavoratori.get(i).getRuolo().compareTo("worker")==0)
    {

        String[] macchinari_usati=Macchinari_utilizzati.getMacchinari();

        if(Info_ruolo_worker.getInfo_worker().compareTo(macchinari_usati[i])!=0)
        {
            tot_2++;
        }
    }
    if(lavoratori.get(i).getRuolo().compareTo("manager")==0)
    {
        String[] macchinari_usati=Macchinari_utilizzati.getMacchinari();

        if(Info_ruolo_manager.getInfo_manager().compareTo(macchinari_usati[i])!=0)
        {
            tot_2++;
        }
    }
    if(lavoratori.get(i).getRuolo().compareTo("executive")==0)
    {
        String[] macchinari_usati=Macchinari_utilizzati.getMacchinari();

        if(Info_ruolo_executive.getInfo_executive().compareTo(macchinari_usati[i])!=0)
        {
            tot_2++;
        }
    }
}
        System.out.println(tot_2);
// 5 punto
        int A = 0;
        int B = 0;
        int C = 0;
        int D = 0;
        int E = 0;
        String a = "A";
        String b = "B";
        String c = "C";
        String d = "D";
        String f = "E";
        for (int i = 0; i < N_macchinari; i++) {
            String zona = macchinari.get(i).getZona();
            if (zona.compareTo(a) == 0) {
                A++;
            }
            if (zona.compareTo(b) == 0) {
                B++;
            }
            if (zona.compareTo(c) == 0) {
                C++;
            }
            if (zona.compareTo(d) == 0) {
                D++;
            }
            if (zona.compareTo(f) == 0) {
                E++;
            }
        }
        System.out.println(A + " " + B + " " + C + " " + D + " " + E);
        //6 punto
        micro = 0;
        macro = 0;
        aggregato = 0;
        int macchinari_1 = 0;
        for (int i = 0; i < N_prodotti; i++) {
            e = prodotti.get(i).getCategoria();
            macchinari_1 = prodotti.get(i).getCatena().getCatena_1().length;
            if (e.compareTo(micro_1) == 0) {
                micro = micro + macchinari_1;
            }
            if (e.compareTo(macro_1) == 0) {
                macro = macro + macchinari_1;
            }
            if (e.compareTo(aggregato_1) == 0) {
                aggregato = aggregato + macchinari_1;
            }
        }
        System.out.println(micro + " " + macro + " " + aggregato);
//7 punto
        int[] lung_catena = new int[N_prodotti];
        int max_ = 0;
        int[] indice = new int[N_prodotti];
        int[] controllo=new int[3];
        for (int j = 0; j < N_prodotti; j++) {
            lung_catena[j] = prodotti.get(j).getCatena().getCatena_1().length;
        }
        for (int j = 0; j < lung_catena.length; j++) {
            if (lung_catena[j] > max_) {
                max_ = lung_catena[j];
                indice[j] = 1;
                for (int k = 0; k < indice.length - (indice.length - j); k++) {
                    indice[k] = 0;
                }

            } else if (lung_catena[j] == max_) {
                indice[j] = 2;

            }

        }

        for (int i = 0; i < indice.length; i++) {
            if (indice[i] == 1 || indice[i] == 2)
            {
                if(prodotti.get(i).getCategoria().compareTo("micro")==0)
                {
                    controllo[0]=1;
                }
                if(prodotti.get(i).getCategoria().compareTo("macro")==0)
                {
                    controllo[1]=1;
                }
                if(prodotti.get(i).getCategoria().compareTo("aggregato")==0)
                {
                    controllo[2]=1;
                }
            }

        }
        for(int i=0;i<controllo.length;i++)
        {
            if(controllo[i]==1)
            {
                if(i==0)
                    System.out.print("micro"+" ");
                if(i==1)
                    System.out.print("macro"+" ");
                if(i==2)
                    System.out.print("aggregato"+" ");
            }
        }
    }

    public boolean primo_punto_task2(int p, int q) {

        if (p > 0 && p <= N_macchinari) {
            for (int i = 0; i < N_macchinari; i++) {
                if (macchinari.get(i).getConflitti().getConflitti_1().length >q) {

                    return false;
                }

            }

                return true;


        } else
            return false;

    }

    public boolean secondo_punto(int p, int r) {
        int tot = 0;

        if (p > 0 && p <= N_macchinari) {
            for (int i = 0; i < N_macchinari; i++) {
                int ore = macchinari.get(i).getTempo().getY() - macchinari.get(i).getTempo().getX();
                if (ore >= r) {
                    tot++;
                }

            }

            if(tot==p)
                return true;
            else return false;

        } else
            return false;
    }

    public boolean terzo_punto() {
        int tot = 0;
        for (int i = 0; i < N_macchinari; i++) {
            String[] conflitti = macchinari.get(i).getConflitti().getConflitti_1();
            for (int j = 0; j < N_macchinari; j++) {
                for (int k = 0; k < conflitti.length; k++) {
                    if (macchinari.get(j).getID().compareTo(conflitti[k]) == 0) {
                        tot++;
                    }
                }
            }
        }
        if (tot <= N_macchinari) {
            return true;
        } else return false;

    }

    public boolean quarto_punto() {
        int[] micro = new int[N_macchinari];
        int[] macro = new int[N_macchinari];
        int[] aggregato = new int[N_macchinari];
        int[] somma = new int[N_macchinari];
        int verifica = 0;
        String micro_1 = "micro";
        String macro_1 = "macro";
        String aggregato_1 = "aggregato";
        int[] controllo=new int[N_macchinari];

        for (int i = 0; i < N_prodotti; i++) {
            String[] catena = prodotti.get(i).getCatena().getCatena_1();

            for (int j = 0; j < N_macchinari; j++) {

                if (prodotti.get(i).getCategoria().compareTo(micro_1) == 0) {
                    controllo[j]++;
                    for (int k = 0; k < catena.length; k++) {
                        if (macchinari.get(j).getID().compareTo(catena[k]) == 0) {
                            micro[j]++;


                        }
                    }

                }
                if (prodotti.get(i).getCategoria().compareTo(macro_1) == 0) {
                    for (int k = 0; k < catena.length; k++) {
                        if (macchinari.get(j).getID().compareTo(catena[k]) == 0) {
                            macro[j]++;

                        }
                    }
                }
                if (prodotti.get(i).getCategoria().compareTo(aggregato_1) == 0) {
                    for (int k = 0; k < catena.length; k++) {
                        if (macchinari.get(j).getID().compareTo(catena[k]) == 0) {
                            aggregato[j]++;

                        }
                    }

                }

            }


        }

        for (int i = 0; i < N_macchinari; i++) {
            if (micro[i] > 1)
                micro[i]=1;
            if (macro[i] > 1)
                macro[i]=1;
            if (aggregato[i] > 1)
                aggregato[i]=1;
        }

        for (int i = 0; i < N_macchinari; i++) {
            somma[i] = micro[i] + macro[i] + aggregato[i];
        }

        for (int i = 0; i < N_macchinari; i++) {
            if (somma[i] <= 2) {
                verifica++;
            }
        }

        if (verifica == N_macchinari) {
            return true;
        } else {
            return false;
        }
    }

    public void Task2(int p, int q, int r) {
        boolean punto_1 = primo_punto_task2(p, q);
        boolean punto_2 = secondo_punto(p, r);
        boolean punto_3 = terzo_punto();
        boolean punto_4 = quarto_punto();
        if (punto_1 && punto_2 && punto_3 && punto_4)
            System.out.println("YES");
        else System.out.println("NO");


    }

    public void Task3(String[] prodotti_finali) {


        boolean prima = true;
        boolean seconda=false;
        boolean terza=true;
        int[] prima_condizione = new int [prodotti_finali.length];
        int[] seconda_condiizone=new int[prodotti_finali.length];
        int[] terza_condizioni=new int[prodotti_finali.length];
        for(int i=0;i<prodotti_finali.length;i++)
        {
          prima_condizione[i]=primo_punto_task3(prodotti_finali[i]);
        }
        for(int i=0;i<prodotti_finali.length;i++)
        {
           if(prima_condizione[i]==0)
               prima=false;
        }
        int tot=0;
        if(secondo_punto_Task3_1(prodotti_finali))
        {
            for(int i=0;i<prodotti_finali.length;i++)
            {
                seconda_condiizone[i]=secondo_punto_Task3_2(prodotti_finali[i]);

            }
            for(int i=0;i<prodotti_finali.length;i++)
            {
                if(seconda_condiizone[i]==1)
                    tot++;
            }
            if(tot==prodotti_finali.length)
                seconda=true;
        }

        for(int i=0;i<prodotti_finali.length;i++)
        {
            terza_condizioni[i]=terzo_punto(prodotti_finali[i]);
        }
        for(int i=0;i<prodotti_finali.length;i++)
        {
            if(terza_condizioni[i]==0)
                terza=false;
        }
        if(prima&&seconda&&terza)
            System.out.println("VALID");
        else System.out.println("NOT VALID");
    }

    public int  primo_punto_task3(String prodotti_1) {
        int x, y = 0;
        int controllo = 0;
        int tot = 0;
        ArrayList<tempo> Tempo = new ArrayList<>();

        for (int j = 0; j < N_prodotti; j++) {
            if (prodotti.get(j).getID().compareTo(prodotti_1) == 0) {
                String[] catena_macchinari = prodotti.get(j).getCatena().getCatena_1();
                for (int k = 0; k < N_macchinari; k++) {
                    for (int l = 0; l < catena_macchinari.length; l++) {
                        if (macchinari.get(k).getID().compareTo(catena_macchinari[l]) == 0) {
                            Tempo.add(new tempo(
                                    macchinari.get(k).getTempo().getX(),
                                    macchinari.get(k).getTempo().getY()
                            ));
                        }
                    }
                }
            }
        }

        int size = Tempo.size();
        if (size <= 1)
            return 1;
        else
            for (int p = 0; p < size; p++) {

                x = Tempo.get(p).getX();
                y = Tempo.get(p).getY();

                for (int j = 0; j < size; j++) {
                    if (j == p) {
                    } else {
                        if ((Tempo.get(j).getX()>=x&&Tempo.get(j).getX()<=y)||((Tempo.get(j).getY()>=x&&Tempo.get(j).getY()<=y)))
                        {
                            return 0;
                        }

                    }
                }
            }
             return 1;
    }

    public int  terzo_punto (String prodotti_1)
    {
        String[] macchinari_catena = new String[N_macchinari];
        String [] zona=new String[N_macchinari];
        for (int i = 0; i < N_prodotti; i++) {
            if(prodotti.get(i).getID().compareTo(prodotti_1)==0)
            {
                macchinari_catena=prodotti.get(i).getCatena().getCatena_1();
            }

        }
        for(int i=0;i<N_macchinari;i++)
        {
            for(int j=0;j<macchinari_catena.length;j++)
            {
                if(macchinari.get(i).getID().compareTo(macchinari_catena[j])==0)
                {
                    zona[i]=macchinari.get(i).getZona();
                }
            }
        }
        for (int i=0;i<zona.length;i++)
        {
            if(zona[i]==null)
            {
                zona[i]="s";
            }

        }
        int tot=0;
        String a=new String();
        for (int q=0;q<zona.length;q++)
        {
          a=zona[q];
          for(int u=0;u<zona.length;u++)
          {
              if(q==u)
              {

              }
              else
              {
                  if(a.compareTo(zona[u])==0&&a!="s"&&zona[u]!="s")
                  {
                      String[] conflitti_macchinari=new String[N_macchinari];
                      for (int i = 0; i <N_macchinari; i++) {
                          for(int j=0;j<macchinari_catena.length;j++)
                          {
                              if(macchinari.get(i).getID().compareTo(macchinari_catena[j])==0)
                              {
                                  conflitti_macchinari=macchinari.get(i).getConflitti().getConflitti_1();
                                  zona[i]=macchinari.get(i).getZona();
                                  for(int k=0;k<conflitti_macchinari.length;k++)
                                  {
                                      for(int l=0;l<macchinari_catena.length;l++)
                                      {
                                          if(conflitti_macchinari[k].compareTo(macchinari_catena[l])==0)
                                          {
                                              tot++;

                                          }

                                      }
                                  }
                              }
                          }
                      }

                  }

              }
          }

        }

        if(tot>2)
        {
            return 0;
        }

        else
        return 1;
    }

    public boolean secondo_punto_Task3_1( String[] prdotti_finali)
    {
        int [] categoria =new int[3];
        for(int i=0;i<N_prodotti;i++)
        {
            for(int j=0;j<prdotti_finali.length;j++)
            {
                if(prdotti_finali[j].compareTo(prodotti.get(i).getID())==0)
                {
                    if(prodotti.get(i).getCategoria().compareTo("micro")==0)
                    {
                        categoria[0]++;
                    }
                    if(prodotti.get(i).getCategoria().compareTo("macro")==0)
                    {
                        categoria[1]++;
                    }
                    if(prodotti.get(i).getCategoria().compareTo("aggregato")==0)
                    {
                        categoria[2]++;
                    }
                }
            }
        }

        for(int i=0;i<categoria.length;i++)
        {
            if(categoria[i]<1)
            {
                return false;
            }
        }
            return true;
    }

public int secondo_punto_Task3_2(String prodotti_finali)
{
    int[] tipologia=new int[2];
 for (int i=0;i<N_prodotti;i++)
 {
     if(prodotti.get(i).getID().compareTo(prodotti_finali)==0)
     {
         String[]catena=prodotti.get(i).getCatena().getCatena_1();
         for(int j=0;j<N_macchinari;j++)
         {
             for (int k=0;k<catena.length;k++)
             {
                 if(macchinari.get(j).getID().compareTo(catena[k])==0)
                 {
                     if(macchinari.get(j).getTipologia().compareTo("utensile")==0)
                     {
                         tipologia[0]++;

                     }
                     if(macchinari.get(j).getTipologia().compareTo("pezzo")==0)
                     {
                         tipologia[1]++;
                     }
                 }
             }
         }

     }
 }


for(int i=0;i<tipologia.length;i++)
{
    if(tipologia[i]<1)
        return 0;

}
return 1;
}

}







