package fr.fms.contacts.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class CreateData{
    public void runInit() {
        log.info("Démarrage de la création de données pour la BD");
        log.info("Fin de la création de données pour la BD");
    }
}
