package com.example.ManyToMany.Repository;

import com.example.ManyToMany.Model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ProjectRepository extends JpaRepository <Project,Long> {
}
