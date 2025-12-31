# 🛒 Amizone - Système de Commerce Électronique

> **INF2120 - Programmation orientée objet**  
> Travail pratique #1 - Session E25

## 📋 Description

Amizone est un prototype de site de commerce électronique intégrant un **système de recommandations** basé sur les évaluations des utilisateurs et leur profil d'intérêts. 

Le projet met en pratique les concepts fondamentaux de la POO :
- **Héritage** et **classes abstraites**
- **Polymorphisme** et redéfinition de méthodes
- Manipulation de collections (`ArrayList`)
- Gestion d'exceptions

## 🏗️ Architecture des Classes

```
                    ┌─────────────────┐
                    │   <<abstract>>  │
                    │   Utilisateur   │
                    └────────┬────────┘
                             │
              ┌──────────────┴──────────────┐
              │                             │
    ┌─────────▼─────────┐         ┌────────▼────────┐
    │   Consommateur    │         │   Fournisseur   │
    └───────────────────┘         └─────────────────┘
              │                             │
              │         ┌─────────┐         │
              └────────►│ Produit │◄────────┘
                        └─────────┘
                              │
                    ┌─────────▼─────────┐
                    │      Amizone      │
                    │  (Gestionnaire)   │
                    └───────────────────┘
```

## 📦 Structure du Projet

```
src/
├── Utilisateur.java      # Classe abstraite - attributs communs
├── Consommateur.java     # Gestion des achats
├── Fournisseur.java      # Gestion des produits à vendre
├── Amizone.java          # Orchestration du système
├── Produit.java          # [FOURNI - NE PAS MODIFIER]
├── ExceptionProduitInvalide.java      # [FOURNI]
└── ExceptionInfoProduitInvalide.java  # [FOURNI]
```

## 🔧 Détails d'Implémentation

### Classe `Utilisateur` (abstraite)

| Attribut | Type | Description |
|----------|------|-------------|
| `id` | `int` | Identifiant unique (auto-incrémenté via `seqId`) |
| `pseudo` | `String` | Nom d'utilisateur |
| `motPasse` | `String` | Mot de passe |
| `courriel` | `String` | Adresse courriel |
| `evaluations` | `ArrayList<Integer>` | Notes reçues (1-5) |

**Méthodes abstraites** à implémenter dans les sous-classes :
- `compilerProfil()` → retourne le profil (catégories de produits)
- `evaluer(Utilisateur, int)` → permet d'évaluer un autre utilisateur

### Classe `Consommateur`

Hérite de `Utilisateur` et ajoute :
- `achats : ArrayList<Produit>` — historique des achats
- `acheter(Produit, int)` — effectue un achat
- `fournisseurs()` — retourne les IDs des fournisseurs utilisés

**Profil** : catégories des produits déjà achetés (sans doublons)

### Classe `Fournisseur`

Hérite de `Utilisateur` et ajoute :
- `produits : ArrayList<Produit>` — catalogue de produits
- `ajouterNouveauProduit(Produit, int, double)` — ajoute un produit au catalogue
- `vendre(int, int)` — décrémente le stock après une vente
- `obtenirProduit(int)` — recherche par code

**Profil** : catégories des produits en stock (quantité > 0, sans doublons)

### Classe `Amizone`

Gestionnaire principal du système :

| Méthode | Fonctionnalité |
|---------|----------------|
| `inscrireUtilisateur()` | Inscription avec validations |
| `recommanderUtilisateurs()` | Matching par profils similaires |
| `recommanderProduits()` | Suggestions basées sur les préférences |
| `effectuerTransaction()` | Achat/vente entre utilisateurs |
| `rechercherProduitsParMotCle()` | Recherche full-text dans les descriptions |
| `rechercherFournisseursParEvaluation()` | Classement par réputation |

## 🔄 Système de Recommandations

Le matching entre utilisateurs se fait par **intersection des profils** :

```
Profil Consommateur: ["ÉLECTRONIQUE", "LIVRES", "MUSIQUE"]
Profil Fournisseur:  ["MUSIQUE", "FILMS", "JEUX"]
                            ↓
                    Match sur "MUSIQUE" ✓
```

> 💡 **Analogie** : C'est comme un algorithme de Tinder pour le e-commerce — si t'as déjà acheté de la musique, on te recommande des fournisseurs qui en vendent.

## ⚠️ Gestion des Exceptions

Les méthodes lèvent des exceptions dans un **ordre précis** :

1. `NullPointerException` — paramètre null
2. `ClassCastException` — mauvais type d'utilisateur
3. `Exception` avec message spécifique — règles métier

**Messages d'erreur standardisés** (constantes dans `Amizone`) :
- `MSG_ERR_UTILIS_NULL`
- `MSG_ERR_FOURN_AUCUN_PRODUIT`
- `MSG_ERR_UTILIS_EXISTANT`

## 📝 Conventions de Code

- **Encapsulation** : tous les attributs sont `private`
- **Constantes** : utiliser `static final` pour éviter les magic numbers
- **Ajouts en liste** : toujours à la fin (`add()`)
- **Clonage** : utiliser `clone()` pour les copies de `ArrayList`
- **Arrondi** : `(double)Math.round(moyenne * 100) / 100`

## 🧪 Tests

Aucune classe `main` n'est fournie. Créer vos propres tests unitaires pour valider :
- Les constructeurs (initialisation + copie)
- Les getters/setters
- Les méthodes métier
- Les cas d'erreur (exceptions)

## 📅 Remise

- **Date limite** : 7 juin 2025 à 23h59
- **Fichiers** : `Utilisateur.java`, `Consommateur.java`, `Fournisseur.java`, `Amizone.java`
- **Format** : fichiers séparés (pas de .zip)
- **Encodage** : UTF-8
- **Pénalité retard** : 10% par jour (max 1 jour)

## 🎯 Barème

| Critère | Points |
|---------|--------|
| Qualité du code (style, Javadoc, encapsulation) | 40 |
| Exécution (tests automatisés) | 60 |
| **Total** | **100** |

---

**Auteur** : [Votre nom]  
**Code permanent** : [Votre code]  
**Session** : E25
