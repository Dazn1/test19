# Rune Cooldown HUD (Fabric 1.18.2, ComplexMC Factions)

Mod **solo client**. Mostra un pannello verticale con le abilita' delle rune che hai davvero:

```
Swift Strike (55s)    (arancione)
Sneeze ready          (verde)
```

## Come funziona

1. **Quali abilita' hai**: ogni secondo la mod legge la descrizione degli item nel tuo inventario
   (armatura, offhand, hotbar e zaino) e cerca i nomi delle abilita' (es. "Swift Strike I" sui gambali).
   Le abilita' degli item che non hai non compaiono.
2. **Cooldown sempre visibile**: quando il sistema `/binds` e' aperto, il server mostra le boss bar con il tempo
   (es. `Swift Strike (55s)`). La mod legge quel tempo e poi **lo conta da sola**, anche a binds chiusi.
   Parte anche appena usi un'abilita': legge il messaggio in chat "You used your ..." e usa il cooldown
   della guida per quel livello.
3. Una boss bar **senza tempo** nel titolo vuol dire abilita' pronta.
4. Quando il cooldown finisce: **"<Nome> ready"** (verde).

Il database interno (`abilities.json`, 143 abilita' di Factions) viene dalla
[guida ufficiale](https://www.mc-complex.com/forums/vanilla/wiki-page/80/complex-runes-guide-infuser-tomes-and-every-rune-2026/).

## Novita' v1.5.6

- **Cooldown che partiva solo dopo /binds**: la mod ora legge anche, a ogni tick, le righe nuove gia' presenti in chat. Con Debug attivo compare `[RuneCD] chat line read: ...`.

## Novita' v1.5.5

- **Cooldown che resta se togli gli item**: un cooldown (o effetto) ancora in corso resta nel pannello fino alla fine anche se svuoti l'inventario o l'abilita' non e' piu' nei binds; sparisce solo quando finisce. Prima poteva sparire per le abilita' che non risultavano piu' "bound".

## Novita' v1.5.4

- **Cooldown che non partiva (solo dopo /binds)**: i messaggi che il server manda con tipo "chat" ma senza un giocatore come mittente (il caso piu' comune per i plugin) erano trattati come chat di un giocatore e ignorati dalle regole "morbide" (messaggio `Nome V | ...` senza spunta, avviso "on cooldown"). Ora contano come messaggi del server; la chat dei giocatori resta ignorata.

## Novita' v1.5.3

- **Uso abilita' non riconosciuto (riga che resta su "ready" finche' non apri /binds)**: ora vale come uso anche il messaggio standard del server `Nome V | ...` (system / action bar) senza il segno di spunta, purche' non sia un rifiuto, un avviso di cooldown o un avviso di fine effetto. Con Debug attivo compare `use detected from the message prefix`.

## Novita' v1.5.2

- **Nuovi vKit** (rosso e blu): Smoke Out (Helmet, 180s, effetto 7s), Dash (Leggings, 50s), Fortify (Backpack, 180s, effetto 5s) per il rosso; Safe Zone (Backpack, 180s, effetto 15s), Stomp (Leggings, 150s), Stim Pack (Crossbow, 150s, effetto 5s) per il blu.
  Quelle con un effetto mostrano prima il conto alla rovescia verde, poi il cooldown gia' scalato.

## Novita' v1.5.1

- **Critical Charge** (Cyber Leggings) aggiunta per tutti e 5 i livelli: quando la usi la riga diventa verde per 6s / 7s / 8s / 9s / 10s, poi diventa bianca in fondo alla lista senza "ready" e torna del suo colore con "ready" solo dopo 100 colpi presi con i leggings indossati (campo `chargeHits` in `abilities.json`).

## Novita' v1.5.0

- **Fase "effetto attivo"** (Power Pylon, Toxic Forcefield): appena usi l'abilita' la riga diventa **verde chiaro** e conta la durata dell'effetto (es. `Power Pylon (15s)`).
  Il cooldown parte nello stesso momento dell'uso e scorre gia' sotto: quando l'effetto finisce la riga passa al cooldown **gia' scalato**.
  Si configura nel campo `duration` di `abilities.json` (secondi per livello, un solo valore = uguale per tutti i livelli) e con `effectFormat` / `colorEffect` nella config.
  Puoi aggiungere `duration` a qualsiasi altra abilita'.
- **Nuove/corrette nel database**: Vampire Bite (Sword, 2 min) aggiunta; Toxic Forcefield ora ha il cooldown; Forcefield (vKit) ora ha il cooldown di 5 min.
- **Fix nomi dentro nomi**: un testo con "Toxic Forcefield" non riconosce piu' anche "Forcefield" (prima poteva far comparire/avviare un'abilita' sbagliata).
- **Impostazioni**: tutti i pulsanti e i testi sono su un'unica griglia (stesso bordo sinistro e stessa larghezza per ogni riga).

## Novita' v1.4.9

- **Il cooldown parte solo dal messaggio del server.** Il tasto premuto non avvia piu' nessun cooldown (`detectHotkeys` ignorato), e nemmeno i messaggi generici che nominano un'abilita'.
  Parte solo con un messaggio che conferma l'uso (`You used/unleashed...` o `Nome | ✔ ...`, oppure il messaggio finale `confirm` per Gateway).
  Cosi' se il server non attiva l'abilita' (es. tasto dello slot gia' in mano) il pannello non mostra un cooldown finto.
  Restano i tempi letti dalle boss bar di `/binds` e dai messaggi "on cooldown (Ns)" del server.

## Novita' v1.4.8

- **Binds aggiornati subito.** Mentre il menu dei binds (titolo che contiene `bind` o `Rune Abilities`, regex in `bindsScreenTitle`) e' aperto, la mod legge le abilita' degli item
  dentro il menu (non quelli del tuo inventario). Quando lo chiudi la lista dei bound si aggiorna all'istante, senza dover riaprire `/binds`.
  Con il debug attivo compare `[RuneCD] binds menu closed, bound abilities: ...`.

## Novita' v1.4.7

- **Fix: abilita' non nei binds che comparivano nel pannello** (es. Banshee's Wail). Usare un'abilita' (o un messaggio in chat che la nomina) non la aggiunge piu' ai binds:
  solo le boss bar di `/binds` decidono cosa e' bound.
- **Fix: lista vecchia che non si svuotava.** Se scrivi `/binds` e non compare nessuna boss bar (binds vuoti), la lista salvata in `boundAbilities` viene azzerata.
  Dopo l'aggiornamento scrivi `/binds` una volta per rinfrescare la lista.

## Novita' v1.4.6

- **Abilita' a due usi (Gateway)**: il cooldown parte solo col messaggio finale (`You created two portals...`). Il primo uso (`First portal location set...`)
  e l'errore (`You can not place a portal here...`) non lo avviano, e nemmeno il tasto premuto. Si configura nel campo `confirm` di `abilities.json`
  (testo/regex da cercare nel messaggio): se un'altra abilita' funziona a due usi basta aggiungerlo.
- **Messaggi con ✔ / ✗**: un messaggio tipo `Bonesaw III | ✔ You unleashed a chain of bones!` avvia il cooldown, uno con `✗` o `can not ...` mai.
- **Tasto 1-9 dello slot gia' in mano**: nessun cooldown dal tasto, parte solo quando arriva il messaggio in chat che conferma l'uso.

## Novita' v1.4.5

- **Abilita' non disponibili in fondo**: le righe bianche (armatura non indossata, item non in hotbar) vengono mostrate dopo tutte le altre, cosi' non disturbano (config: `inactiveLast`, default `true`).

## Novita' v1.4.4 / v1.4.3 / v1.4.2 / v1.4.1 / v1.4.0

- **Warm-up armature**: quando indossi un pezzo di armatura con rune, il pannello mostra `Nome warming up (7.5s)` finche' non puoi usarla
  (letto dal messaggio "Your Helmet's Seasonal Rune is warming up ... (7.5s)").
- **Solo abilita' nei binds**: il pannello mostra solo le abilita' che sono nel tuo `/binds`. La mod le impara da sola quando apri `/binds`
  (le salva in `boundAbilities` nella config). Se un'abilita' non e' nei binds non compare nessuna riga.
  Interruttore **Only bound** nelle impostazioni (config: `onlyBound`).
- **Tasti 1-9**: se premi il numero dello slot hotbar che hai gia' in mano il server ignora il tasto (l'abilita' non parte), quindi la mod non avvia il cooldown.
- **Cooldown subito dopo l'uso**: oltre al messaggio in chat, la mod legge anche i messaggi della action bar/di sistema (`ClientPlayNetworkHandlerMixin`)
  e riconosce il **tasto premuto mentre `/binds` e' aperto** (config: `detectHotkeys`). Il cooldown viene dal database, non serve riaprire `/binds`.
- **Abilita' non attive in bianco**: se l'armatura non e' indossata, o l'item e' nei 27 slot dello zaino / nell'offhand invece che nella hotbar, la riga e' bianca invece che colorata senza la scritta "ready" (config: `dimInactive`, `colorInactive`, `inactiveFormat`). Il debug in chat ora dice dove e' stata trovata ogni abilita': `(worn)`, `(hotbar)`, `(inventory)`, `(offhand)`.
- **Colore bordo**: clicca il quadratino nelle impostazioni per scegliere da una palette di colori base (si puo' ancora scrivere l'hex).
- **"ready" col colore dell'abilita'** (prima era sempre verde).
- **Impostazioni**: trasparenza dello sfondo (slider 0-100%), bordo ON/OFF e colore del bordo (hex RRGGBB). Dimensione massima **200%**.
- Tutti i testi di debug e i log sono in inglese.

## Colori

Ogni abilita' in cooldown ha il **colore della sua crate** (es. High on Love = rosa, tema San Valentino).
I colori sono nel campo `color` di `abilities.json` e sono una mia assegnazione per tema:
si possono cambiare dalla config con `colorOverrides`, ad esempio:

```json
"colorOverrides": { "High on Love": "FF69B4", "Swift Strike": "00FFAA" }
```

## Impostazioni in gioco

Premi **K** (si cambia da Opzioni > Comandi > Rune Cooldown):

- **Trascina** il pannello per spostarlo
- **Rotella** o pulsanti **- / +** per ingrandire e rimpicciolire: il pannello cresce/si riduce **dal centro** in tutte le direzioni
- Il menu e' in inglese. Interruttori: **Only my items**, **Item type check**, **Debug**, **Auto-discover**, **Hide boss bars** (nasconde le boss bar vanilla)

## Come ottenere il .jar

1. Carica su GitHub tutti i file di questa cartella **trascinando le cartelle intere** (`src`, `gradle`, `.github`...).
2. Scheda **Actions**: parte da solo il workflow `build`.
3. A build verde scarica l'artifact `runecooldown-jar`: dentro c'e' `runecooldown-1.5.5.jar`.

Per aggiornare una versione gia' caricata basta trascinare di nuovo le cartelle e i file sul repository:
quelli con lo stesso percorso vengono sostituiti.

## Installazione su Lunar Client

1. Launcher Lunar > versione **1.18.2** con modulo **Fabric**.
2. Trascina nella finestra del launcher `runecooldown-1.5.5.jar` e **Fabric API 0.77.0+1.18.2**.
3. Se Lunar crasha con la mod, prova Fabric normale con gli stessi due file.

## Se il pannello e' vuoto o sbagliato

Lascia `debug` attivo (default). In chat compaiono righe come:

- `[RuneCD] abilities found in items: Swift Strike 1` — cosa ha riconosciuto negli item.
  Se dice "none" ma hai item con abilita', prova a disattivare **Item type check**.
- `[RuneCD] unrecognized boss bar: "..."` — titoli che non corrispondono a nessuna abilita'.

Nel file `logs/latest.log` (cartella di gioco) le righe `[RuneCD] item ...` contengono la descrizione completa
degli item: servono per correggere il riconoscimento se il formato e' diverso dal previsto.

## Config (`config/runecooldown.json`)

| Opzione | Cosa fa |
| --- | --- |
| `useAbilityColors` | colore della crate per le abilita' in cooldown (se `false` usa `colorCooldown`) |
| `readyUsesAbilityColor` | anche "ready" nel colore dell'abilita' invece che verde |
| `colorOverrides` | colori personalizzati per abilita', es. `{"High on Love": "FF69B4"}` |
| `onlyOwned` | mostra solo abilita' degli item che hai (o in cooldown) |
| `strictItemType` | l'abilita' conta solo se scritta sul tipo di item giusto |
| `dimInactive`, `colorInactive` | colore del testo (default bianco) per le abilita' che non puoi usare in questo momento |
| `inactiveLast` | sposta in fondo al pannello le abilita' non disponibili (righe bianche) |
| `onlyBound` | mostra solo le abilita' che sono nei tuoi binds |
| `detectHotkeys` | avvia il cooldown quando premi il tasto di un bind con `/binds` aperto |
| `warmupFormat`, `warmupSeconds` | testo e durata del warm-up delle armature |
| `effectFormat`, `colorEffect` | testo e colore (verde chiaro) mentre dura l'effetto di Power Pylon / Toxic Forcefield |
| `bgTransparency` | trasparenza dello sfondo in % (0 = pieno, 100 = invisibile) |
| `showBorder`, `colorBorder` | bordo on/off e colore |
| `scanScope` | `inventory` (tutto), `hotbar` (armatura + hotbar), `equipped` (armatura + item in mano) |
| `tiers` | livello forzato, es. `{"Flurry": 3}` |
| `readyFormat`, `cooldownFormat` | testi, con `{name}` e `{time}` |
| `minutesFrom` | da quanti secondi usare m:ss (0 = sempre secondi) |
| `timeRegex` | come leggere i secondi dal titolo delle boss bar |
| `x`, `y`, `width`, `rowHeight`, `scale`, `maxRows` | posizione e dimensioni (`scale` massimo 2.0 = 200%) |
| `colorBackground`, `colorBorder`, `colorReady`, `colorCooldown` | colori AARRGGBB (`colorCooldown` e' il colore di riserva) |

## Limiti attuali

- Il collegamento diretto a `/binds` non c'e': la mod non puo' leggere i bind dal server, ricava tutto da boss bar, chat, action bar, tasti e item.
- Per sapere quali abilita' sono nei binds devi aprire `/binds` almeno una volta (poi la lista viene ricordata).
- Il cooldown a binds chiusi parte dal messaggio in chat o dall'ultima volta che hai visto la boss bar:
  se usi un'abilita' senza che compaia il messaggio, il pannello la mostra pronta finche' non riapri `/binds`.
- Abilita' non presenti nella guida (es. quelle del kit vKit non elencate) non sono nel database.
- Zaino, reliquia e set completo sono item personalizzati: per questi il controllo del tipo item e' disattivato.
