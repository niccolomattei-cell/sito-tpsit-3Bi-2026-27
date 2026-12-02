# Esempi guidati del modulo M3 — CSS

Questa cartella contiene il codice che il docente scrive insieme alla classe nella seconda parte di ogni
lezione. I file sono numerati nell'ordine in cui compaiono nella dispensa. Il filo che li tiene insieme è
la cartella `02_SitoStile`, che è il sito del laboratorio costruito in HTML nel modulo M2 e qui vestito
lezione dopo lezione con un foglio di stile esterno.

## Come si aprono

Tutte le pagine sono documenti completi e si aprono con un doppio clic sul file `.html` in Esplora file,
senza server e senza rete. In alternativa si aprono da Visual Studio Code con il clic destro sul file e la
voce *Apri con Live Server*, se l'estensione è installata.

Le cartelle vanno copiate intere. Un foglio di stile è collegato con un percorso relativo: spostando la
sola pagina HTML, o il solo file `.css`, il collegamento si rompe. La pagina continua ad aprirsi, ma senza
alcuno stile, e il browser non dice nulla. La diagnosi si fa nel pannello *Rete* degli strumenti per
sviluppatori, dove il file mancante compare con lo stato 404.

## Elenco dei file

| File | Lezione | Contenuto |
|---|---|---|
| `01_TreModiStile/` | 1 | La stessa pagina di avvisi presentata nei tre modi di applicare uno stile |
| `01_TreModiStile/01a_StileInLinea.html` | 1 | Attributo `style` su ogni elemento: funziona e non è manutenibile |
| `01_TreModiStile/01b_StileIncorporato.html` | 1 | Elemento `style` nell'intestazione: un punto solo, ma valido per una pagina sola |
| `01_TreModiStile/01c_StileEsterno.html` | 1 | Elemento `link` verso un file separato: la forma usata da qui in avanti |
| `01_TreModiStile/avviso.css` | 1 | Il foglio esterno, con l'anatomia commentata di una regola |
| `02_SitoStile/` | 1-5 | Il sito del modulo M2 con il foglio di stile esterno che cresce di lezione in lezione |
| `02_SitoStile/index.html` | 1 | Pagina principale: è da qui che si parte |
| `02_SitoStile/attrezzature.html` | 1 | Seconda pagina, con gli identificatori delle sezioni già presenti da M2 |
| `02_SitoStile/orario.html` | 1 | Tabella dell'orario, con le classi `libero`, `intervallo` e `nota` |
| `02_SitoStile/prenotazione.html` | 1 | Modulo di inserimento dati, con la classe `campo` sui campi di testo |
| `02_SitoStile/stile.css` | 5 | Il foglio di stile completo, quello collegato dalle quattro pagine |
| `02_SitoStile/tappe/stile-lezione1.css` | 1 | Sintassi di una regola e selettori di elemento |
| `02_SitoStile/tappe/stile-lezione2.css` | 2 | Classi, identificatori, discendenza, figlio, raggruppamento, pseudo-classi, ereditarietà |
| `02_SitoStile/tappe/stile-lezione3.css` | 3 | Modello a scatola, `box-sizing`, larghezza della colonna di testo |
| `02_SitoStile/tappe/stile-lezione4.css` | 4 | Tipografia, notazioni di colore, unità relative |
| `03_RegolaCheNonFunziona/` | 2 | Tre casi di regola scritta bene che non produce l'effetto atteso |
| `03_RegolaCheNonFunziona/specificita.html` | 2 | La pagina difettosa, da aprire con gli strumenti per sviluppatori |
| `03_RegolaCheNonFunziona/specificita.css` | 2 | Il foglio con i tre conflitti e il conteggio della specificità commentato |
| `03_RegolaCheNonFunziona/specificita-corretto.html` | 2 | La stessa pagina risolta, da confrontare con la precedente |
| `03_RegolaCheNonFunziona/specificita-corretto.css` | 2 | Le tre correzioni, nessuna delle quali usa `!important` |
| `04_ModelloScatola/` | 3 | I quattro strati della scatola, `box-sizing` a confronto, margini che si fondono |
| `05_UnitaEColori/` | 4 | Cinque unità di misura sulla stessa frase, quattro notazioni di colore, sfondi. Si apre `unita.html`; il foglio sta in `css/` e le immagini in `immagini/`, perché serve a far vedere che un percorso scritto dentro un file `.css` è relativo al foglio e non alla pagina |
| `06_BloccoEInLinea/` | 5 | Blocco, in linea e `inline-block`, barra di navigazione orizzontale, `display: none` |

## Come si guarda il foglio di stile che cresce

Le quattro pagine di `02_SitoStile` sono collegate a `stile.css`, che è la versione finale. Per rivedere il
sito com'era alla fine di una lezione precedente si apre la pagina in Visual Studio Code e si cambia il
valore di `href` nell'elemento `link`:

```html
<link rel="stylesheet" href="tappe/stile-lezione2.css">
```

Le pagine restano identiche: cambia soltanto il foglio. È la dimostrazione pratica della separazione fra
struttura e presentazione, e va fatta vedere alla classe almeno una volta.

## Che cosa è cambiato nell'HTML rispetto al modulo M2

Le quattro pagine provengono da `M2/03_Codice/06_SitoSemantico/`. La separazione fra struttura e
presentazione è stata rispettata: non è stato aggiunto né tolto un solo elemento e non è stato inserito alcun
`div` di servizio. Le modifiche sono di tre tipi, ed è utile conoscerle tutte e tre, perché i moduli M4, M7 e
M8 ripartono da questa copia e non da quella di M2.

Il primo tipo è l'elemento `link` nell'intestazione di ciascuna delle quattro pagine.

Il secondo è l'aggiunta dell'attributo `class` dove serviva un aggancio per il foglio di stile:
`sottotitolo` nella testata, `voce-attiva` sul collegamento della pagina corrente, `avviso` e
`data-pubblicazione` negli avvisi, `scheda-sezione` sulla sezione delle postazioni, `scheda-tecnica`
sull'elenco di definizione, `elenco-programmi` sulla sezione del software, `libero`, `intervallo` e `nota`
nelle celle della tabella, `campo` sui campi del modulo che accettano testo e `pulsante-principale` e
`pulsante-secondario` sui due pulsanti.

Il terzo tipo riguarda il testo, ed è l'unico che esce dalla regola delle due sole modifiche ammesse. Sono
state aggiornate le date in fondo alle quattro pagine, che da "5 novembre 2026" sono diventate
"12 dicembre 2026", e la frase del piè di pagina di `index.html`, dove "senza alcun foglio di stile" è
diventato "con un foglio di stile esterno": in M2 quelle frasi dicevano il vero, qui non lo direbbero più.
Nessun altro testo è stato toccato.

Gli identificatori `postazioni`, `software`, `accesso` e `pianta` della pagina delle attrezzature erano già
lì da M2, dove servivano ai collegamenti interni, e per quello servono ancora: il foglio di stile non li usa.
La ragione è nel commento della sezione 7 di `stile.css` ed è concreta, non formale. Nel sito
`postazioni` è anche l'identificatore del campo numerico del modulo di prenotazione: l'HTML resta valido,
perché le due pagine sono distinte, ma il foglio di stile è uno solo e una regola `#postazioni` avrebbe
raggiunto anche quel campo, disegnandolo diverso da tutti gli altri. È esattamente l'incidente che il modulo
insegna a evitare, ed è il motivo per cui le due sezioni portano una classe di aggancio.

## Vincoli rispettati da tutti gli esempi

Nessun foglio di stile di questa cartella usa Flexbox, griglia CSS, `position` nei valori `absolute`,
`relative`, `fixed` o `sticky`, interrogazioni sui media, variabili CSS o `float`. La disposizione degli
elementi è quella del flusso normale, governata da `display`, dai margini e dalla larghezza. Flexbox e le
interrogazioni sui media sono argomento del modulo M4; la griglia CSS non è in programma quest'anno.

Nessuna pagina contiene JavaScript. Nessun esempio richiede accesso alla rete: non c'è alcun carattere
tipografico scaricato da un servizio esterno, e i tipi dichiarati in `font-family` sono quelli installati
sulle postazioni del laboratorio. Gli unici indirizzi esterni sono i due collegamenti testuali al W3C
ereditati da M2.

Nessuna dichiarazione usa `!important`, con l'unica eccezione del commento in `specificita.css` che ne
spiega il funzionamento per motivare la scelta di non usarlo.

## Verifica delle pagine e del foglio di stile

L'HTML si controlla come in M2, con `https://validator.w3.org/`. Il CSS ha un validatore proprio,
`https://jigsaw.w3.org/css-validator/`, che accetta il caricamento di un file e segnala proprietà
inesistenti, valori non ammessi e unità di misura mancanti. Se la rete del laboratorio non è disponibile si
usa in Visual Studio Code l'estensione **Stylelint**, che segnala gli stessi problemi nel pannello
*Problemi* mentre si scrive.

Il file `specificita.css` supera la validazione, perché non contiene errori di sintassi: contiene conflitti
di specificità, che nessuno strumento automatico può segnalare come errori. È il motivo per cui la
diagnosi si fa con il pannello degli stili e non con un validatore.

## Che cosa succede a questo codice dopo il modulo M3

In M4 la barra di navigazione costruita con `display: inline-block` e la disposizione della pagina vengono
rifatte con Flexbox, e il riquadro laterale smette di stare sotto il contenuto principale per mettersi al
suo fianco. In M5 lo stesso sito viene ricostruito con Bootstrap e le due versioni si confrontano. In M7 il
modulo di prenotazione comincia a reagire alle azioni dell'utente. Il foglio di stile scritto qui non si
butta: si amplia.

### Per chi riparte da questa cartella

I moduli M4, M7 e M8 prendono `02_SitoStile/` come punto di partenza. Rispetto a
`M2/03_Codice/06_SitoSemantico/` l'HTML delle quattro pagine differisce esattamente in questo, e in nulla
d'altro: l'elemento `link` nell'intestazione di ogni pagina; gli attributi `class` elencati sopra, fra cui
`scheda-sezione` ed `elenco-programmi` su due sezioni di `attrezzature.html`; la data del piè di pagina
portata al 12 dicembre 2026 su tutte e quattro le pagine; la frase sul foglio di stile nel piè di pagina di
`index.html`. Nessun elemento aggiunto, nessuno rimosso, nessun identificatore cambiato. La cartella
`tappe/` è materiale interno a M3 e non va propagata.
