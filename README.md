# POC bancaire : beneficiaires et virements

Application de gestion des beneficiaires et des virements bancaires,
basee sur une architecture micro-services avec CQRS et Event Sourcing
(Spring Boot, Axon Framework, Axon Server).

## Stack technique

| Element | Version |
|---|---|
| Java | 21 |
| Spring Boot | 3.4.5 |
| Axon Framework | 4.10.3 |
| Axon Server | via Docker |
| Build | Maven (projet multi-modules) |

| Service | Port | Role |
|---|---|---|
| Axon Server | 8024 | Supervision, recherche d'evenements |
| PostgreSQL | 5432 | `beneficiary_db`, `transfer_db` |
| pgAdmin | 8088 | Administration PostgreSQL |

Lancement : `docker compose up -d`

![Dashboard Axon Server](screenshots/img_1.png)
![Bases dans pgAdmin](screenshots/img.png)
