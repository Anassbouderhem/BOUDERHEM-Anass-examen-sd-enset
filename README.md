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

## beneficiary-service

| Parametre | Valeur |
|---|---|
| Port | 8081 |
| Base | `beneficiary_db` |
| Axon Server | `localhost:8124` |
| Serializer | Jackson (general, events, messages) |

![Application connectee dans Axon Server](screenshots/img_2.png)

### cote Command

| Commande | Evenement | Endpoint |
|---|---|---|
| `CreateBeneficiaryCommand` | `BeneficiaryCreatedEvent` | `POST /commands/beneficiaries/create` |

Regles : nom et prenom obligatoires, type obligatoire, rib de 24 caractères.

Test 1, creation valide (200) :
![Creation valide](screenshots/img_3.png)

Test 2, nom vide (400) :
![Nom vide](screenshots/img_4.png)

### cote Query
| Requete | Reponse | Endpoint |
|---|---|---|
| `GetAllBeneficiariesQuery` | `BeneficiaryListResponse` | `GET /query/beneficiaries` |
| `GetBeneficiaryByIdQuery` | `BeneficiaryResponse` | `GET /query/beneficiaries/{id}` |

![Liste des beneficiaires](screenshots/img_5.png)
![Beneficiaire par id](screenshots/img_6.png)
![Table beneficiaries](screenshots/img_8.png)
![Axon](screenshots/img_7.png)

## transfer-service

| Parametre | Valeur |
|---|---|
| Port | 8082 |
| Base | `transfer_db` |
| Axon Server | `localhost:8124` |
| Serializer | Jackson (general, events, messages) |

![Application connectee dans Axon Server](screenshots/img_12.png)

### Cote Command

| Commande | Evenement | Endpoint |
|---|---|---|
| `CreateTransferCommand` | `TransferCreatedEvent` | `POST /commands/transfers/create` |

Regles : montant strictement superieur a 100 DH, solde du compte source
suffisant , beneficiaire, RIB source et type
(NORMAL ou INSTANTANE) obligatoires. 
Le statut initial est `PENDING`.

Test 1, creation valide (200) :
![Creation valide](screenshots/img_9.png)

Test 2, montant egal a 99 (400) :
![Montant refuse](screenshots/img_10.png)

Test 3, solde insuffisant (400) :
![Solde insuffisant](screenshots/img_11.png)

Evenements dans Axon Server :
![Evenements Transfer](screenshots/img_13.png)