package com.niangsa.demo_springai.controllers;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Contrôleur REST qui relaie la question de l'utilisateur vers le LLM (Ollama).
 * <p>
 * {@code @RequiredArgsConstructor} (Lombok) génère le constructeur qui reçoit
 * les champs {@code final} : Spring injecte ainsi {@link ChatClient}.
 */
@RestController

public class MyController {

    /** Client haut niveau de Spring AI pour construire et envoyer les prompts. */
    private final ChatClient chatClient;

    public MyController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    /**
     * Envoie la question au modèle et renvoie sa réponse en texte brut.
     * <p>
     * Exemple : {@code GET /ai?userInput=Bonjour}
     *
     * @param userInput le message de l'utilisateur (paramètre de requête)
     * @return le texte généré par le modèle
     */
    @GetMapping("/ai")
    String generation(String userInput){
        return  this.chatClient.prompt()   // commence une nouvelle requête
                .user(userInput)            // ajoute le message de l'utilisateur
                .call()                     // appel synchrone (attend la réponse complète)
                .content();                 // ne garde que le texte de la réponse
    }
}
