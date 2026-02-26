package com.eduplatlearn.infrastructure.runner;

import com.eduplatlearn.entity.Cours;
import com.eduplatlearn.entity.Module;
import com.eduplatlearn.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.List;

@Component

public class JpaExecutionAnalysisRunner implements CommandLineRunner {
    private final CoursRepository coursRepository;
    private final ModuleRepository moduleRepository;


    public JpaExecutionAnalysisRunner(CoursRepository coursRepository, ModuleRepository moduleRepository) {
        this.coursRepository = coursRepository;
        this.moduleRepository = moduleRepository;
    }

    @Transactional
    @Override
    public void run(String... args) {
        //lazyInit();
        boucle();
        //fletc();
        //createFonction();
    }

    private void boucle(){
        moduleRepository.deleteAll();
        coursRepository.deleteAll();
        for (int i = 1; i <= 3; i++) {

            Cours cours = new Cours();
            cours.setTitre("Cours " + i);
            cours.setDescription("Cours démo N+1 - " + i);
            cours.setNiveau("M1");
            cours.setPublie(true);
            coursRepository.save(cours);

            for (int j = 1; j <= 2; j++) {
                Module module = new Module();
                module.setTitre("Module " + j + " du Cours " + i);
                module.setDescription("Module démo pour N+1");
                module.setOrdre(j);
                module.setCours(cours);
                moduleRepository.save(module);
            }
        }
        System.out.println("=== SLIDE 5 - N+1 DEMO ===");
        List<Cours> coursList = coursRepository.findAll();
        for (Cours c : coursList) {
            System.out.println("Cours: " + c.getTitre());
            System.out.println("Nb modules: " + c.getModules().size());
        }
        System.out.println("=== END N+1 DEMO ===");
    }

    private void fletc() {
        System.out.println("=== SLIDE 6 - OPTIMISATION (JOIN FETCH) ===");
        if (coursRepository.count() < 3) {
            System.out.println("Dataset insuffisant : exécuter d’abord slide5_nPlusOne_demo() une fois.");
            return;
        }
        List<Cours> coursList = coursRepository.findAllWithModules();
        for (Cours c : coursList) {
            System.out.println("Cours: " + c.getTitre());
            System.out.println("Nb modules (sans N+1): " + c.getModules().size());
        }
        System.out.println("=== END SLIDE 6 ===");
    }

    private void createFonction(){
        System.out.println("=== SLIDE 3 - CREATE THEN READ ===");

        Cours newCours = new Cours();
        newCours.setTitre("Cours Démo - Persistence Context");
        newCours.setDescription("Insertion pour démarrer le CRUD (Slide 3)");
        newCours.setNiveau("Master 1");
        newCours.setPublie(true);
        Cours saved = coursRepository.save(newCours);
        Long id = saved.getId();
        System.out.println("ID généré = " + id);
        List<Cours> cours = coursRepository.findAll();
        cours.forEach(c -> {
            System.out.println("Cours : " + c.getTitre());
            System.out.println("Nb enseignants: " + c.getEnseignants().size());
            System.out.println("Nb modules: " + c.getModules().size());
        });
        Cours c1 = coursRepository.findById(id).orElseThrow();
        Cours c2 = coursRepository.findById(id).orElseThrow();
        System.out.println("Même instance Java (c1 == c2) ? " + (c1 == c2));

        System.out.println("=== END  ===");
    }

    private void lazyInit() {

        System.out.println("=== JPA EXECUTION ANALYSIS ===");
        List<Cours> cours = coursRepository.findAll();
        cours.forEach(c -> {
            System.out.println("Cours : " + c.getTitre());
            System.out.println("Nb enseignants :" + c.getEnseignants().size());
            System.out.println("Nb modules :" + c.getModules().size());
        });

        System.out.println("=== SLIDE 3 - PERSISTENCE CONTEXT (CREATE THEN READ) ===");
        Cours newCours = new Cours();
        newCours.setTitre("Cours Démo - Persistence Context");
        newCours.setDescription("Démonstration CRUD + cache L1");
        newCours.setNiveau("M1");
        newCours.setPublie(true);
        Cours saved = coursRepository.save(newCours);
        Long id = saved.getId();
        System.out.println("ID inséré - ID = " + id);
        Cours c1 = coursRepository.findById(id).orElseThrow();
        Cours c2 = coursRepository.findById(id).orElseThrow();
        System.out.println("Même instance Java (c1 == c2) ? " + (c1 == c2));

        System.out.println("\n=== SLIDE 4 - LAZY LOADING (IN TX) ===");
        Module module = new Module();
        module.setTitre("Module Démo - Lazy Loading");
        module.setDescription("Module créé pour démonstration du lazy loading");
        module.setOrdre(1);
        module.setCours(saved);
        saved.getModules().add(module);
        moduleRepository.save(module);

        System.out.println("=== SLIDE 4 - LAZY LOADING (IN TX) ===");
        Cours coursS4 = coursRepository.findById(saved.getId()).orElseThrow();
        System.out.println("Cours: " + coursS4.getTitre());
        System.out.println("Nb modules: " + coursS4.getModules().size());
        System.out.println("=== END SLIDE 4 ===");

    }
}



