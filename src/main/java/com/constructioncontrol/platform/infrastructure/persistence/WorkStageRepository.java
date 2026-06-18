package com.constructioncontrol.platform.infrastructure.persistence;

import com.constructioncontrol.platform.domain.stage.WorkStage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkStageRepository extends JpaRepository<WorkStage, Long> {
}
