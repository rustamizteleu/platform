package com.constructioncontrol.platform.infrastructure.persistence;

import com.constructioncontrol.platform.domain.project.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}
