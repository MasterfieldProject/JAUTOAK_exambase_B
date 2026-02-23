# Junior Automata Tesztelő - Pótvizsga

## Feladatleírás
Az feladatkiírás végén 5 db tesztesetet láthattok, amely a **Digital Bank** webalkalmazást hivatott tesztelni.
A feladatotok ezen teszteknek az automatizálása olyan módon, hogy közben a következő kritériumoknak eleget kell tenni:
* a feladatot 3db GUI (TC1, TC2, TC3) és 2db API teszt (TC4, TC5) segítségével kell megoldani
* a készülő kódot megfelelő mértékben és minőségben, informatív módon kommentelni kell
* Page Objet Model (POM) osztályokat kell alkalmazni a kód újrafelhasználhatóságának érdekében
* a logolást meg kell valósítani
* az automatikus reportgenerálást meg kell valósítani
* képernyőmentéseket kell készíteni az automatikus tesztjelentések támogatására, ezzel növelve a megérthetőségüket

A feladathoz rendelkezésetekre áll a projektfeladat során összeállított környezet, ami a következőket tartalmazza:
**pom.xml-ben hozzáadott függőségek**
- Selenium
- Log4J
- Allure
- Lombok
- OpenCSV
- RestAssured
- Jackson Databind

**src könyvtár**
- BaseTest és BaseAPI_Test osztályok
- BasePage osztály
- ConfigData osztály: beállítások kezelése
- Consts, GlobalTestData osztályok: globális tesztadatok kezelésére
- Screenshot: képernyőmentések készítése

**resource könyvtár**
- config.properties: beállítások
- globalTestData.properties: globális tesztadatok

**DBank elérés**
- URL: https://eng.digitalbank.masterfield.hu/bank/login
- Swagger UI: https://eng.digitalbank.masterfield.hu/bank/swagger-ui.html

A teszteseteket a **hu.masterfield.exam.testcases** csomag alatt található, üres osztályokban kell megvalósítani. A POM-hoz szükséges page osztályokat pedig a **hu.masterfield.exam.pages** csomagban kell elhelyezni. Ha szükséges további osztályok létrehozása, akkor ezeket is a ebben a két könyvtárban helyezzétek el. **Beadásnál csak 
ezen könyvtárak tartalmát fogadjuk el, bármilyen egyéb fájlt figyelmen kívül hagyunk!** 

A megoldáshoz szükségetek lesz egy profilra, amit magatoknak kell kézzel elkészíteni 
a https://eng.digitalbank.masterfield.hu/bank/login oldalon.
Arra kérünk Titeket, hogy minden mezőt töltsetek ki. 
Az adatoknál azt szeretnénk, ha a bejelentkezésre szolgáló 
**e-mail címet, jelszót, vezetéknevet és keresztnevet** eltárolnátok a **globalTestData.properties** 
fájlban, a kijelölt helyre (# ACCOUNT_DATA komment alá), 
mert a vizsga során használnotok kell ezeket az adatokat.

További feladat, hogy a megoldáshoz szükséges tesztadatokat felvegyétek a **globalTestData.properties**-be. A tesztesetekhez szükséges egyes szekciókat külön jelöltük.

A megoldásra 195 perc áll rendelkezésetekre!

Jó munkát!

## GUI tesztek:
### TC1 - Valid és Invalid bejelentkezés tesztelése - 3 annotált tesztmetódus (@Test)

#### Valid login - lépések:

1. Navigálás: https://eng.digitalbank.masterfield.hu/bank/login
2. Adatkezelési nyilatkozat elfogadása
3. Ellenőrzés, hogy a Login oldal betöltődött
4. Bejelentkezés érvényes, a rendszerben már regisztrált belépési adatok megadásával
5. Ellenőrzés, hogy a HomePage oldal betöltődött

#### Invalid login (üresen hagyott USERNAME mező és valid PASSWORD mező) - lépések:

1. Navigálás: https://eng.digitalbank.masterfield.hu/bank/login
2. Adatkezelési nyilatkozat elfogadása
3. Ellenőrzés, hogy a Login oldal betöltődött
4. Bejelentkezés érvényes, a rendszerben már regisztrált jelszó megadásával, üresen hagyott Username mezővel
5. Ellenőrzés, hogy a hibaüzenet sikeresen megjelent

#### Invalid login (üresen hagyott PASSWORD mező és valid USERNAME mező) - lépések:

1. Navigálás: https://eng.digitalbank.masterfield.hu/bank/login
2. Adatkezelési nyilatkozat elfogadása
3. Ellenőrzés, hogy a Login oldal betöltődött
4. Bejelentkezés érvényes, a rendszerben már regisztrált username megadásával, üresen hagyott password mezővel
5. Ellenőrzés, hogy a hibaüzenet sikeresen megjelent

<hr>

### TC2 - "Checking" típusú accountok valid és invalid létrehozásának tesztelése - 2 annotált tesztmetódus (@Test)

#### Valid számla létrehozás - lépések:

1. Navigálás: https://eng.digitalbank.masterfield.hu/bank/login
2. Adatkezelési nyilatkozat elfogadása
3. Ellenőrzés, hogy a Login oldal betöltődött
4. Bejelentkezés érvényes, a rendszerben már regisztrált belépési adatok megadásával
5. Ellenőrzés, hogy a HomePage oldal betöltődött
6. Navigálás a "Checking" -> "New Checking" oldalra
7. Ellenőrzés, hogy a "Create Checking" oldal betöltődött
8. A **globalTestData.properties**-ben található, # CHECKING_ACCOUNT komment alatt felvett adatok alapján egy új "Checking" típusú account létrehozása
9. Ellenőrzés, hogy a sikeres account elkészítésének visszajelzésére szolgáló üzenet megjelenik

#### Invalid számla létrehozás - lépések:

1. Navigálás: https://eng.digitalbank.masterfield.hu/bank/login
2. Adatkezelési nyilatkozat elfogadása
3. Ellenőrzés, hogy a Login oldal betöltődött
4. Bejelentkezés érvényes, a rendszerben már regisztrált belépési adatok megadásával
5. Ellenőrzés, hogy a HomePage oldal betöltődött
6. Navigálás a "Checking" -> "New Checking" oldalra
7. Ellenőrzés, hogy a "Create Checking" oldal betöltődött
8. A **globalTestData.properties**-ben található, # CHECKING_ACCOUNT komment alatt felvett adatok alapján egy új "Checking" típusú account létrehozása érvénytelen amount-tal
9. Ellenőrzés, hogy a hibás amount megadás visszajelzésére szolgáló üzenet megjelenik


<hr>

### TC3 - A ATM Locations oldal ellenőrzése

#### Lépések:

1. Navigálás: https://eng.digitalbank.masterfield.hu/bank/login
2. Adatkezelési nyilatkozat elfogadása
3. Ellenőrzés, hogy a Login oldal betöltődött
4. Bejelentkezés érvényes, a rendszerben már regisztrált belépési adatok megadásával
5. Ellenőrzés, hogy a HomePage oldal betöltődött
6. Az oldal felső részén található nagyító gombra kattintva a megjelenő inputmezőbe írjunk be érvényes ZIP code-ot (globalTestData.properties), majd nyomjunk "Enter"-t
7. Ellenőrzés, hogy az "ATM Locations" oldal betöltődött
8. Ellenőrzés, hogy a következő 3db ATM-et tartalmazza-e az oldal: "**OTP ATM Budapest**", "**K&H ATM Szeged**", "**Erste ATM Debrecen**"

<hr>

## API tesztek:

### TC4 - A felhasználói profilhoz megadott vezeték- és keresztnév ellenőrzése a külső adatforrásban található ID alapján

#### Lépések:

1. Az authentication-controller segítségével authorizáljuk magunkat az igényelt tokennel. Ehhez használjuk az "**admin@demo.io**" felhasználónevet és a "**Demo123!**" jelszót, mindkét esetben idézőjelek nélkül
2. **GET** metódus segítségével a **/api/v1/user/{id}** végponton keresztül kérdezzük le az általunk létrehozott profil adatait az ID segítségével
3. Ellenőrzés, hogy a kapott válaszban található "firstName" és "lastName" megegyezik a **globalTestData.properties**-ben található, az #ACCOUNT_DATA comment után található "firstName" és "lastName" inputokkal

<hr>

### TC5 - ATM Locations tesztelése érvényes és érvénytelen Zipcode-al

#### Érvényes zipcode megadása - lépések:

1. Az authentication-controller segítségével authentikáljuk magunkat az igényelt tokennel. Ehhez használjuk az "**admin@demo.io**" felhasználónevet és a "**Demo123!**" jelszót, mindkét esetben idézőjelek nélkül
2. Egy **GET** metódus segítségével a **/api/v1/search/atm** végponton keresztül kérdezzük le a rendelkezésre álló ATM eszközök listáját egy érvényes zipcode segítségével
3. Ellenőrzés, hogy a válasz státuszkódja 200
4. Ellenőrzés, hogy az ATM találatok száma megegyezik az elvárt értékkel (10)

#### Érvénytelen zipcode megadása - lépések:

1. Az authentication-controller segítségével authentikáljuk magunkat az igényelt tokennel. Ehhez használjuk az "**admin@demo.io**" felhasználónevet és a "**Demo123!**" jelszót, mindkét esetben idézőjelek nélkül
2. Egy **GET** metódus segítségével a **/api/v1/search/atm** végponton keresztül adjunk meg egy érvénytelen zipcode-ot 
3. Ellenőrzés, hogy a válasz státuszkódja 500
