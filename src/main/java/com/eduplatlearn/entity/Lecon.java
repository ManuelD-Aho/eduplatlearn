package com.eduplatlearn.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "lecon")
public class Lecon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column(length = 2000)
    private String resume;

    @Column(nullable = false)
    private Integer ordre;

    @Column(nullable = false)
    private Integer dureeMinutes;

    @ManyToOne(optional = false)
    @JoinColumn(name = "module_id", nullable = false)
    private Module module;

    @OneToOne(mappedBy = "lecon")
    private Ressource ressource;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    protected Lecon() {
        // requis par JPA
    }

    public Lecon(String titre, String resume, Integer ordre, Integer dureeMinutes) {
        this.titre = titre;
        this.resume = resume;
        this.ordre = ordre;
        this.dureeMinutes = dureeMinutes;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public String getResume() {
        return resume;
    }

    public Integer getOrdre() {
        return ordre;
    }

    public Integer getDureeMinutes() {
        return dureeMinutes;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public Module getModule() {
        return module;
    }

    public Ressource getRessource() {
        return ressource;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setResume(String resume) {
        this.resume = resume;
    }

    public void setOrdre(Integer ordre) {
        this.ordre = ordre;
    }

    public void setDureeMinutes(Integer dureeMinutes) {
        this.dureeMinutes = dureeMinutes;
    }

    public void setModule(Module module) {
        this.module = module;
    }

    public void setRessource(Ressource ressource) {
        this.ressource = ressource;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}