package com.constructioncontrol.platform.domain.avr;

import com.constructioncontrol.platform.domain.stage.WorkStage;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "avrs")
@Getter
@Setter
@NoArgsConstructor
public class Avr {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "work_stage_id", nullable = false, unique = true)
    private WorkStage workStage;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AvrStatus status;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime signedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
