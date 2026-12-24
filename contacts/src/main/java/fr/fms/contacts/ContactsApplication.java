package fr.fms.contacts;
//To import environment variables
import fr.fms.contacts.service.CreateData;
import fr.fms.contacts.service.DbStartUpInitializer;
import io.github.cdimascio.dotenv.Dotenv;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.Environment;

/**
 * Main entry point for Spring
 */
// To use Logger
@Slf4j
@NoArgsConstructor
@SpringBootApplication
public class ContactsApplication {

    @EventListener
    public void logProperties(ApplicationReadyEvent event) {
        Environment env = event.getApplicationContext().getEnvironment();

        String address = env.getProperty("server.address", "localhost");
        String port = env.getProperty("local.server.port",
                env.getProperty("server.port", "8085"));
        String contextPath = env.getProperty("server.servlet.context-path", "");
        boolean sslEnabled = Boolean.parseBoolean(
                env.getProperty("server.ssl.enabled", "false"));

        String scheme = sslEnabled ? "https" : "http";
        String normalizedPath = contextPath.isBlank() || contextPath.equals("/")
                ? ""
                : (contextPath.startsWith("/") ? contextPath : "/" + contextPath);
        String url = scheme + "://" + address + ":" + port + normalizedPath;

        log.info("Le serveur est déployé à l'URL : {}", url);
    }

    /**
     * Loads optional environment variables from {@code .env} and starts Spring Boot.
     *
     * @param args command-line arguments passed to the application
     */
    public static void main(String[] args) {
        try {
            // Configure dotenv so a missing .env file does not fail startup, then load entries
            Dotenv dotenv = Dotenv.configure()
                    .ignoreIfMissing()
                    .load();

            // Register each .env entry as a JVM system property only if not already set
            dotenv.entries().forEach(entry -> {
                // Respect explicit system properties and OS environment variables first
                if (System.getProperty(entry.getKey()) == null
                        && System.getenv(entry.getKey()) == null) {
                    System.setProperty(entry.getKey(), entry.getValue());
                }
            });

            // Build and start the Spring Boot application, registering the
            // database startup initializer before running it with the supplied arguments.
            new SpringApplicationBuilder(ContactsApplication.class)
                    .initializers(new DbStartUpInitializer())
                    .run(args);

        } catch (Exception e) {
            // Log malformed or unreadable .env errors without aborting startup
            log.info("Erreur lors du chargement du fichier .env :");
            log.error("Failed to process contacts", e);
        }

    }

    @Bean
    CommandLineRunner initRunner(CreateData createData){

        return args -> {
            log.info("Lancement du run ContactsApplication");
            log.info("---------------");
            createData.runInit();
            log.info("Fin du run ContactsApplication");
        };
    }
}
