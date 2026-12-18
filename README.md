# demo-springai

Projet d'apprentissage de **Spring AI** avec un LLM qui tourne en local grâce à **Ollama**.
Il suit le fil rouge « Chef de cuisine IA » : un seul projet, enrichi lab après lab (prompt système, sortie structurée, outils, mémoire, RAG, MCP).

Set Up model : 
```
docker exec -it ollama ollama pull hf.co/mradermacher/Llama-3.2-1B-Instruct-Uncensored-GGUF:Q4_K_M
```
Aujourd'hui, l'application expose un endpoint REST. Il reçoit une question, la transmet au modèle via `ChatClient` et renvoie la réponse.

```
Navigateur ──► POST /api/chat ──► MyController ──► ChatClient ──► Ollama (localhost:11434) ──► llama3.2 1B uncensored
```

## Stack

| Élément | Version |
|---------|---------|
| Java | 21 |
| Spring Boot | 4.2.0 |
| Spring AI (BOM) | 2.1.0 |
| Modèle de chat | `hf.co/mradermacher/Llama-3.2-1B-Instruct-Uncensored-GGUF:Q4_K_M` via Ollama |
| Documentation de l'API | springdoc-openapi 3.3.0 (Swagger UI) |

> Le fil rouge recommande Spring Boot 4.1.2 et Spring AI 2.0.2. Ce projet utilise des versions plus récentes (4.2.0 et 2.1.0).

## Prérequis

1. **JDK 21**
2. **Ollama** installé et lancé (`ollama serve`, ou l'application Ollama)
3. Le modèle téléchargé :

   ```powershell
   ollama pull hf.co/mradermacher/Llama-3.2-1B-Instruct-Uncensored-GGUF:Q4_K_M
   ```

Maven n'a pas besoin d'être installé : le wrapper `mvnw` est fourni.

## Lancer l'application

```powershell
.\mvnw.cmd spring-boot:run
```

Ou, dans IntelliJ, lance `DemoSpringaiApplication`.

## Utilisation

| URL | Rôle |
|-----|------|
| `http://localhost:8090/ai?userInput=Quels ingrédients pour une omelette ?` | Pose une question au modèle |
| `http://localhost:8090/swagger-ui.html` | Interface Swagger pour tester l'API |

## Configuration

Fichier [`src/main/resources/application.yaml`](src/main/resources/application.yaml) :

```yaml
spring:
  ai:
    ollama:
      base-url: http://localhost:11434
      chat:
        model: hf.co/mradermacher/Llama-3.2-1B-Instruct-Uncensored-GGUF:Q4_K_M
```

La clé à utiliser est `spring.ai.ollama.chat.model`. Si elle est absente ou mal écrite, Spring AI demande le modèle `mistral` par défaut, et Ollama répond `404 model 'mistral' not found`.

## Structure

```
src/main/java/com/niangsa/demo_springai/
├── DemoSpringaiApplication.java   # Point d'entrée, auto-configuration Spring AI
├── controllers/
│   └── MyController.java          # GET /ai : appel synchrone au modèle
└── exceptions/
    ├── ApiException.java          # @RestControllerAdvice : gestion centralisée des erreurs
    └── ErrorMessage.java          # Format de réponse d'erreur (record)
```

Le contrôleur suit la section [« Using an autoconfigured ChatClient.Builder »](https://docs.spring.io/spring-ai/reference/api/chatclient.html#_using_an_autoconfigured_chatclient_builder) de la doc Spring AI : il reçoit le `ChatClient.Builder` auto-configuré et appelle `build()` dans son constructeur.

## Avancement du fil rouge

| Lab | Concept | État |
|-----|---------|------|
| 0 | Démarrage, auto-configuration | ✅ |
| 1 | ChatClient, appel synchrone | ✅ (endpoint `/ai` au lieu de `/chat?q=`) |
| 2 | Prompt système | ☐ |
| 3 | Sortie structurée | ☐ |
| 4 | Outils | ☐ |
| 5 | Mémoire de conversation | ☐ |
| 6 | RAG sur un PDF de recettes | ☐ (dépendances déjà ajoutées) |
| 7 | Serveur MCP (optionnel) | ☐ |

## Problèmes fréquents

| Symptôme | Cause | Solution |
|----------|-------|----------|
| `404 model 'mistral' not found` | Modèle non configuré, ou mauvaise clé | Vérifier `spring.ai.ollama.chat.model` |
| `404 model '...' not found` (autre nom) | Modèle non téléchargé | `ollama pull <modèle>` |
| `Connection refused` vers 11434 | Ollama n'est pas lancé | Démarrer Ollama |
| `No qualifying bean of type ChatClient` | Injection de `ChatClient` au lieu de `ChatClient.Builder` | Injecter le builder et appeler `build()` |
