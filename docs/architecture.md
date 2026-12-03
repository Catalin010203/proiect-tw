# Arhitectura aplicatiei - Academic Events

## 1. Arhitectura generala

Aplicatia foloseste trei componente: frontend static, backend REST si baza de date MySQL.

Frontendul si backendul ruleaza separat in dezvoltare. Browserul incarca paginile HTML, CSS si JavaScript, apoi comunica cu backendul prin cereri HTTP si date JSON.

## 2. Componente

### Frontend

Codul frontend se afla in `front/`:

- `front/html/` contine paginile aplicatiei.
- `front/css/` contine stilurile.
- `front/images/` contine imaginile.

Pagina de autentificare trimite cereri pentru inregistrare si login. Formularul de creare a evenimentului cere salile disponibile si trimite evenimentul la backend. Pagina Events incarca evenimentele aprobate din API.

### Backend

Backendul Java Spring Boot se afla in `src/main/java/com/academicevents/` si este organizat pe responsabilitati:

- `controller` primeste cererile HTTP si returneaza raspunsuri JSON.
- `dto` defineste datele primite si returnate de API.
- `service` contine logica aplicatiei si validarile operationale.
- `repository` acceseaza datele prin Spring Data JPA.
- `model` contine entitatile persistate.
- `security` si `config` configureaza autentificarea, autorizarea si securitatea.

Hibernate si Spring Data JPA realizeaza persistenta in MySQL.

### Baza de date

Baza de date folosita local este `academic_events`. In implementarea curenta sunt persistate conturile (`users`), salile (`rooms`) si evenimentele (`events`).

## 3. Diagrama componentelor

```mermaid
flowchart LR
    Browser[Browser] -->|HTML, CSS, JavaScript| Frontend[Frontend static<br/>front/]
    Frontend -->|HTTP si JSON| Security[Spring Security]
    Security --> Controllers[REST Controllers]
    Controllers --> DTOs[DTO-uri si validari]
    DTOs --> Services[Servicii]
    Services --> Repositories[Spring Data JPA Repositories]
    Repositories -->|Hibernate / JPA| Database[(MySQL<br/>academic_events)]