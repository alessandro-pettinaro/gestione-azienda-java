# Gestione Azienda

Progetto Java per la modellazione e l'analisi di un'azienda manifatturiera. Il programma legge da file di testo i dati di **lavoratori**, **macchinari** e **prodotti**, e su questi esegue analisi statistiche e controlli di validità sulle catene di produzione.

## Funzionalità

Il programma legge un input strutturato a blocchi ed esegue uno dei tre task richiesti:

- **Task1** — Statistiche generali: numero di prodotti e macchine coinvolte nelle catene, conteggio prodotti per categoria, macchinario più utilizzato, lavoratori che non usano i macchinari assegnati al proprio ruolo, distribuzione delle macchine per zona.
- **Task2 (p, q, r)** — Verifica quattro vincoli sull'azienda (conflitti tra macchinari, ore di lavoro, ecc.) e stampa `YES` o `NO`.
- **Task3 (lista prodotti)** — Verifica se una sequenza di prodotti è producibile rispettando tre condizioni (sovrapposizioni temporali, presenza di tutte le categorie, mix di tipologie, conflitti di zona) e stampa `VALID` o `NOT VALID`.

## Struttura del progetto

| File | Descrizione |
|------|-------------|
| `Main.java` | Punto di ingresso: legge il file riga per riga e smista i dati alle classi |
| `Azienda.java` | Classe centrale: contiene le liste e la logica dei tre task |
| `Lavoratori.java` | Modella un lavoratore (ID, nome, cognome, età, ruolo) |
| `Macchinari.java` | Modella un macchinario (ID, zona, tempo, tipologia, conflitti) |
| `Prodotti.java` | Modella un prodotto (ID, categoria, tempo, catena di produzione) |
| `tempo.java` | Intervallo temporale di lavoro di un macchinario |
| `Macchinari_utilizzati.java` | Macchinari effettivamente usati da ciascun lavoratore |
| `Info_ruolo_worker.java` | Macchinari assegnati ai ruoli worker / manager / executive |

## Formato del file di input

Il file (`es_input_2.txt`) è organizzato a blocchi nel seguente ordine:

```
N_lavoratori N_macchinari N_prodotti      # riga di intestazione
<lavoratori>                              # ID nome cognome eta ruolo
worker  -> m1,m2                          # macchinari per ruolo
manager -> m3,m4
executive -> m5
<macchinari>                              # ID zona x,y tipologia conflitti
<prodotti>                                # ID categoria tempo catena (m1->m2)
<macchinari usati per lavoratore>         # ID -> m1,m2,...
TASK<n> [parametri]                       # task da eseguire
[parametri aggiuntivi del task]
```

### Esempio

```
3 5 2
l1 mario rossi 24 worker
l2 luca bianchi 26 manager
l3 andrea verdi 32 manager
worker -> m1,m2
manager -> m3,m4
executive -> m5
m1 A 10,15 pezzo m2,m3
m2 B 9,10 pezzo m1,m4
m3 C 15,23 utensile m1,m2,m5
m4 D 4,6 pezzo m3,m5
m5 A 10,12 utensile m2,m3
p1 micro 4 m1->m2
p2 macro 2 m4->m5->m1
l1 -> m1,m2
l2 -> m3,m4
l3 -> m1,m3,m5
TASK3 2
p1
p2
```

## Compilazione ed esecuzione

Dalla cartella che contiene i file `.java`:

```bash
javac *.java
java Main
```

Il programma legge il file `es_input_2.txt` dalla directory di esecuzione e stampa il risultato del task a terminale.

## Note

Alcune classi (`Macchinari_utilizzati`, `Info_ruolo_*`) usano campi `static`: lo stato è quindi condiviso a livello di classe anziché di singola istanza. La soluzione funziona per l'elaborazione di un singolo input alla volta.
