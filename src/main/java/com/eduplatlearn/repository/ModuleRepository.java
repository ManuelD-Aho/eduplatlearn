package com.eduplatlearn.repository;
import com.eduplatlearn.entity.Module;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModuleRepository extends JpaRepository<Module, Long> {
}