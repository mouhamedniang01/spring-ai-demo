package com.niangsa.demo_springai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/**
 * Point d'entrée de l'application.
 * <p>
 * {@code @SpringBootApplication} active l'auto-configuration : le starter Ollama
 * crée alors tout seul le {@code ChatModel} et le {@code ChatClient.Builder}
 * à partir de {@code application.yaml}.
 */
@SpringBootApplication
public class DemoSpringaiApplication {

	/** Démarre le contexte Spring (et le serveur web s'il est présent). */
	public static void main(String[] args) {
		SpringApplication.run(DemoSpringaiApplication.class, args);
	}

}
