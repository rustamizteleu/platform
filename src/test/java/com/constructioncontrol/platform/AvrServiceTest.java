package com.constructioncontrol.platform;


import com.constructioncontrol.platform.application.service.AvrService;
import com.constructioncontrol.platform.domain.avr.Avr;
import com.constructioncontrol.platform.domain.avr.AvrStatus;
import com.constructioncontrol.platform.domain.defect.DefectStatus;
import com.constructioncontrol.platform.domain.stage.WorkStage;
import com.constructioncontrol.platform.infrastructure.persistence.AvrRepository;
import com.constructioncontrol.platform.infrastructure.persistence.DefectRepository;
import com.constructioncontrol.platform.infrastructure.persistence.WorkStageRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
class AvrServiceTest {

    @Mock
    private AvrRepository avrRepository;

    @Mock
    private DefectRepository defectRepository;

    @Mock
    private WorkStageRepository workStageRepository;

    @InjectMocks
    private AvrService avrService;

    @Test
    void signAvr_shouldThrowException_whenOpenDefectsExist() {
        // given
        WorkStage workStage = new WorkStage();
        workStage.setId(1L);

        Avr avr = new Avr();
        avr.setId(1L);
        avr.setWorkStage(workStage);
        avr.setStatus(AvrStatus.PENDING_SIGNATURE);

        given(avrRepository.findById(1L)).willReturn(Optional.of(avr));
        given(defectRepository.existsByWorkStageIdAndStatusNot(1L, DefectStatus.CLOSED))
                .willReturn(true);

        // when & then
        assertThatThrownBy(() -> avrService.signAvr(1L))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("open defects");
    }


}
