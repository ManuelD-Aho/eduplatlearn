package com.eduplatlearn.repository;
import com.eduplatlearn.entity.Module;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ModuleRepository extends JpaRepository<Module, Long> {


    List<Module> findByCoursId(Long coursId);
}