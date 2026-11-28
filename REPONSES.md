

**1. Différence entre&#x20;**`@Controller`**&#x20;et&#x20;**`@RestController`**&#x20;:**

- `@Controller` retourne généralement une vue HTML.
- `@RestController` retourne directement des données (JSON).
- `@ResponseBody` indique que le résultat est envoyé directement dans le corps de la réponse HTTP.

**2. Verbe HTTP idempotent :**

Un verbe est idempotent si répéter la même requête produit le même effet qu'une seule exécution.

- `PUT` : idempotent.
- `POST` : généralement non idempotent, car il peut créer plusieurs ressources.

**3. Pourquoi utiliser&#x20;**`@PostConstruct`**&#x20;?**

Pour initialiser les données une seule fois après la création du bean, au lieu de les recréer à chaque appel de `getStudents()`. Cela évite le travail répétitif et la consommation inutile des ressources.

**4. Rôle de Jackson :**

Jackson permet de convertir les objets Java en JSON et inversement.

- Spring Boot 2/3 : Jackson 2 (`com.fasterxml.jackson`).
- Spring Boot 4 : Jackson 3 (`tools.jackson`).

**5. Rôle de&#x20;**`ResponseEntity<T>`**&#x20;:**

Permet de contrôler trois éléments de la réponse HTTP :

- Le statut HTTP.
- Les en-têtes (Headers).
- Le corps (Body).

**6. Choix de&#x20;**`@ExceptionHandler`**&#x20;:**

Spring choisit le gestionnaire correspondant le plus précisément au type de l'exception levée.

**7. Rôle de&#x20;**`@ControllerAdvice`**&#x20;:**

Permet de centraliser la gestion des exceptions pour plusieurs contrôleurs et d'éviter la répétition du code. On peut limiter sa portée avec `basePackages`, `annotations` ou `assignableTypes`.

**8. Pourquoi utiliser 404 plutôt que 500 ?**

- `404 Not Found` : indique que la ressource demandée n'existe pas.
- `500 Internal Server Error` : indique une erreur interne du serveur.

Un `404` accompagné d'un JSON structuré permet au client de comprendre et de traiter facilement l'erreur.