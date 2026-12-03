# Modelul de date - Academic Events

## 1. Baza de date

Aplicatia foloseste baza de date MySQL `academic_events`. In implementarea curenta, Hibernate persista entitatile `User`, `Room` si `Event` in tabelele `users`, `rooms` si `events`.

## 2. Entitati implementate

### User - tabelul `users`

Retine conturile utilizatorilor.

| Camp | Tip logic | Reguli |
|---|---|---|
| `id` | BIGINT | Cheie primara, generata automat |
| `first_name` | VARCHAR(80) | Obligatoriu |
| `last_name` | VARCHAR(80) | Obligatoriu |
| `email` | VARCHAR(254) | Obligatoriu, format email, unic |
| `password_hash` | VARCHAR(60) | Obligatoriu; stocheaza hash BCrypt, nu parola in clar |
| `role` | VARCHAR(20) | `USER` sau `ADMIN` |

La inregistrare, aplicatia atribuie rolul `USER`. Organizatorul nu este un rol global al contului; este utilizatorul asociat unui eveniment.

### Room - tabelul `rooms`

Retine salile disponibile pentru evenimente.

| Camp | Tip logic | Reguli |
|---|---|---|
| `id` | BIGINT | Cheie primara, generata automat |
| `name` | VARCHAR(100) | Obligatoriu |
| `building` | VARCHAR(150) | Obligatoriu |

Combinatia `building` si `name` trebuie sa fie unica.

### Event - tabelul `events`

Retine evenimentele create de utilizatori.

| Camp | Tip logic | Reguli |
|---|---|---|
| `id` | BIGINT | Cheie primara, generata automat |
| `title` | VARCHAR(150) | Obligatoriu |
| `description` | TEXT | Obligatoriu |
| `start_date` | DATETIME | Obligatoriu |
| `end_date` | DATETIME | Obligatoriu; trebuie sa fie dupa `start_date` |
| `room_id` | BIGINT | Cheie externa catre `rooms.id`, obligatoriu |
| `organizer_id` | BIGINT | Cheie externa catre `users.id`, obligatoriu |
| `status` | VARCHAR(30) | `PENDING_APPROVAL`, `APPROVED` sau `REJECTED` |

Evenimentele create prin aplicatie primesc initial statusul `PENDING_APPROVAL`.

## 3. Relatii

- Un utilizator poate fi organizatorul mai multor evenimente.
- Fiecare eveniment are un singur organizator, referentiat prin `organizer_id`.
- O sala poate fi folosita de mai multe evenimente, daca intervalele nu se suprapun.
- Fiecare eveniment foloseste o singura sala, referentiata prin `room_id`.

## 4. Validari si disponibilitatea salilor

Backendul valideaza titlul, descrierea, datele si identificatorul salii. Data de inceput si data de sfarsit trebuie sa fie in viitor, iar data de sfarsit trebuie sa fie dupa data de inceput.

La verificarea disponibilitatii, evenimentele cu statusurile `PENDING_APPROVAL` si `APPROVED` blocheaza sala pentru intervalul lor. Evenimentele `REJECTED` nu blocheaza sala.

## 5. Statusul implementarii

Interfata si endpointurile de admin pentru aprobarea sau respingerea evenimentelor nu sunt implementate inca. In timpul testarii, statusul unui eveniment poate fi schimbat manual in MySQL.

Inscrierile (`Registration`), agenda (`Agenda`) si feedbackul (`Feedback`) sunt planificate si nu au tabele in schema curenta.