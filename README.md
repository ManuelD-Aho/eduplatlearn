# EduPlatLearn - Plateforme d'Apprentissage en Ligne
Ce projet est une plateforme d'apprentissage en ligne développée avec Spring Boot 3 et JPA/Hibernate. 
Il implémente une architecture robuste en couches, respectant les principes de la Clean Architecture et du Pattern DTO.
---

## Arborescence du Projet

```
src/main/java/com/eduplatlearn/
├── api/
│   ├── controller/
│   │   ├── CoursController.java
│   │   ├── EnseignantController.java
│   │   ├── LeconController.java
│   │   ├── ModuleController.java
│   │   └── RessourceController.java
│   └── exception/
│       ├── ApiError.java
│       ├── GlobalExceptionHandler.java
│       └── ResourceNotFoundException.java
├── dto/
│   ├── cours/
│   │   ├── CoursCreateRequestDTO.java
│   │   ├── CoursResponseDTO.java
│   │   └── CoursUpdateRequestDTO.java
│   ├── enseignant/
│   │   ├── EnseignantCreateRequestDTO.java
│   │   ├── EnseignantResponseDTO.java
│   │   └── EnseignantUpdateRequestDTO.java
│   ├── lecon/
│   │   ├── LeconCreateRequestDTO.java
│   │   ├── LeconResponseDTO.java
│   │   └── LeconUpdateRequestDTO.java
│   ├── module/
│   │   ├── ModuleCreateRequestDTO.java
│   │   ├── ModuleResponseDTO.java
│   │   └── ModuleUpdateRequestDTO.java
│   └── ressource/
│       ├── FichierCreateRequestDTO.java
│       ├── FichierUpdateRequestDTO.java
│       ├── RessourceResponseDTO.java
│       ├── TexteCreateRequestDTO.java
│       ├── TexteUpdateRequestDTO.java
│       ├── VideoCreateRequestDTO.java
│       └── VideoUpdateRequestDTO.java
├── entity/
│   ├── Cours.java
│   ├── Enseignant.java
│   ├── Fichier.java
│   ├── Lecon.java
│   ├── Module.java
│   ├── Ressource.java (abstract)
│   ├── Texte.java
│   └── Video.java
├── repository/
│   ├── CoursRepository.java
│   ├── EnseignantRepository.java
│   ├── LeconRepository.java
│   ├── ModuleRepository.java
│   └── RessourceRepository.java
├── service/
│   ├── CoursService.java
│   ├── EnseignantService.java
│   ├── LeconService.java
│   ├── ModuleService.java
│   ├── RessourceService.java
│   └── impl/
│       ├── CoursServiceImpl.java
│       ├── EnseignantServiceImpl.java
│       ├── LeconServiceImpl.java
│       ├── ModuleServiceImpl.java
│       └── RessourceServiceImpl.java
└── EduplatlearnApplication.java
```

---

## Entités JPA

### Cours
| Champ | Type | Contraintes |
|-------|------|-------------|
| id | Long | PK, auto-générée |
| titre | String | @NotBlank, 3-100 caractères |
| description | String | max 2000 caractères |
| niveau | String | @NotBlank |
| publie | Boolean | défaut: false |
| createdAt | LocalDateTime | auto |
| updatedAt | LocalDateTime | auto |

**Relations**:
- `@ManyToMany(mappedBy="cours")` ← Enseignant
- `@OneToMany(mappedBy="cours")` ← Module

### Module
| Champ | Type | Contraintes |
|-------|------|-------------|
| id | Long | PK |
| titre | String | @NotBlank, 3-100 |
| description | String | max 2000 |
| ordre | Integer | @NotNull, @Min(1) |

**Relations**:
- `@ManyToOne` → Cours
- `@OneToMany(mappedBy="module")` ← Lecon

### Lecon
| Champ | Type | Contraintes |
|-------|------|-------------|
| id | Long | PK |
| titre | String | @NotBlank, 3-100 |
| resume | String | max 2000 |
| ordre | Integer | @NotNull, @Min(1) |
| dureeMinutes | Integer | @NotNull, @Min(1) |

**Relations**:
- `@ManyToOne` → Module
- `@OneToOne(mappedBy="lecon")` ← Ressource

### Enseignant
| Champ | Type | Contraintes |
|-------|------|-------------|
| id | Long | PK |
| prenom | String | @NotBlank, 2-50 |
| nom | String | @NotBlank, 2-50 |
| email | String | @NotBlank, @Email, unique |
| bio | String | max 1000 |

**Relations**:
- `@ManyToMany` → Cours (via table `enseignant_cours`)

### Ressource (Abstract)
| Champ | Type | Contraintes |
|-------|------|-------------|
| id | Long | PK |
| titre | String | @NotBlank, 3-100 |

**Stratégie d'héritage**: `JOINED`

**Relations**:
- `@OneToOne` → Lecon

### Video (extends Ressource)
| Champ | Type | Contraintes |
|-------|------|-------------|
| url | String | @NotBlank |
| dureeSecondes | Integer | @NotNull |

### Texte (extends Ressource)
| Champ | Type | Contraintes |
|-------|------|-------------|
| contenu | String | @NotBlank, @Lob |

### Fichier (extends Ressource)
| Champ | Type | Contraintes |
|-------|------|-------------|
| nomFichier | String | @NotBlank |
| cheminStockage | String | @NotBlank |

---

## API REST - Endpoints

### Cours `/api/cours`

| Méthode | Endpoint | Description | Corps de requête |
|---------|----------|-------------|------------------|
| GET | `/` | Liste paginée des cours | - |
| GET | `/{id}` | Détail d'un cours | - |
| POST | `/` | Créer un cours | `CoursCreateRequestDTO` |
| PUT | `/{id}` | Modifier un cours | `CoursUpdateRequestDTO` |
| DELETE | `/{id}` | Supprimer un cours | - |
| GET | `/{id}/enseignants` | Liste des enseignants du cours | - |

### Module `/api`

| Méthode | Endpoint | Description | Corps de requête |
|---------|----------|-------------|------------------|
| GET | `/modules/{id}` | Détail d'un module | - |
| GET | `/cours/{coursId}/modules` | Liste des modules d'un cours | - |
| POST | `/cours/{coursId}/modules` | Créer un module | `ModuleCreateRequestDTO` |
| PUT | `/modules/{id}` | Modifier un module | `ModuleUpdateRequestDTO` |
| DELETE | `/modules/{id}` | Supprimer un module | - |

### Leçon `/api`

| Méthode | Endpoint | Description | Corps de requête |
|---------|----------|-------------|------------------|
| GET | `/lecons/{id}` | Détail d'une leçon | - |
| GET | `/modules/{moduleId}/lecons` | Liste des leçons d'un module | - |
| POST | `/modules/{moduleId}/lecons` | Créer une leçon | `LeconCreateRequestDTO` |
| PUT | `/lecons/{id}` | Modifier une leçon | `LeconUpdateRequestDTO` |
| DELETE | `/lecons/{id}` | Supprimer une leçon | - |

### Enseignant `/api/enseignants`

| Méthode | Endpoint | Description | Corps de requête |
|---------|----------|-------------|------------------|
| GET | `/` | Liste paginée des enseignants | - |
| GET | `/{id}` | Détail d'un enseignant | - |
| POST | `/` | Créer un enseignant | `EnseignantCreateRequestDTO` |
| PUT | `/{id}` | Modifier un enseignant | `EnseignantUpdateRequestDTO` |
| DELETE | `/{id}` | Supprimer un enseignant | - |
| GET | `/{id}/cours` | Liste des IDs de cours | - |
| POST | `/{id}/cours/{coursId}` | Associer un cours | - |
| DELETE | `/{id}/cours/{coursId}` | Dissocier un cours | - |

### Ressource `/api`

| Méthode | Endpoint | Description | Corps de requête |
|---------|----------|-------------|------------------|
| GET | `/lecons/{leconId}/ressource` | Récupérer la ressource d'une leçon | - |
| POST | `/lecons/{leconId}/video` | Créer une vidéo | `VideoCreateRequestDTO` |
| POST | `/lecons/{leconId}/texte` | Créer un texte | `TexteCreateRequestDTO` |
| POST | `/lecons/{leconId}/fichier` | Créer un fichier | `FichierCreateRequestDTO` |
| PUT | `/lecons/{leconId}/video` | Modifier la vidéo de la leçon | `VideoUpdateRequestDTO` |
| PUT | `/lecons/{leconId}/texte` | Modifier le texte de la leçon | `TexteUpdateRequestDTO` |
| PUT | `/lecons/{leconId}/fichier` | Modifier le fichier de la leçon | `FichierUpdateRequestDTO` |
| DELETE | `/lecons/{leconId}/ressource` | Supprimer la ressource de la leçon | - |
| DELETE | `/ressources/{id}` | Supprimer une ressource par ID | - |

---

## Démarrage

```bash
# Documentation Swagger UI
http://localhost:8080/swagger-ui.html

```
