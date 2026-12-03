# Academic Events

Academic Events este o aplicatie web pentru crearea si descoperirea evenimentelor academice.

## Functionalitati implementate

- Inregistrare si autentificare cu sesiune HTTP.
- Parole stocate folosind BCrypt.
- Utilizatorii noi primesc rolul `USER`; aplicatia mai foloseste rolul `ADMIN`.
- Crearea evenimentelor de catre utilizatori autentificati.
- Cautarea salilor disponibile pentru data si intervalul orar selectat.
- Salvarea evenimentelor in MySQL cu statusul initial `PENDING_APPROVAL`.
- Afisarea evenimentelor cu statusul `APPROVED` in pagina Events, cu cautare si sortare.

## Functionalitati planificate

- Interfata si endpointuri pentru ca administratorul sa aprobe sau sa respinga evenimente.
- Afisarea dinamica a paginii de detalii pentru fiecare eveniment.
- Inscrierea participantilor si gestionarea cererilor/invitatilor.

## Tehnologii

- Frontend: HTML, CSS, JavaScript
- Backend: Java, Spring Boot, Spring Security, Spring Data JPA, Hibernate
- Baza de date: MySQL
- Build: Maven

## Cerinte pentru rulare locala

Sunt necesare Java, MySQL si Python instalate.

1. Porneste serviciul MySQL si creeaza baza de date:

   ```sql
   CREATE DATABASE IF NOT EXISTS academic_events;
   ```

2. Configureaza conexiunea locala la MySQL in `src/main/resources/application.properties`. Credentialele locale nu trebuie adaugate in Git.

3. Din folderul principal al proiectului, porneste backendul intr-un terminal:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

4. Deschide un al doilea terminal in folderul principal al proiectului si porneste frontendul:

   ```powershell
   py -m http.server 5500
   ```

5. Deschide in browser:

    - Login si inregistrare: `http://localhost:5500/front/html/login.html`
    - Evenimente: `http://localhost:5500/front/html/events.html`
    - API cu evenimente aprobate: `http://localhost:8080/api/events`

## API implementat

| Metoda | Endpoint | Acces | Descriere |
|---|---|---|---|
| `POST` | `/api/auth/register` | Public | Creeaza un cont cu rolul `USER`. |
| `POST` | `/api/auth/login` | Public | Autentifica utilizatorul si creeaza sesiunea. |
| `GET` | `/api/auth/me` | Autentificat | Returneaza utilizatorul conectat. |
| `POST` | `/api/auth/logout` | Autentificat | Inchide sesiunea. |
| `GET` | `/api/auth/csrf` | Public | Initializeaza tokenul CSRF pentru frontend. |
| `GET` | `/api/events` | Public | Returneaza evenimentele cu statusul `APPROVED`. |
| `POST` | `/api/events` | Autentificat | Creeaza un eveniment cu statusul `PENDING_APPROVAL`. |
| `GET` | `/api/rooms/available` | Autentificat | Returneaza salile disponibile pentru intervalul solicitat. |

Autentificarea foloseste sesiune HTTP si cookie-uri. Cererile care modifica date trimit tokenul CSRF in headerul `X-XSRF-TOKEN`. Organizatorul unui eveniment este utilizatorul autentificat care l-a creat; `USER` si `ADMIN` sunt rolurile conturilor.

## Structura proiectului

- `front/html/` - paginile HTML.
- `front/css/` - fisierele CSS.
- `front/images/` - imaginile frontendului.
- `src/main/java/com/academicevents/` - codul backendului, organizat in `config`, `controller`, `dto`, `model`, `repository`, `security` si `service`.
- `src/main/resources/` - configurarea aplicatiei.
- `docs/` - documentatia proiectului.

## Documentatie

- [Cerinte](docs/requirements.md)
- [Scenarii de utilizare](docs/use-cases.md)
- [Arhitectura aplicatiei](docs/architecture.md)
- [Modelul de date](docs/data-model.md)
- [Scenarii si rezultate de testare](docs/testing.md)
- [Planul de implementare](docs/implementation-plan.md)
- [Wireframes](docs/wireframes/)

## Echipa

- Sandu Catalin: backend, logica aplicatiei si baza de date.
- Garaba Alexandru: autentificare si securitate.
- Pasa Nicolina: interfata frontend.