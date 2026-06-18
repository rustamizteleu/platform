package com.constructioncontrol.platform.application.service;

import com.constructioncontrol.platform.domain.avr.Avr;
import com.constructioncontrol.platform.domain.avr.AvrStatus;
import com.constructioncontrol.platform.domain.defect.DefectStatus;
import com.constructioncontrol.platform.infrastructure.persistence.AvrRepository;
import com.constructioncontrol.platform.infrastructure.persistence.DefectRepository;
import com.constructioncontrol.platform.infrastructure.persistence.WorkStageRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AvrService {

    private final AvrRepository avrRepository;
    private final DefectRepository defectRepository;
    private final WorkStageRepository workStageRepository;

    @Transactional
    public Avr signAvr(Long avrId) {
        Avr avr = avrRepository.findById(avrId)
                .orElseThrow(() -> new IllegalArgumentException("AVR not found: " + avrId));

        boolean hasOpenDefects = defectRepository.existsByWorkStageIdAndStatusNot(
                avr.getWorkStage().getId(), DefectStatus.CLOSED
        );

        if (hasOpenDefects) {
            throw new IllegalStateException(
                    "Cannot sign AVR: work stage has open defects"
            );
        }

        avr.setStatus(AvrStatus.SIGNED);
        avr.setSignedAt(LocalDateTime.now());

        return avrRepository.save(avr);
    }
}
