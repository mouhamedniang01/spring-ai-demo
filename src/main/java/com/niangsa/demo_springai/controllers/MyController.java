package com.niangsa.demo_springai.controllers;

import com.niangsa.demo_springai.entities.FinancialAnalysis;
import com.niangsa.demo_springai.tools.CountryIdentityInfo;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

/**
 * Contrôleur REST qui relaie la question de l'utilisateur vers le LLM (Ollama).
 * <p>
 * Spring AI ne fournit pas de bean {@link ChatClient}, seulement un
 * {@code ChatClient.Builder} : on l'injecte et on construit le client dans le constructeur.
 */
@RestController
public class MyController {
    String systemPrompt = """
    You will be asked to generate financial report about a given company using actual financial data
    Your report should include information about the company (name, ...) 
    Your report should include a concise conclusion about the financial analysis
    """;
    /** Client haut niveau de Spring AI pour construire et envoyer les prompts. */
    private final ChatClient chatClient;
   // private final CountryIdentityInfo identityInfo;
    public MyController(ChatClient.Builder chatClientBuilder, CountryIdentityInfo identityInfo) {
        this.chatClient = chatClientBuilder.build();
        //this.identityInfo = identityInfo;
    }

    /**
     * Envoie la question au modèle et renvoie sa réponse en texte brut.
     * <p>
     * Exemple : {@code GET /ai?userInput=Bonjour}
     *
     * @return le texte généré par le modèle
     */
    @GetMapping("/financialAnalysis")
    public FinancialAnalysis askAgent(String company){
        return  this.chatClient.prompt()   // commence une nouvelle requête
                .system(systemPrompt)
                .user("Company Name"+company)// ajoute le message de l'utilisateur
                .call()                     // appel synchrone (attend la réponse complète)
                .entity(
                        FinancialAnalysis.class,
                        spec ->
                            spec.validateSchema().
                                    useProviderStructuredOutput()
                );                 // ne garde que le texte de la réponse
    }

    @GetMapping(value = "/financial-analysis"
    ,produces = MediaType.TEXT_MARKDOWN_VALUE)
    public String askAgentFlatResponse(String company){
        return  this.chatClient.prompt()   // commence une nouvelle requête
                .system(systemPrompt)
                .user("Company Name"+company)// ajoute le message de l'utilisateur
                //.functions()
                .call()// appel synchrone (attend la réponse complète)
                .content();                 // ne garde que le texte de la réponse
    }

    @PostMapping(value = "/api/chat")
    public String generations(@RequestParam  String q){
        return  this.chatClient.prompt()   // commence une nouvelle requête
                .user(q)            // ajoute le message de l'utilisateur
                .call()                     // appel synchrone (attend la réponse complète)
                .content();                 // ne garde que le texte de la réponse
    }
}
