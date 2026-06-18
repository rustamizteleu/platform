package com.constructioncontrol.platform.application.service;

import com.constructioncontrol.platform.domain.defect.Defect;
import com.constructioncontrol.platform.domain.defect.DefectStatus;
import com.constructioncontrol.platform.domain.stage.WorkStage;
import com.constructioncontrol.platform.infrastructure.persistence.DefectRepository;
import com.constructioncontrol.platform.infrastructure.persistence.WorkStageRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class DefectService {

    private final DefectRepository defectRepository;
    private final WorkStageRepository workStageRepository;

    @Transactional
    public Defect createDefect(Long workStageId, String description) {
        WorkStage workStage = workStageRepository.findById(workStageId)
                .orElseThrow(() -> new IllegalArgumentException("WorkStage not found: " + workStageId));

        Defect defect = new Defect();
        defect.setWorkStage(workStage);
        defect.setDescription(description);
        defect.setStatus(DefectStatus.OPEN);

        return defectRepository.save(defect);
    }

    @Transactional
    public Defect closeDefect(Long defectId) {
        Defect defect = defectRepository.findById(defectId)
                .orElseThrow(() -> new IllegalArgumentException("Defect not found: " + defectId));

        defect.setStatus(DefectStatus.CLOSED);
        defect.setClosedAt(LocalDateTime.now());

        return defectRepository.save(defect);
    }

}
