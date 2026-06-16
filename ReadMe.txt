SPIRALA 4 - Poboljšanja aplikacije
___________________________________


KORISNIČKA PERSPEKTIVA
___________________________________

1. Legenda za status boje

   Svaki kviz na listi ima obojenu tačku u gornjem desnom uglu kartice,
   ali aplikacija nigdje nije objašnjavala šta boje znače. Korisnik koji
   prvi put otvori aplikaciju nema načina da zna razliku između, npr.,
   plave i zelene tačke.

   Dodano je dugme "?" u toolbar-u ekrana s listom kvizova. Klikom na
   njega otvara se dijalog koji prikazuje sve četiri boje uz njihovo
   objašnjenje:

      Zelena  — aktivan kviz, može se rješavati
      Plava   — kviz je već urađen
      Žuta    — kviz još nije počeo
      Crvena  — rok je prošao, kviz nije urađen

   Dijalog se zatvara klikom na "Zatvori".


2. Feedback nakon upisivanja na predmet

   Kada korisnik odabere godinu, predmet i grupu i klikne "Upiši me",
   aplikacija je slala zahtjev ka serveru, ali korisnik nije dobijao
   nikakvu povratnu informaciju. Nije bilo jasno je li upis uspio,
   da li se nešto uopće desilo, ili je možda došlo do greške.

   Dodan je popup dijalog koji se pojavljuje odmah nakon pokušaja upisa:
   - Ako je upis uspio, prikazuje se poruka "Uspješno ste upisani u
     odabranu grupu."
   - Ako upis nije uspio, prikazuje se poruka "Upis nije uspio.
     Molimo pokušajte ponovo."

   Dijalog se zatvara klikom na "U redu".


3. Poruka pri praznoj listi kvizova

   Kada korisnik postavi filter koji ne odgovara nijednom kvizovm
   (npr. "Urađeni kvizovi" a nije uradio nijedan), ekran bi ostao
   potpuno prazan. Korisnik ne može znati je li to greška aplikacije,
   problem s mrežom, ili jednostavno nema kvizova za taj filter.

   Umjesto praznog ekrana, sada se prikazuje poruka:
   "Nema kvizova za odabrani filter."
   Time je korisniku jasno da je filter primijenjen ispravno, ali da
   nema kvizova koji mu odgovaraju.


RAZVOJNA PERSPEKTIVA
___________________________________

1. StatusKviz enum — semantički nazivi umjesto naziva boja

   Enum StatusKviz je imao vrijednosti PLAVA, ZELENA, ZUTA i CRVENA.
   Ovi nazivi opisuju izgled, a ne značenje statusa. Svaki developer
   koji naiđe na provjeru tipa "status == StatusKviz.PLAVA" mora znati
   napamet da plava znači "urađen kviz". Ovo nije vidljivo iz koda.

   Vrijednosti su preimenovane u:
      PLAVA   -> URADJEN
      ZELENA  -> AKTIVAN
      ZUTA    -> BUDUCI
      CRVENA  -> PROPUSTEN

   Sada provjera "status == StatusKviz.URADJEN" govori sama za sebe,
   bez potrebe za dodatnim znanjem ili komentarima.


2. KvizCard — spajanje KvizHeader i KvizBody u jednu komponentu

   Vizualni prikaz jedne kartice kviza bio je podijeljen u tri odvojena
   fajla: KvizHeader (gornji dio kartice s nazivom predmeta i statusom),
   KvizBody (donji dio s nazivom kviza, datumom i trajanjem) i KvizItem
   (koji ih spaja u Card). Novi developer koji želi razumjeti kako
   izgleda jedna kartica mora otvoriti i pratiti sva tri fajla.

   Kreirana je nova komponenta KvizCard koja objedinjuje header i body
   logiku u jednom fajlu. KvizItem sada koristi KvizCard umjesto
   pozivanja KvizHeader i KvizBody odvojeno. Fajlovi KvizHeader.kt i
   KvizBody.kt su uklonjeni iz projekta.


3. Stringovi premješteni u strings.xml

   Svi tekstovi vidljivi korisniku bili su hardkodirani kao literali
   direktno u Kotlin kodu ("Upiši me", "Prikaži kvizove", "Filteri",
   "Nema kvizova za odabrani filter.", "Pošalji odgovor", itd.).
   Ovakav pristup znači da za izmjenu jednog teksta treba pronaći
   odgovarajuće mjesto u kodu, a lokalizacija na drugi jezik nije
   moguća bez refaktorisanja.

   Svi UI stringovi su premješteni u res/values/strings.xml i
   referenciraju se putem stringResource() u composable funkcijama.
   Ovo je standardni Android pristup: tekstovi su na jednom mjestu,
   lako se mijenjaju i aplikacija je spremna za lokalizaciju.
