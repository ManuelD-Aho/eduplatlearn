package com.eduplatlearn.infrastructure.seed;

import com.eduplatlearn.entity.*;
import com.eduplatlearn.entity.Module;
import com.eduplatlearn.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@ConditionalOnProperty(name = "app.seed.enabled", havingValue = "true")
public class DataSeeder implements CommandLineRunner {

    private final EnseignantRepository enseignantRepository;
    private final CoursRepository coursRepository;
    private final ModuleRepository moduleRepository;
    private final LeconRepository leconRepository;
    private final RessourceRepository ressourceRepository;

    public DataSeeder(EnseignantRepository enseignantRepository,
                      CoursRepository coursRepository,
                      ModuleRepository moduleRepository,
                      LeconRepository leconRepository,
                      RessourceRepository ressourceRepository) {
        this.enseignantRepository = enseignantRepository;
        this.coursRepository = coursRepository;
        this.moduleRepository = moduleRepository;
        this.leconRepository = leconRepository;
        this.ressourceRepository = ressourceRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (coursRepository.count() > 0) {
            return; // seed déjà fait
        }

        // 1. CRÉATION DES ENSEIGNANTS
        Enseignant prof1 = new Enseignant();
        prof1.setPrenom("Mickael");
        prof1.setNom("Foursov");
        prof1.setEmail("mickael.foursov@univ.fr");
        enseignantRepository.save(prof1);

        Enseignant prof2 = new Enseignant();
        prof2.setPrenom("Marc");
        prof2.setNom("TSIVANYO");
        prof2.setEmail("marctsivanyo@gmail.com");
        enseignantRepository.save(prof2);

        Enseignant prof3 = new Enseignant();
        prof3.setPrenom("Koua");
        prof3.setNom("Brou");
        prof3.setEmail("koua.brou@univ.fr");
        enseignantRepository.save(prof3);

        // 2. CRÉATION DU COURS ACTUEL
        Cours cours = new Cours();
        cours.setTitre("Développement Backend avec Spring Boot & JPA");
        cours.setDescription("Maîtriser l'architecture API REST et la persistance de données.");
        cours.setNiveau("MASTER1_MIAGE");
        cours.setPublie(true);

        prof1.getCours().add(cours);
        prof2.getCours().add(cours);
        prof3.getCours().add(cours);

        coursRepository.save(cours);

        // 3. MODULE 1 : JPA
        Module mod1 = new Module();
        mod1.setTitre("Fondamentaux de JPA");
        mod1.setDescription("Comprendre l'ORM et le mapping.");
        mod1.setOrdre(1);
        mod1.setCours(cours);
        moduleRepository.save(mod1);

        // Leçon 1.1
        Lecon lec1 = new Lecon();
        lec1.setTitre("Modélisation UML");
        lec1.setResume("Passer du métier au schéma relationnel.");
        lec1.setOrdre(1);
        lec1.setDureeMinutes(45);
        lec1.setModule(mod1);
        leconRepository.save(lec1);

        // Ressource Vidéo pour la leçon 1.1
        Video vid = new Video();
        vid.setTitre("Vidéo - Introduction UML");
        vid.setUrl("https://youtu.be/cours-uml");
        vid.setDureeSecondes(600);
        vid.setLecon(lec1);
        ressourceRepository.save(vid);

        // 4. MODULE 2 : API REST
        Module mod2 = new Module();
        mod2.setTitre("Conception d'API REST");
        mod2.setDescription("Architecture en couches et DTO.");
        mod2.setOrdre(2);
        mod2.setCours(cours);
        moduleRepository.save(mod2);

        // Leçon 2.1
        Lecon lec2 = new Lecon();
        lec2.setTitre("Le Pattern DTO");
        lec2.setResume("Isoler la base de données de l'API.");
        lec2.setOrdre(1);
        lec2.setDureeMinutes(30);
        lec2.setModule(mod2);
        leconRepository.save(lec2);

        // Ressource Texte pour la leçon 2.1
        Texte txt = new Texte();
        txt.setTitre("Support écrit - DTO");
        txt.setContenu("Le Data Transfer Object est un objet simple...");
        txt.setLecon(lec2);
        ressourceRepository.save(txt);
    }
}