# TP 13 — Service web SOAP bancaire

Service bancaire SOAP construit avec Spring Boot, Apache CXF/JAX-WS, Spring Data JPA, Hibernate et H2 en mémoire. Les comptes sont sérialisés en XML avec JAXB.

## Prérequis

- JDK 17+
- Maven 3.8+
- Port TCP 8082 libre

## Démarrage

```bash
mvn clean package
mvn spring-boot:run
```

Le WSDL généré par CXF est disponible à l’adresse `http://localhost:8082/services/ws?wsdl`. Le point de terminaison SOAP est `http://localhost:8082/services/ws`.

## Opérations SOAP

| Opération | Paramètres | Résultat |
|---|---|---|
| `getComptes` | — | Tous les comptes |
| `getCompteById` | `id` | Un compte ou `null` |
| `createCompte` | `solde`, `type` (`COURANT` ou `EPARGNE`) | Compte créé avec date et identifiant générés |
| `deleteCompte` | `id` | `true` si le compte existait et a été supprimé |

Au premier démarrage, trois comptes de démonstration sont insérés si la base est vide.

## Essai dans SoapUI

1. Démarrer l’application et créer un projet SOAP en important `http://localhost:8082/services/ws?wsdl`.
2. Lancer `getComptes` et `getCompteById` pour consulter les comptes initiaux.
3. Pour `createCompte`, utiliser par exemple `solde=2500.0` et `type=EPARGNE`.
4. Copier l’identifiant obtenu dans `deleteCompte`; la réponse doit être `true`.

SoapUI génère automatiquement les enveloppes XML des quatre opérations à partir du WSDL.

## Console H2

Ouvrir `http://localhost:8082/h2-console` et utiliser :

- JDBC URL : `jdbc:h2:mem:testdb`
- User Name : `sa`
- Password : vide

La base étant en mémoire, elle est réinitialisée à l’arrêt de l’application.

## Structure

```text
src/main/java/com/example/demo/
├── DemoApplication.java
├── config/CxfConfig.java
├── config/DemoDataConfiguration.java
├── entities/Compte.java
├── entities/TypeCompte.java
├── repositories/CompteRepository.java
└── ws/CompteSoapService.java
```
