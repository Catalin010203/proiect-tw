# Testare

**Data testării:** 03.12.2026  
**Mediu:** Spring Boot, MySQL, MySQL Workbench și browser  
**Frontend:** `http://localhost:5500`  
**Backend:** `http://localhost:8080`

## Scenarii și rezultate

| Scenariu | Date inițiale și pași | Rezultat obținut |
|---|---|---|
| Înregistrare | Am completat formularul Register cu prenume, nume, email și parolă. | Contul a fost creat și salvat în tabelul `users`, cu rolul `USER`. Parola a fost stocată ca hash. |
| Autentificare | M-am autentificat cu datele contului creat. | Loginul a reușit, iar sesiunea utilizatorului a fost păstrată prin cookie. |
| Verificarea sesiunii și logout | Am verificat utilizatorul conectat prin `/api/auth/me`, apoi am folosit logout. | Endpointul a returnat utilizatorul autentificat, iar logoutul a închis sesiunea. |
| Încărcarea sălilor disponibile | Am ales o dată viitoare și un interval orar în formularul de creare a evenimentului. | Formularul a încărcat sălile disponibile din baza de date pentru intervalul selectat. |
| Crearea unui eveniment | Autentificat, am completat titlul, descrierea, data, intervalul și sala, apoi am trimis formularul. | Evenimentul a fost salvat în tabelul `events`, asociat utilizatorului și sălii, cu statusul `PENDING_APPROVAL`. |
| Afișarea evenimentului aprobat | Am schimbat manual statusul evenimentului în MySQL la `APPROVED`, apoi am deschis pagina Events. | Endpointul `/api/events` și pagina Events au afișat evenimentul aprobat. |

## Limitări observate

- Interfața de admin pentru aprobarea sau respingerea evenimentelor nu este implementată. Pentru verificarea afișării, statusul evenimentului de test a fost schimbat manual în MySQL.
- Pagina de detalii nu încarcă încă din API detaliile evenimentului selectat.