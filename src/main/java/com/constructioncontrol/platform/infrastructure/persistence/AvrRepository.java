package com.constructioncontrol.platform.infrastructure.persistence;

import com.constructioncontrol.platform.domain.avr.Avr;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AvrRepository extends JpaRepository<Avr, Long> {
}
