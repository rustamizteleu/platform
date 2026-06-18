package com.constructioncontrol.platform.infrastructure.persistence;

import com.constructioncontrol.platform.domain.avr.Avr;
import com.constructioncontrol.platform.domain.defect.Defect;
import com.constructioncontrol.platform.domain.defect.DefectStatus;
import com.constructioncontrol.platform.domain.project.Project;
import com.constructioncontrol.platform.domain.stage.WorkStage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DefectRepository extends JpaRepository<Defect, Long> {
    boolean existsByWorkStageIdAndStatusNot(Long workStageId, DefectStatus status);
}
