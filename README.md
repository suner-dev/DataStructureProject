# 📚 Library Management System

## 🎯 Description

Système de gestion de bibliothèque développé en Java utilisant les structures de données et algorithmes classiques.

**Auteur**: Ngansop Sumo Rainer  
**Cours**: Data Structures & Algorithms  
**Version**: 1.0

---

## 📁 Structure du Projet

```
library-management-system/
├── src/                           # Code source
│   ├── main/
│   │   └── Main.java              # Point d'entrée de l'application
│   ├── model/
│   │   ├── Book.java              # Classe représentant les livres
│   │   ├── ActivityStack.java     # Structure Stack (LIFO)
│   │   └── BorrowingHistory.java  # Structure Linked List
│   ├── core/
│   │   └── Library.java           # Gestion de la bibliothèque (Array)
│   ├── algorithms/
│   │   ├── SortAlgorithms.java    # Algorithmes de tri
│   │   └── SearchAlgorithms.java  # Algorithmes de recherche
│   ├── ui/
│   │   └── ConsoleUI.java         # Interface utilisateur console
│   └── utils/
│       ├── InputValidator.java    # Validation des entrées
│       └── Formatter.java         # Formatage des messages
├── resources/
│   ├── classes_UML.pdf            # Diagramme UML des classes
│   ├── tests_execution.html       # Exemple d'exécution avec tests
│   └── lien_github.txt            # Lien du repository GitHub
└── README.md                      # Instructions pour exécuter le projet
```

---

## 🎓 Structures de Données Utilisées

### 1. Array (Tableau)
- **Usage**: Stockage des livres dans la bibliothèque
- **Classe**: `Library.java`
- **Complexité**: 
  - Accès: O(1)
  - Recherche: O(n)
  - Insertion/Suppression: O(n)

### 2. Stack (Pile LIFO)
- **Usage**: Suivi des activités récentes
- **Classe**: `ActivityStack.java`
- **Complexité**: 
  - Push: O(1)
  - Pop: O(1)
  - Peek: O(1)

### 3. Linked List (Liste Chaînée)
- **Usage**: Historique des emprunts par livre
- **Classe**: `BorrowingHistory.java`
- **Complexité**:
  - Insertion: O(n)
  - Parcours: O(n)

### 4. HashMap
- **Usage**: Statistiques par genre
- **Méthode**: `Library.getBooksByGenre()`
- **Complexité**: O(1) en moyenne

---

## 🧮 Algorithmes Implémentés

### Algorithmes de Tri

| Algorithme | Complexité | Classe | Ligne |
|------------|-----------|--------|-------|
| **Bubble Sort** | O(n²) | SortAlgorithms.java | 7 |
| **Selection Sort** | O(n²) | SortAlgorithms.java | 21 |
| **Quick Sort (Year)** | O(n log n) | SortAlgorithms.java | 38 |
| **Quick Sort (Title)** | O(n log n) | SortAlgorithms.java | 60 |
| **Quick Sort (Genre)** | O(n log n) | SortAlgorithms.java | 81 |

### Algorithmes de Recherche

| Algorithme | Complexité | Classe | Ligne |
|------------|-----------|--------|-------|
| **Linear Search (Title)** | O(n) | SearchAlgorithms.java | 9 |
| **Linear Search (Author)** | O(n) | SearchAlgorithms.java | 18 |
| **Linear Search (ISBN)** | O(n) | SearchAlgorithms.java | 27 |
| **Binary Search (Title)** | O(log n) | SearchAlgorithms.java | 45 |
| **Binary Search (Author)** | O(log n) | SearchAlgorithms.java | 64 |
| **Search by Genre** | O(n) | SearchAlgorithms.java | 36 |

---

## ⚙️ Instructions d'Exécution

### Prérequis
- Java JDK 11 ou supérieur
- Terminal ou ligne de commande

### Compilation

```bash
# Se positionner dans le dossier du projet
cd library-management-system

# Compiler tous les fichiers Java
javac -d bin src/**/*.java src/main/*.java

# Ou compiler manuellement
javac src/main/Main.java src/model/*.java src/core/*.java src/algorithms/*.java src/ui/*.java src/utils/*.java -d bin
```

### Exécution

```bash
# Exécuter l'application
java -cp bin main.Main
```

---

## 🎮 Fonctionnalités

### Menu Principal (11 options)

1. ➕ **Add Book** - Ajouter un livre
2. 🔍 **Search Book** - Rechercher un livre (5 méthodes)
3. 📊 **Sort Books** - Trier les livres (4 méthodes)
4. ❌ **Remove Book** - Supprimer un livre
5. ✏️ **Update Book** - Modifier un livre
6. 📋 **Display All Books** - Afficher tous les livres
7. 📈 **View Statistics** - Voir les statistiques
8. 📚 **Borrow a Book** - Emprunter un livre
9. 📜 **View Borrowing History** - Historique des emprunts
10. 🕐 **View Recent Activities** - Activités récentes
11. 🚪 **Exit** - Quitter

### Fonctionnalités Avancées

✅ **Validation des entrées**
- ISBN: format 3-13 chiffres
- Année: entre 1000 et année actuelle
- Chaînes: non vides

✅ **Gestion des erreurs**
- Try-catch sur toutes les saisies
- Messages d'erreur explicites

✅ **Statistiques**
- Total de livres
- Répartition par genre
- Livre le plus ancien/récent
- Taux d'occupation

✅ **Interface stylisée**
- Messages colorés (✅❌⚠️ℹ️)
- Tableaux formatés
- Bordures Unicode

---

## 📊 Exemples d'Utilisation

### Ajouter un Livre

```
Title: Clean Code
Author: Robert Martin
ISBN: 111
Publication Year: 2008
Genre: Programming

✅ SUCCESS: Book added successfully!
ℹ️ INFO: Library now contains 9 books.
```

### Rechercher un Livre

```
Search method: 1 (Linear Search)
Enter title: Clean Code

✅ SUCCESS: Book found!

📚 Clean Code
   Author: Robert Martin
   ISBN: 111
   Year: 2008
   Genre: Programming
```

### Trier les Livres

```
Sort by: 3 (Quick Sort by Year)

✅ SUCCESS: Books sorted by year (Quick Sort).
```

### Voir les Statistiques

```
📊 General Statistics:
   Total Books: 9
   Library Capacity: 100
   Space Used: 9.0%

📅 Oldest Book: The Art of Programming (1968)
📅 Newest Book: Introduction to Algorithms (2009)

📚 Books by Genre:
   Programming: 3
   Software Engineering: 2
   Computer Science: 4
```

---

## 📚 Documentation Additionnelle

### Diagramme UML
Consultez le fichier `resources/classes_UML.pdf` pour voir le diagramme complet des classes avec:
- Toutes les classes et leurs relations
- Attributs et méthodes
- Structures de données utilisées
- Complexités des algorithmes

### Tests d'Exécution
Ouvrez `resources/tests_execution.html` dans un navigateur pour voir:
- 12 tests visuels complets
- Toutes les fonctionnalités démontrées
- Exemples de sortie formatée

---

## 🔗 Repository GitHub

Le code source est disponible sur GitHub:
Voir `resources/lien_github.txt`

---

## 👨‍💻 Auteur

**Ngansop Sumo Rainer**

**Contact**: [À compléter]  
**Université**: [À compléter]  
**Année**: 2026

---

## 📝 Licence

Projet développé dans un cadre éducatif.

---

## 🎓 Concepts Couverts

### Structures de Données
- Tableaux dynamiques
- Piles (LIFO)
- Listes chaînées
- Tables de hachage

### Algorithmes
- Tri par bulles
- Tri par sélection
- Tri rapide (Quick Sort)
- Recherche linéaire
- Recherche binaire

### Programmation Orientée Objet
- Encapsulation
- Classes et objets
- Séparation des responsabilités
- Pattern MVC simplifié

### Bonnes Pratiques
- Validation des entrées
- Gestion des erreurs
- Code propre et lisible
- Organisation en packages

---

**⭐ Si vous trouvez ce projet utile, n'hésitez pas à lui donner une étoile sur GitHub !**
